package com.demo.spring_batch;

import org.springframework.batch.core.annotation.AfterChunk;
import org.springframework.batch.core.annotation.AfterChunkError;
import org.springframework.batch.core.annotation.BeforeChunk;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.stereotype.Component;

@Component
public class CustomChunkListener {

    private int i; // 공유 데이터

    @BeforeChunk
    public void beforeChunk(ChunkContext context) {
        // 청크 처리 시작 직전에 1번 호출
        System.out.println(">> 청크 단위 이전 : " + context.getStepContext().getStepExecution().getStepName());
        Object count = context.getStepContext().getStepExecution().getExecutionContext().get("count");
        if (count == null) {
            context.getStepContext().getStepExecution().getExecutionContext().putInt("count", ++i);
        }
    }

    @AfterChunk
    public void afterChunk(ChunkContext context) {
        // 청크 처리(리딩 -> 프로세스 -> 일기) 작업이 끝난 후 호출
        System.out.println(">> 청크 단위 이후 : " + context.getStepContext().getStepExecution().getStepName());
        int count = (int) context.getStepContext().getStepExecution().getExecutionContext().get("count");
        System.out.println(">> count : " + count);
    }

    @AfterChunkError // Chunk 단위 작업에서 에러가 발생했을 경우
    public void afterChunkError(ChunkContext context) {
        // 청크 처리중 예외 발생시 호출
        System.out.println(">> 청크 단위 이후 에러 : " + context.getStepContext().getStepExecution().getStepName());
        int count = (int) context.getStepContext().getStepExecution().getExecutionContext().get("count");
        System.out.println(">> count : " + count);
    }
}
