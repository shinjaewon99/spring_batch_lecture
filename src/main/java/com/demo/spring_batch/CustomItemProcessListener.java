package com.demo.spring_batch;

import org.springframework.batch.core.ItemProcessListener;
import org.springframework.stereotype.Component;

@Component
public class CustomItemProcessListener implements ItemProcessListener {

    @Override
    public void beforeProcess(Object item) {
        System.out.println(">> 프로세스 이전");
    }

    @Override
    public void afterProcess(Object item, Object result) {
        System.out.println(">> 프로세스 이후 : "+ item);
        System.out.println(">> 프로세스 이후 : "+ result);
    }

    @Override
    public void onProcessError(Object item, Exception e) {
        System.out.println(">> 프로세스 에러 : " + e.getMessage());
        System.out.println(">> 프로세스 에러 : " + item);
    }
}
