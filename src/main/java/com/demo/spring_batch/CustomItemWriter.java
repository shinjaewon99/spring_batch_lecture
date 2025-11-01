package com.demo.spring_batch;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;

public class CustomItemWriter implements ItemWriter<Customer> {
    @Override
    public void write(final Chunk<? extends Customer> customers) throws Exception {
        customers.forEach(System.out::println);
    }
}
