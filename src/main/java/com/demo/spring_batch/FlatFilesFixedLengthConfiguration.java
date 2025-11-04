package com.demo.spring_batch;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.transform.Range;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@RequiredArgsConstructor
@Configuration
public class FlatFilesFixedLengthConfiguration {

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
                .reader(itemReader())
                .writer(System.out::println)
                .build();
    }

    public FlatFileItemReader<Customer> itemReader() {
        return new FlatFileItemReaderBuilder<Customer>()
                .name("flatFile")
                .resource(new FileSystemResource("C:\\Users\\tlswo\\OneDrive\\바탕 화면\\잡 java\\spring_batch\\spring_batch\\src\\main\\resources\\customer.txt"))
                .targetType(Customer.class)
                .linesToSkip(1)
                .fixedLength() // 데이터 항목이 열 (column) 으로 구분 되어있음
                .addColumns(new Range(1, 5)) // 해당 api에서는 인덱스가 1부터 시작
                .addColumns(new Range(6, 9))
                .addColumns(new Range(10, 11))
                /*.addColumns(new Range(1))
                .addColumns(new Range(6))
                .addColumns(new Range(10))*/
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
