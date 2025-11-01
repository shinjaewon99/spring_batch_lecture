package com.demo.spring_batch;

import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.batch.item.file.transform.LineTokenizer;

public class DefaultLineMapper<T> implements LineMapper<T> {

    private LineTokenizer tokenizer; // token 단위로 쪼갬
    private FieldSetMapper<T> fieldSetMapper; // FieldSet 객체로 변환

    @Override
    public T mapLine(final String line, final int lineNumber) throws Exception {
        FieldSet fieldSet = tokenizer.tokenize(line);
        return fieldSetMapper.mapFieldSet(fieldSet);
    }

    public void setLineTokenizer(LineTokenizer tokenizer) {
        this.tokenizer = tokenizer;
    }

    public void setFieldSetMapper(FieldSetMapper<T> fieldSetMapper) {
        this.fieldSetMapper = fieldSetMapper;
    }
}
