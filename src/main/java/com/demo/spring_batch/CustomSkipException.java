package com.demo.spring_batch;

public class CustomSkipException extends Exception {
    public CustomSkipException() {
        super();
    }

    public CustomSkipException(String message) {
        super(message);
    }
}
