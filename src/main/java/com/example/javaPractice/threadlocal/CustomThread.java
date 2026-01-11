package com.example.javaPractice.threadlocal;

public class CustomThread extends Thread{

    private static final ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 0);
    private final Integer number;

    public CustomThread(Integer number) {
        this.number = number;
    }

    // set()과 get()을 사용한 threadLocal 사용
    @Override
    public void run() {
        int initValue = threadLocal.get();
        System.out.println("[" + number + "] initValue : " + initValue);

        threadLocal.set(number);
        System.out.println("[" + number + "] setValue : " + threadLocal.get());
    }
}
