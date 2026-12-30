package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class C_while {

    /* while 단독 사용 */
    public void testsimpleWhileStatement(){
        // 0 ~ 9 반복
        for (int i = 0; i < 10; i++) {
            System.out.printf("i = %d", i);
            System.out.println();
        }

        int index = 0;
        while(index < 10){
            System.out.printf("index = %d", index);
            System.out.println();
            index++;
        }
    }

    /* 키보드로 문자열을 입력 받아 그대로 출력하기
    * 단, "exit"가 입력 되면 반복 종료
    * */
    public void testWhileExample1(){
        Scanner sc = new Scanner(System.in);
        String inputStr = "";   // 입력 받은 문자열을 저장할 변수 선언 및 초기화

        while(!inputStr.equals("exit")){
            System.out.print("문자열 입력:");
            inputStr = sc.nextLine();
            System.out.println("입력받은 문자열 : \""+inputStr+"\" ");
        }

    }

    /* do-while문을 이용해서 최소 1회 이상 반복 확인
    *  */
    public void testDoWhileExample1(){
        Scanner sc = new Scanner(System.in);
        String inputStr = "";   // 입력 받은 문자열을 저장할 변수 선언 및 초기화

        // do - while : 최소 1회 반복을 보장하는 반복문
        do {
            System.out.print("문자열 입력:");
            inputStr = sc.nextLine();
            System.out.println("입력받은 문자열 : \""+inputStr+"\" ");
        } while(!inputStr.equals("exit"));

        System.out.println("==== 프로그램 종료 ====");
    }

}
