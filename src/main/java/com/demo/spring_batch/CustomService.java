package com.demo.spring_batch;

public class CustomService<T> {

    public void joinCustomer(T item) {
        System.out.println(item);
    }
}
