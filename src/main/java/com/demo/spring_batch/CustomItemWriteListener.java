package com.demo.spring_batch;

import org.springframework.batch.core.ItemWriteListener;
import org.springframework.batch.item.Chunk;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomItemWriteListener implements ItemWriteListener<Object> {

    @Override
    public void beforeWrite(Chunk<? extends Object> items) {
        System.out.println(">> 쓰기 이전");
    }

    @Override
    public void afterWrite(Chunk<? extends Object> items) {
        System.out.println(">> 쓰기 이후 : " + items);
    }

    @Override
    public void onWriteError(Exception exception, Chunk<? extends Object> items) {
        System.out.println(">> 쓰기에러 : " + exception.getMessage());
        System.out.println(">> 쓰기에러 : " + items);
    }
}
