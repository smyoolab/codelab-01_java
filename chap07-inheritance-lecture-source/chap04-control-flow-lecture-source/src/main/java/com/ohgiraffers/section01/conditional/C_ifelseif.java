package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class C_ifelseif {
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

    /** if-elseif 구문 */
    public void testIfElseIfStatement() {
        Scanner sc = new Scanner(System.in);
        System.out.print("학생 이름 : ");
        String name = sc.nextLine();

        System.out.print("학생 성적 : ");
        int score = sc.nextInt();
        String grade = "";  // 비어있는 문자열 선언, 여기에 등급 저장할 예정

        if(score >= 90) {
            grade = "A";
        } else if(score >= 80) {
            grade = "B";
        } else if(score >= 70) {
            grade = "C";
        } else if(score >= 60) {
            grade = "D";
        } else {
            grade = "E";
        }

        System.out.println(name + "님의 성적은 : " + grade + " 입니다.");
        System.out.println("프로그램을 종료 합니다.");
    }

    /** 중첩 if-elseif 구문 : A+, B+, C+, D+ */
    public void testNestedIfElseIfStatement() {
        Scanner sc = new Scanner(System.in);
        System.out.print("학생 이름 : ");
        String name = sc.nextLine();

        System.out.print("학생 성적 : ");
        int score = sc.nextInt();
        String grade = "";  // 비어있는 문자열 선언, 여기에 등급 저장할 예정

        if(score >= 90) {
            grade = "A";
            if(score >= 95) grade += "+";
        } else if(score >= 80) {
            grade = "B";
            if(score >= 85) grade += "+";
        } else if(score >= 70) {
            grade = "C";
            if(score >= 75) grade += "+";
        } else if(score >= 60) {
            grade = "D";
            if(score >= 65) grade += "+";
        } else {
            grade = "E";
        }

        System.out.println(name + "님의 성적은 : " + grade + " 입니다.");
        System.out.println("프로그램을 종료 합니다.");
    }
}
