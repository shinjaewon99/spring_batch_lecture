package com.demo.spring_batch;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.item.ItemStreamException;
import org.springframework.batch.item.ItemStreamWriter;

public class CustomItemWriter implements ItemStreamWriter<String> {
    @Override
    public void write(final Chunk chunk) throws Exception {
        chunk.forEach(System.out::println);
    }

    @Override
    public void open(final ExecutionContext executionContext) throws ItemStreamException {
        System.out.println("");
    }

    @Override
    public void update(final ExecutionContext executionContext) throws ItemStreamException {
        System.out.println("");
    }

    @Override
    public void close() throws ItemStreamException {
        System.out.println("");
    }
}
