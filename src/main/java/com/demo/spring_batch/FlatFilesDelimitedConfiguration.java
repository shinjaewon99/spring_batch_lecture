package com.demo.spring_batch;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

@RequiredArgsConstructor
@Configuration
public class FlatFilesDelimitedConfiguration {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;

    @Bean
    public Job job() {
        return new JobBuilder("batchJob", jobRepository)
                .start(step1())
                .next(step2())
                .build();
    }

    @Bean
    public Step step1() {
        return new StepBuilder("step1", jobRepository)
                .<Customer, Customer>chunk(3, transactionManager)
                .reader(itemReader2())
                .writer(item ->
                        item.forEach(System.out::println))
                .build();
    }

    public FlatFileItemReader<Customer> itemReader() {
        return new FlatFileItemReaderBuilder<Customer>()
                .name("flatFile") // name 지정, ExecutionContext에 해당 명칭으로 저장
                .resource(new ClassPathResource("customer.csv"))
                .fieldSetMapper(new CustomerFieldSetMapper()) // csv 파일을 읽어, 객체로 매핑
                .linesToSkip(1)
                .delimited().delimiter(",") // ',' 기준으로 필드를 구분
                .names("name", "year", "age") // 잘라낸 데이터에 라벨 (name)을 붙여줌
                .build();
    }

    public FlatFileItemReader<Customer> itemReader2() {
        return new FlatFileItemReaderBuilder<Customer>()
                .name("flatFile")
                .resource(new ClassPathResource("customer.csv"))
                .targetType(Customer.class) // csv 파일과 target 객체의 필드명이 동일해야함
                .linesToSkip(1)
                .delimited().delimiter(",")
                .names("name", "year", "age")
                .build();
    }

    @Bean
    public Step step2() {
        return new StepBuilder("step2", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("step2 실행");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .build();
    }
}
