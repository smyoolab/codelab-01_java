package com.ohgiraffers.section02.looping;

import java.util.Random;
import java.util.Scanner;

public class A_for {
    /* for( (1)초기식; (2)조건식 ; (4)증감식  ){
        (3) 조건식이 true일 때 반복 수행할 구문
       }

       실행 순서 :
       1회전 : 1 -> 2 -> 3 -> 4
       2회전 이후 : 2 -> 3 -> 4
       조건식이 false가 되는 순간 반복 종료
    */
    /* 단순 for 문 */
    public void testSimpleForStatement(){
        // 1 ~ 10까지 차례대로 출력
        for (int i=1; i<=10; i++) {
            System.out.println("i = " + i);
        }
    }

    /* 로또 번호 6개 생성 (중복 제거X, 정렱) */
    public void testForExample(){
        Random random = new Random();

        for (int i=0; i<6; i++) {
            // 1 ~ 45 사이 난수
            System.out.println("로또 번호 난수 생성 = " + (random.nextInt(45)+1));
        }
    }

    /* 1부터 100까지의 합 */
    public void testForExample2() {
        int resultSum = 0;

        for (int i=0; i<=100; i++) {
            resultSum += i;
        }
        
        System.out.println("1부터 100까지의 합 = " + resultSum);
    }

    /* 1부터 N 까지의 합 */
    public void testForExample3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("합계 할 숫자 입력해 주세요 (1 보다 큰 정수) : ");
        int inputNum = sc.nextInt();

        int resultSum = 0;
        for (int i=0; i<=inputNum; i++) {
            resultSum += i;
        }

        System.out.println("1부터 "+inputNum+"까지의 합 = " + resultSum);
    }

    /* [방식 1] 사용자로 부터 2개의 값을 입력 받아
    *  둘 중 작은 값 이상 큰 값 이하까지의 합 구하기
    * */
    public void testForExample4() {
        Scanner sc = new Scanner(System.in);
        System.out.print("시작값 : ");
        int input1 = sc.nextInt();

        System.out.print("종료값 : ");
        int input2 = sc.nextInt();

        int min = 0;
        int max = 0;

        // 최대 최소 구하기 - 방법 1
        if(input1 < input2){
            min = input1;
            max = input2;
        } else {
            min = input2;
            max = input1;
        }

        System.out.println("시작값 = " + min);
        System.out.println("종료값 = " + max);

        int resultSum = 0;
        for (int i=min; i<=max; i++) {
            resultSum += i;
        }

        System.out.println(min + "부터 " + max + "까지의 합 = " + resultSum);
    }

    /* [방식 2] 사용자로 부터 2개의 값을 입력 받아
    *  둘 중 작은 값 이상 큰 값 이하까지의 합 구하기
    * */
    public void testForExample5() {
        Scanner sc = new Scanner(System.in);
        System.out.print("시작값 : ");
        int input1 = sc.nextInt();

        System.out.print("종료값 : ");
        int input2 = sc.nextInt();

        int min = 0;
        int max = 0;

        // 최대 최소 구하기 - 방법 2
        min = Math.min(input1, input2);
        max = Math.max(input1, input2);

        System.out.println("시작값 = " + min);
        System.out.println("종료값 = " + max);

        int resultSum = 0;
        for (int i=min; i<=max; i++) {
            resultSum += i;
        }

        System.out.println(min + "부터 " + max + "까지의 합 = " + resultSum);
        sc.close();
    }


}
