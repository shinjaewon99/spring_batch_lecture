package com.demo.spring_batch;

import org.modelmapper.ModelMapper;
import org.springframework.batch.item.ItemProcessor;

public class CustomerItemProcess implements ItemProcessor<Customer, Customer2> {

    private ModelMapper modelMapper = new ModelMapper();

    @Override
    public Customer2 process(final Customer item) throws Exception {

        // Customer 객체를 -> Customer2 객체로 전환(변환)
        Customer2 customer2 = modelMapper.map(item, Customer2.class);

        return customer2;
    }
}
