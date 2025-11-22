package com.skk.common.common.utils;
import java.util.concurrent.atomic.AtomicInteger;

public class TimeBasedIdGenerator {

    // 静态变量，用于存储当前时间的毫秒时间戳
    private static long lastTimestamp = -1;
    // 自增序列，防止同一毫秒内生成多个ID
    private static AtomicInteger sequence = new AtomicInteger(0);
    // 每毫秒最多生成多少个ID
    private static final int MAX_SEQUENCE = 1000;

    /**
     * 获取下一个基于时间的自增主键
     *
     * @return 生成的自增主键（Integer类型）
     */
    public static synchronized Integer getNextId() {
        long currentTimestamp = System.currentTimeMillis();

        // 如果时间戳不同于上次生成的时间戳，重置序列
        if (currentTimestamp != lastTimestamp) {
            lastTimestamp = currentTimestamp;
            sequence.set(0);
        }

        // 如果当前毫秒内已经生成了最大数量的ID，则等待下一毫秒
        if (sequence.get() >= MAX_SEQUENCE) {
            while (System.currentTimeMillis() == currentTimestamp) {
                // Busy-wait, 或者可以选择使用 sleep
            }
            currentTimestamp = System.currentTimeMillis();
            sequence.set(0); // 重置序列
        }

        // 生成一个Integer类型的主键，截取时间戳的低几位加上自增序列
        long id = currentTimestamp % 1000000 * MAX_SEQUENCE + sequence.getAndIncrement();

        // 保证不会超过 Integer 的范围
        if (id > Integer.MAX_VALUE) {
            id = id % Integer.MAX_VALUE;
        }

        return (int) id;
    }

    public static void main(String[] args) {
        // 测试生成的主键
        System.out.println("Next ID: " + TimeBasedIdGenerator.getNextId());
        System.out.println("Next ID: " + TimeBasedIdGenerator.getNextId());
        System.out.println("Next ID: " + TimeBasedIdGenerator.getNextId());
    }
}