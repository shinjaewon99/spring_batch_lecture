package com.demo.spring_batch;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.support.ListItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
@Configuration
public class FlatFilesDelimitedWriterConfiguration {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;

    @Bean
    public Job job() throws Exception {
        return new JobBuilder("batchJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(step1())
                .build();
    }

    @Bean
    public Step step1() throws Exception {
        return new StepBuilder("step1", jobRepository)
                .<Customer, Customer>chunk(1, transactionManager)
                .reader(customItemReader())
                .writer(customItemWriter())
                .build();
    }

    @Bean
    public ListItemReader<Customer> customItemReader() {
        List<Customer> customers = Arrays.asList(new Customer(1, "hong gil dong1", 41),
                new Customer(2, "hong gil dong1", 42),
                new Customer(3, "hong gil dong1", 43));

        // List를 읽어 Reader에 담는다.
        return new ListItemReader<>(customers);
    }

    @Bean
    public FlatFileItemWriter<Customer> customItemWriter() throws Exception {
        return new FlatFileItemWriterBuilder<Customer>()
                .name("customerWriter")
                // 생성할 파일 경로
                .resource(new FileSystemResource("C:\\Users\\tlswo\\OneDrive\\바탕 화면\\잡 java\\spring_batch\\spring_batch\\src\\main\\resources\\customer.csv"))
                // 기존에 파일이 있으면 뒤에 이어쓰기
                .append(true)
                .delimited()
                .delimiter(",")
                .names(new String[]{"id", "name", "age"})
                .build();
    }
}
