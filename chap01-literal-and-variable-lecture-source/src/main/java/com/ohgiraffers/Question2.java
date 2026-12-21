package com.ohgiraffers;

import java.nio.charset.StandardCharsets;

public class Question2 {
  public static void main(String[] args) {
    /* Application01
     * 문자형 변수를 하나 선언 후 'a'를 대입한 후
     * 출력은 문자 'a'가 가지는 유니코드값을 출력하도록 하세요
     *
     * -- 출력 예시 --
     * 문자 a의 unicode : 97
     * */
    String str = "a";
    int unicode = str.charAt(0);
    System.out.println("문자 "+str+"의 unicode : " + unicode);
    System.out.println();


    /* Application02
     * 국어점수 80.5점, 수학점수 50.6점, 영어점수 70.8점을 실수 형태로 저장한 뒤
     * 총점과 평균을 정수 형태로 출력하세요
     *
     * -- 출력 예시 --
     * 총점 : 201
     * 평균 : 67
     *  */
    double korScore = 80.5;
    double mathScore = 50.6;
    double engScore = 70.8;
    int totalScore = (int)Math.floor(korScore + mathScore + engScore);
    int avgScore = (int)Math.floor(totalScore / 3);
    System.out.println("총점 : " + totalScore);
    System.out.println("평균 : " + avgScore);
  }
}
