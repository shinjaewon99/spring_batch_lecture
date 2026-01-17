package com.demo.spring_batch.batch.chunk.processor;

import com.demo.spring_batch.batch.domain.Product;
import com.demo.spring_batch.batch.domain.ProductVO;
import org.springframework.batch.item.ItemProcessor;

public class FileItemProcessor implements ItemProcessor<ProductVO, Product> {
    @Override
    public Product process(final ProductVO item) throws Exception {
        return null;
    }
}
