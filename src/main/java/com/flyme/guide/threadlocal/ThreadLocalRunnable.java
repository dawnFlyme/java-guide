package com.flyme.guide.threadlocal;

import java.text.SimpleDateFormat;

/**
 * @author Flyme
 */
public class ThreadLocalRunnable implements Runnable{
    private ThreadLocal<SimpleDateFormat> format = ThreadLocal.withInitial(() ->new SimpleDateFormat("yyyy-MM-dd"));


    public static void main(String[] args) {

        ThreadLocalRunnable threadLocalRunnable =new ThreadLocalRunnable();


        for (int i = 1; i < 6; i++) {
            Thread thread = new Thread(threadLocalRunnable,i+"");

            thread.start();
        }


    }


    @Override
    public void run() {

        System.out.println(Thread.currentThread().getName() + "---"+format.get().toPattern());


        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("改变format的值");

        format.set(new SimpleDateFormat("yyyy-MM-dd HH:mm:SS"));

        System.out.println(Thread.currentThread().getName() + "---"+format.get().toPattern());
    }
}
