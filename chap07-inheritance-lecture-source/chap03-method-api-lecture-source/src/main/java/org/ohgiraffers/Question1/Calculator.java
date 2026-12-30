package org.ohgiraffers.Question1;

public class Calculator {
    /*Calculator
    - checkMethod(): void 설명 : 함수 호출, 확인용 메소드
    - sumTwoNumber(a:int, b:int): int 설명 : 두 수를 입력 받아 합을 리턴한다.
    - minusTwoNumber(a:int, b:int): int 설명 : 두 수를 입력 받아 차를 리턴한다.
    - multiTwoNumber(a:int, b:int): int 설명 : 두 수를 입력 받아 곱한 값을 리턴한다.
    - divideTwoNumber(a:int, b:int): int 설명 : 두 수를 입력 받아 나눈 값을 리턴한다.
    */

    // 함수 호출, 확인용 메소드
    public void checkMethod() {
        System.out.println("메소트 호출 확인");
    }

    /** 두 수를 입력 받아 합을 리턴한다. */
    public int sumTwoNumber(int a, int b) {
        int result = a + b;
        System.out.printf("%d와(과) %d의 합 : %d", a, b, result);
        System.out.println();
        return result;
    }

    /** 두 수를 입력 받아 차를 리턴한다. */
    public int minusTwoNumber(int a, int b) {
        int result = a - b;
        System.out.printf("%d와(과) %d의 차 : %d", a, b, result);
        System.out.println();
        return result;
    }

    /** 두 수를 입력 받아 곱한 값을 리턴한다. */
    public int multiTwoNumber(int a, int b) {
        int result = a * b;
        System.out.printf("%d와(과) %d의 곱 : %d", a, b, result);
        System.out.println();
        return result;
    }

    /** 두 수를 입력 받아 나눈 값을 리턴한다. */
    public int divideTwoNumber(int a, int b) {
        int result = a / b;
        System.out.printf("%d와(과) %d의 나눈 후 몫 : %d", a, b, result);
        return result;
    }
}
