package com.demo.spring_batch;

public class SkippableException extends Exception{
    public SkippableException() {
        super();
    }

    public SkippableException(String msg) {
        super(msg);
    }
}
