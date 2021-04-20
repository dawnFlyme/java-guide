package com.flyme.guide.synchronize;


/**
 * @author Flyme
 */
public class SynchronizedDemo {
    public static void main(String[] args) {
        synchronized (SynchronizedDemo.class){
            System.out.println("Synchronize");
        }
        Test();
    }

    /**
     *  javap -c  SynchronizedDemo.class
     *
     * monitorenter  获取监视器锁
     *
     * monitorexit   释放监视器锁
     */



    public synchronized static void Test(){
        System.out.println("Test");
    }
}
