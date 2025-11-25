package com.demo.spring_batch;

import org.springframework.batch.core.*;

public class CustomJobListener implements JobExecutionListener {

    @Override
    public void beforeJob(JobExecution jobExecution) {
        System.out.println("잡 이전 작동 : " + jobExecution.getJobInstance());
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        System.out.println("잡 이후 작동 : " + jobExecution.getStatus());
    }
}
