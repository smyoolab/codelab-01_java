package com.ohgiraffers.section03.branching;

public class B_continue {

    /* 
    * continue: 다음 반복으로 넘어가기
    * */
    public void testSimpleContinueStatement() {
        for (int i = 0; i < 10; i++) {
            // i가 짝수일 경우에 다음 반복으로 넘어가기
            if(i%2 == 0) continue;
            System.out.println("i = " + i);
        }
    }

    /*
    * 1 ~ 100까지 출력하기
    * 단, 4의 배수 또는 5의 배수는 제외
    * */
    public void testSimpleContinueStatement2() {
        for (int i = 1; i < 101; i++) {
            // 4의 배수 또는 5의 배수는 경우에 다음 반복으로 넘어가기
            if( i % 4 == 0 || i % 5 == 0) continue;
            System.out.println("i = " + i);
        }
    }

    /** 인접한 반복문 continue 여부 확인하기
     * */
    public void testSimpleContinueStatement3(){
        for (int i = 2; i < 10; i++) {
            if(i == 5) continue;

            for (int j = 1; j < 10; j++) {
                if(j == 1) System.out.println("==== "+i+"단 ====");
                if(j == 5) continue;
                System.out.printf("%d X %d = %d %s", i, j, (i*j), "\n");
            }

            System.out.println();
        }
    }

    /* 중첩 반복문 내에서 continue문 사용 시 이름을 지정하면
     * 같은 이름의 for문까지 jump하여 멈추게 할 수 있다.
     * */
    public void testJumpContinue() {
        int stopNum = 0;
        label_a:  // for(;;) 구문에 대한 이름 지정
        for(;;) {    // 무한 반복
            for(int i = 0; i < 10; i++) {
                System.out.println(i);
                if(i == 5) continue label_a;
            }
            stopNum++;

            if(stopNum >= 10) break;
        }
    }
}
