package com.demo.spring_batch;

import org.springframework.batch.item.ItemProcessor;

// 제네릭 타입으로 <I,O> Input, Output 값을 지정해준다.
public class CustomItemProcessor implements ItemProcessor<Customer, Customer> {

    @Override
    public Customer process(final Customer customer) throws Exception {
        customer.setName(customer.getName().toUpperCase());

        return customer;
    }
}
