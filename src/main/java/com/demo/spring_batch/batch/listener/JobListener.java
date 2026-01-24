package com.demo.spring_batch.batch.listener;


import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

public class JobListener implements JobExecutionListener {

    public void beforeJob(JobExecution jobExecution) {
    }

    public void afterJob(JobExecution jobExecution) {
    }
}
