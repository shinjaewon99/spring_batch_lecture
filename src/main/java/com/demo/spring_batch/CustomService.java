package com.demo.spring_batch;

public class CustomService <T>{

    private int cnt = 0;
    private final int max = 5;

    public T joinCustomer() {
        if(cnt < max) {
            return (T)("item" + cnt++);
        } else {
            return null; // Step 종료
        }
    }
}
