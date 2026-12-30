package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class D_switch {
    /*
    switch(비교 변수 또는 식) {

		case 비교값1 :
						비교값1과 일치하는 경우 실행할 구문;
						break;
		case 비교값2 :
						비교값2와 일치하는 경우 실행할 구문;
						break;
		default :
						case에 모두 해당하지 않는 경우 실행할 구문;
						break;
    }
    */

    /* 식 : 정수 or 문자 or 문자열 결과가 반환되는 변수 또는 연산식
    *   break; : switch 구문의 수행을 멈추는 키워드
    *  */

    /* switch 사용법 */
    public void testSimpleSwitchStatement() {
        Scanner sc = new Scanner(System.in);
        System.out.println("첫번째 정수 입력 : ");
        int firstNum = sc.nextInt();

        System.out.println("두번째 정수 입력 : ");
        int secondNum = sc.nextInt();

        System.out.println("연산기호 입력[+, -, *, /, %] : ");
        char op = sc.next().charAt(0);

        int result = 0; // 연산의 결과를 저장할 변수 */

        switch(op){
            case '+' :
                result = firstNum + secondNum;
                break;
            case '-' :
                result = firstNum - secondNum;
                break;

            // 곱하기 연산기호를 'X', 'x'도 허용하기 위해 추가 Start
            case 'X' :
                System.out.println("x 선택"); // break가 없으면 다음 case로 이동
            case 'x' :
                System.out.println("x 선택"); // break가 없으면 다음 case로 이동
            // 곱하기 연산기호를 'X', 'x'도 허용하기 위해 추가 End

            case '*' :
                result = firstNum * secondNum;
                break;
            case '/' :
                result = firstNum / secondNum;
                break;
            case '%' :
                result = firstNum % secondNum;
                break;
            default :
                System.out.println("잘못된 연산자 입니다.");
                return; // 메서드를 끝내고 돌아감 (early return : 메서드를 중간에 리턴 시킴)
        }

        System.out.printf("%d %c %d = %d\n", firstNum, op, secondNum, result);
        // %d == decimal (10진수)
        // %c == character (문자 char)
        // \n == 개행문자(엔터)
    }

    /* Java 14 버전에 추가된 case 작성 방법 */
    public void improveSimpleSwitchStatement() {
        Scanner sc = new Scanner(System.in);
        System.out.println("첫번째 정수 입력 : ");
        int firstNum = sc.nextInt();

        System.out.println("두번째 정수 입력 : ");
        int secondNum = sc.nextInt();

        System.out.println("연산기호 입력[+, -, *, /, %] : ");
        char op = sc.next().charAt(0);

        int result = switch(op) {
            case '+' -> firstNum + secondNum;
            case '-' -> firstNum - secondNum;
            // 여러 케이스를 한 번에 합쳐서 작성 가능
            case 'X', 'x', '*' -> firstNum * secondNum;
            case '/' -> firstNum / secondNum;
            case '%' -> firstNum % secondNum;
            default -> {
                System.out.println("잘못된 연산자 입니다.");
                yield 0;
            }
        };

        System.out.printf("%d %c %d = %d\n", firstNum, op, secondNum, result);
        // %d == decimal (10진수)
        // %c == character (문자 char)
        // \n == 개행문자(엔터)
    }
}
