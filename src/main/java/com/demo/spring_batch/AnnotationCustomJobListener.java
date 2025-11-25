package com.demo.spring_batch;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.annotation.AfterJob;
import org.springframework.batch.core.annotation.BeforeJob;

public class AnnotationCustomJobListener {

    @BeforeJob
    public void beforeJob(JobExecution jobExecution) {
        System.out.println("잡 이전 작동 어노테이션 : " + jobExecution.getJobInstance());
    }

    @AfterJob
    public void afterJob(JobExecution jobExecution) {
        System.out.println("잡 이후 작동 어노테이션 : " + jobExecution.getStatus());
    }
}
