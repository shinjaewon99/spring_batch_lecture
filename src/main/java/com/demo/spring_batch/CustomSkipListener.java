package com.demo.spring_batch;

import org.springframework.batch.core.SkipListener;
import org.springframework.stereotype.Component;

@Component
public class CustomSkipListener implements SkipListener {

    @Override
    public void onSkipInRead(Throwable t) {
        System.out.println(">> Read 할때 스킵 : "+ t.getMessage());
    }

    @Override
    public void onSkipInWrite(Object item, Throwable t) {
        System.out.println(">> Write 할때 스킵 : "+ item);
//		System.out.println(">> Write 할때 스킵 : "+ t.getMessage());
    }

    @Override
    public void onSkipInProcess(Object item, Throwable t) {
        System.out.println(">> Process 할때 스킵 : "+ item);
        System.out.println(">> Process 할때 스킵 : "+ t.getMessage());
    }
}
