package com.flyme.guide.synchronize;

public class TestSynchronized {

    public static void main(String[] args) {
        for (int i = 0; i < 10000; i++) {
            new Thread(() -> System.out.println(DoubleCheckSingle.getInstance()),"Thread"+i).start();
        }
    }
}
