package com.ohgiraffers.section01.literal;
// package == folder == directory
// 현재 클래스의 패키지 위치를 명시

/*
* 범위주석
*/

public class Application1 {
    // main method : 자바 프로그램을 실행 시키는 구문
    public static void main(String[] args) {
        // 리터럴 출력

        // System.out.println();
        // -> 시스템 기본 장치(console)에 출력(print) 후 줄바꿈(line)

        // a. 숫자 형태의 값 출력
        System.out.println(123);
        System.out.println(1.23);

        // b. 문자 형태의 값 출력
        System.out.println('a');
        // sout = System.out.println()의 snippet(약어)
        System.out.println('1');
        // System.out.println('ab');    // ''내에는 한 글자만 작성 가능
        // System.out.println('');      // ''내에는 한 글자 필수 작성

        // c. 문자열 형태의 값 출력
        System.out.println("안녕하세요");     // 문자열은 "" 쌍따옴표로 감싸져 있어야 한다.
        System.out.println("123");          // 정수X, 문자X, 문자열O
        System.out.println("a");            // 한 글자만 들어가도 문자열
                                            // 'a' == "a" -> false
        System.out.println("");             // 빈 문자열 : 내용은 없지만 "" 감싸짐 == 문자열

        // d. 논리 형태의 값 출력
        System.out.println(true);
        System.out.println(false);
    }
}
