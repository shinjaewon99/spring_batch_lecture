package com.demo.spring_batch;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;

public class SkipItemWriter implements ItemWriter<String> {

    private int count =0;

    @Override
    public void write(final Chunk<? extends String> items) throws Exception {
        for (String item : items) {
            if(item.equals("-12")) {
                System.out.println("ItemWriter : " + item);
                count++;
                throw new SkippableException("Write failed. count:" + count);
            }
            else {
                System.out.println("ItemWriter : " + item);
            }
        }
    }
}
