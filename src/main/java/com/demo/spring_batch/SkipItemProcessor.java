package com.demo.spring_batch;

import org.springframework.batch.item.ItemProcessor;

public class SkipItemProcessor implements ItemProcessor<String, String> {

    private int count = 0;

    @Override
    public String process(final String item) throws Exception {
        if(item.equals("6") || item.equals("7")) {
            System.out.println("ItemProcessor : " + item);
            count++;
            throw new SkippableException("Process failed. count:" + count);
        }
        else {
            System.out.println("ItemProcessor : " + item);
            return String.valueOf(Integer.valueOf(item) * -1);
        }
    }
}
