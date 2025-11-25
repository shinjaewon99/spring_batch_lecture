package com.demo.spring_batch;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.AfterStep;
import org.springframework.batch.core.annotation.BeforeStep;

public class AnnotationCustomStepListener {

    @BeforeStep
    public void beforeStep(StepExecution stepExecution) {
        System.out.println("스텝 이전 작동 어노테이션 : " + stepExecution.getStepName());
    }

    @AfterStep
    public void afterStep(StepExecution stepExecution) {
        System.out.println("스텝 이후 작동 어노테이션: " + stepExecution.getStatus());
    }
}
