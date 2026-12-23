package org.ohgiraffers.section03.math;

import java.util.Random;

public class Application2 {
    public static void main(String[] args) {
        /* 사용자 범위의 난수 발생 시키기 */

        /* 1. Math.random() */
        /* 0~12 사이의 난수 발생 (정수) */
        int random1 = (int)(Math.random() * 13);
                        // 0.0 <= x < 1.0
                        // 0.0 <= x * 13 < 13.0
                        // 0 <= (int)(x * 13) < 13
        System.out.println("0~12 사이의 난수 = " + random1);

        /* 1~10 사이의 난수 발생 (정수) */
        int random2 = (int)(Math.random() * 10 + 1);
                        // 0.0 <= x < 1.0
                        // 0.0 <= x * 10 < 10.0
                        // 0 <= x * 10 + 1 < 11
                        // 1 <= (int)(x * 10 + 1) < 11
        System.out.println("1~10 사이의 난수 = " + random2);

        /* 1~45 사이의 난수 발생 (정수) */
        int random3 = (int)(Math.random() * 45 + 1);
                        // 0.0 <= x < 1.0
                        // 0.0 <= x * 45 < 45.0
                        // 0 <= x * 45 + 1 < 46
                        // 1 <= (int)(x * 45 + 1) < 46
        System.out.println("1~45 사이의 난수 발생 = " + random3);

        /* 2. Random 클래스 */
        /* 원하는 범위의 난수를 구하는 공식
         * random.nextInt(구하려는 난수의 갯수) + 구하려는 난수의 최소값
         * */
        /* 0 ~ 9 사이 난수 발생 (정수) */
        Random random = new Random();
        int random4 = random.nextInt(10);
        System.out.println(" 0 ~ 9 사이 난수 = " + random4);

        /* 1 ~ 45 사이 난수 발생 (정수) */
        int random5 = random.nextInt(45) + 1;
        System.out.println(" 1 ~ 45 사이 난수 = " + random5);
    }
}
