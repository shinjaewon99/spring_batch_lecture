package com.demo.spring_batch;

import org.springframework.batch.core.ItemReadListener;
import org.springframework.stereotype.Component;

@Component
public class CustomItemReadListener implements ItemReadListener {

    @Override
    public void beforeRead() {
        System.out.println(">> 리딩 이전"); // item 이 없을 때까지 반복하므로 최종 한번 더 호출된다
    }

    @Override
    public void afterRead(Object item) {
        System.out.println(">> 리딩 이후 : "+ item);
    }

    @Override
    public void onReadError(Exception ex) {
        System.out.println(">> 리딩 에러 : " + ex.getMessage());
    }
}
