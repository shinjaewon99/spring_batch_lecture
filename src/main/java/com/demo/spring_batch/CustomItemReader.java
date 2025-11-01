package com.demo.spring_batch;

import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;

import java.util.List;

public class CustomItemReader implements ItemReader<Customer> {

    private List<Customer> customers;

    public CustomItemReader(final List<Customer> customers) {
        this.customers = customers;
    }

    @Override
    public Customer read() throws Exception, UnexpectedInputException, ParseException, NonTransientResourceException {
        return customers.stream()
                .findFirst()
                .map(customer -> {
                    customers.removeFirst();
                    return customer;
                })
                .orElse(null);
    }
}
