package org.ohgiraffers.Question2;

import java.util.Random;

public class RandomMaker {
    /** 1 ~ 100 사이의 정수 난수를 반환 */
    public int generate() {
        int randomResult = (int)(Math.random() * 100 + 1);
        System.out.println(" 1 ~ 100 사이 난수 = " + randomResult);
        return randomResult;
    }

    /** 50~60 난수 */
    public void generateInRange(int a, int b) {
        int randomResult = (int)((Math.random() * (b - a + 1)) + a);
        System.out.println(a + " ~ " + b + " 사이 난수 = " + randomResult);
    }

    public void generateMax(int a, int b){
        System.out.printf("Math.max(%d, %d) : %d", a, b, Math.max(a, b));
        System.out.println();
    }

    public void generateMin(int a, int b){
        System.out.printf("Math.min(%d, %d) : %d", a, b, Math.min(a, b));
        System.out.println();
    }

    public void generateAbs(int a){
        System.out.printf("Math.abs(%d) : %d", a, Math.abs(a));
        System.out.println();
    }

    public double generatePow(int a, int b){
        double result = Math.pow(a, b);
        System.out.println("Math.pow("+a+", "+b+") : "+ result);
        return result;
    }

    public double generateSqrt(int a){
        double result = Math.sqrt(a);
        System.out.println("Math.sqrt("+a+") : "+ result);
        return result;
    }
}
