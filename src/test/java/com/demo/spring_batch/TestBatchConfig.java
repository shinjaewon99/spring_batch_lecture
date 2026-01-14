package com.demo.spring_batch;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableAutoConfiguration // 필요한 Bean들을 자동으로 등록
@EnableBatchProcessing // 배치 환경을 자동 설정
public class TestBatchConfig {
}
