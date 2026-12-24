package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class B_nestedFor {
    /* 중첩 for문을 이용해서 출력하기
    * 1234
    * 1234
    * 1234
    * */
    public void printTable() {
        String printStr = "";

        for (int row = 0; row < 3; row++) {
            for (int col = 1; col <= 4; col++) {
                printStr += col;
            }

            System.out.println(printStr);
            printStr = "";
        }
    }

    /* 4321
    * 4321
    * 4321
    * */
    public void printTable2() {
        String printStr = "";

        for (int row=0; row<3; row++) {
            for (int col=4; col>=1; col--) {
                printStr += col;
            }

            System.out.println(printStr);
            printStr = "";
        }
    }

    /* 구구단
    * */
    public void printGugudan(){
        for (int row=2; row<10 ; row++) {
            System.out.println("=== "+row+"단 ===");

            for (int col=1; col<10; col++) {
                System.out.println(row + " X " + col + " = " + (row * col));
            }

            System.out.println();
        }
    }

    /* 삼각형 모양으로 별 출력하기
    * *
    * **
    * ***
    * ****
    * *****
    * */
    public void printTriangleStar(){
        Scanner sc = new Scanner(System.in);
        System.out.print("출력하고 싶은 * 삼각형 층 수 입력 : ");
        int floor = sc.nextInt();

        for (int row=0; row<floor; row++) {
            for (int j=0; j<=row; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}
