package com.demo.spring_batch;

public class NoSkipException extends Exception{
    public NoSkipException() {
        super();
    }

    public NoSkipException(String msg) {
        super(msg);
    }
}
