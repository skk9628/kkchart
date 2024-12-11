package com.skk.common.common.thread;

import lombok.AllArgsConstructor;

import java.util.concurrent.ThreadFactory;
@AllArgsConstructor
public class MyThreadFactory implements ThreadFactory {
    private ThreadFactory original;
    @Override
    public Thread newThread(Runnable r) {
        Thread thread=original.newThread(r);//执行spring线程自己的创建模式
        thread.setUncaughtExceptionHandler(new MyUncaughtExceptionHandler());//额外装饰我们的异常捕获器
        return thread;
    }
}
