package com.demo.spring_batch.batch.job.api;

import com.demo.spring_batch.batch.domain.ProductVO;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@RequiredArgsConstructor
public class ApiStepConfiguration {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;
    private final DataSource dataSource;
    private final int chunkSize = 10;

    @Bean
    public Step apiMasterStep() {
        return new StepBuilder("apiMasterStep", jobRepository)
                .partitioner(apiSlaveStep().getName(), partitioner()) // apiSlaveStep을 여러 개로 쪼개서 실행하는 api
                .step(apiSlaveStep())
                .gridSize(3)
                .taskExecutor(taskExcutor()) // 파티션들을 병렬로 실행 스킬 쓰레드 풀, 없으면 순차실행 있으면 병렬실행
                .build();
    }

    @Bean
    public Step apiSlaveStep() {
        return new StepBuilder("apiSlaveStep", jobRepository)
                .<ProductVO, ProductVO>chunk(chunkSize, transactionManager)
                .reader(itemReader())
                .processor(itemProcessor())
                .writer(itemWriter())
                .build();
    }

    @Bean
    public ProductPartitioner partitioner() {
        ProductPartitioner partitioner = new ProductPartitioner();
    }
}
