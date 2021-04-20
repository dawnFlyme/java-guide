package com.flyme.guide.synchronize;

/**
 * @author Flyme
 */
public class DoubleCheckSingle {

    private static volatile DoubleCheckSingle doubleCheckSingle = null;

    private DoubleCheckSingle() {

    }


    public static DoubleCheckSingle getInstance() {
        if (doubleCheckSingle == null) {
            synchronized (DoubleCheckSingle.class) {
                if (doubleCheckSingle == null) {
                    doubleCheckSingle = new DoubleCheckSingle();
                }
            }
        }
        return doubleCheckSingle;
    }
}
