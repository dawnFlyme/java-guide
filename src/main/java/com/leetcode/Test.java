package com.leetcode;

public class Test {
    public int reverse(int x) {
        int res  =  0 ;
            while (x != 0){
                int ans =  x % 10;
                if (res > Integer.MAX_VALUE / 10 || (res == Integer.MAX_VALUE / 10 && ans > 7)) {
                    return 0;
                }
                if (res < Integer.MIN_VALUE / 10 || (res == Integer.MIN_VALUE / 10 && ans < -8)) {
                    return 0;
                }
                x = x / 10;
                res = res * 10 + ans;
            }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(new Test().reverse(-321));
    }
}
