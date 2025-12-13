package com.demo.spring_batch;

import jakarta.annotation.Nullable;
import org.springframework.aop.support.AopUtils;
import org.springframework.batch.item.ItemReader;

import java.util.LinkedList;
import java.util.List;

public class LinkedListItemReader<T> implements ItemReader<T> {
    private List<T> list;

    public LinkedListItemReader(List<T> list) {
        // 방어코드
        // 프록시 객체라면 그대로 사용
        if (AopUtils.isAopProxy(list)) {
            this.list = list;
        }
        else {
            this.list = new LinkedList<>(list);
        }
    }

    @Nullable
    @Override
    public T read() throws CustomSkipException {

        if (!list.isEmpty()) {
            T remove = (T)list.remove(0);
            // 특정값에서 예외 발생
            if ((Integer)remove == 3) {
                throw new CustomSkipException("read skipped : " + remove);
            }
            System.out.println("read : " + remove);
            return remove;
        }
        return null;
    }
}
