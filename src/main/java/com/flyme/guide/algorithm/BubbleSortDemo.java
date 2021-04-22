package com.flyme.guide.algorithm;

/**
 * @author Flyme
 */
public class BubbleSortDemo {
    public static void main(String[] args) {

        int[] array =new int[] {30,29,28,36,33,25,10};

        for (int i = 0; i < array.length -1; i++) {
            for (int j = 0; j < array.length - 1 -i ; j++) {
                if(array[j]>array[j+1]){
                    int temp = array[j+1];
                    array[j+1] = array[j];
                    array[j] = temp;
                }
            }
        }

        for(int i : array){
            System.out.print(i+" ");
        }

        System.out.println(" ");

        for (int i = 0; i < array.length - 1; i++) {
            int currIndex = i;
            for (int j = (currIndex + 1); j < array.length ; j++) {
                 if (array[j] < array[currIndex]){
                     currIndex = j;
                 }
            }
            int temp  = array[i];
            array[i] = array[currIndex];
            array[currIndex]  = temp;
        }

        for(int i : array){
            System.out.print(i+" ");
        }



    }

}
