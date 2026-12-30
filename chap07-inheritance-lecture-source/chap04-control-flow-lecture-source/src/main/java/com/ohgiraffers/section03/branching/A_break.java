package com.ohgiraffers.section03.branching;

public class A_break {
    /* 분기문 : 반복문(for, while) 수행 중 멈추거나
    *          다음 반복으로 넘어가게 하는 구문
    * */

    /* break(반복문 종료) 사용 확인
    * - break는 가장 인접한 반복문을 멈춤
    * */
    public void testSimpleBreakStatement() {
        int sum = 0;
        int i = 1;

        while(true) {    // 무한 반복(무한 루프)
            if(i > 100) break;
            sum += i++;
        }

        System.out.println("sum = " + sum);
    }

    /** 인접한 반복문 break 여부 확인하기
    * */
    public void testSimpleBreakStatement2(){
        for (int i = 2; i < 10; i++) {
            if(i > 5) break;

            for (int j = 1; j < 10; j++) {
                if(j == 1) System.out.println("==== "+i+"단 ====");
                if(j > 5) break;    // 인접한 반복문만 멈춤
                System.out.printf("%d X %d = %d %s", i, j, (i*j), "\n");
            }

            System.out.println();
        }
    }

    /* 중첩 반복문 내에서 break문 사용 시 이름을 지정하면
    * 같은 이름의 for문까지 jump하여 멈추게 할 수 있다.
    * */
    public void testJumpBreak() {

        label_a:  // for(;;) 구문에 대한 이름 지정
        for(;;) {    // 무한 반복
            for(int i = 0; i < 10; i++) {
                System.out.println(i);

                if(i == 5) break label_a;
            }
        }
    }
}
