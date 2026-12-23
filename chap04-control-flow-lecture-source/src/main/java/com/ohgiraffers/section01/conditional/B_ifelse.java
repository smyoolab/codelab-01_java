package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class B_ifelse {
    /* if-else문
     *
     * [작성법]
     * if(조건식){
     *   조건식이 true일 경우 수행할 코드;
     * } else {
     *
     * }
     *
     * */

    /** if-else 구문 */
    public void testSimpleIfElseStatement() {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수 하나 입력 : ");
        int num = sc.nextInt();

        /* 홀짝 판별 */
        if(num % 2 != 0) {
            System.out.println("입력한 정수는 홀수 입니다.");
        } else {
            System.out.println("입력한 정수는 짝수 입니다.");
        }

        System.out.println("프로그램을 종료 합니다.");
    }

    /** 중첩 if-else 구문 */
    public void testNestedIfElseStatement() {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수 하나 입력 : ");
        int num = sc.nextInt();

        /* 홀짝 판별 */
        if(num % 2 != 0) {
            System.out.println("입력한 정수는 홀수 입니다.");
        } else {
            if(num > 0) {
                System.out.println("입력한 정수는 짝수 입니다.");
            } else {
                System.out.println("입력한 정수는 0 입니다.");
            }
        }

        System.out.println("프로그램을 종료 합니다.");
    }
}
