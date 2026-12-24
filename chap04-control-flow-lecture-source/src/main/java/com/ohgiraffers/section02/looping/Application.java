package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        A_for a_for = new A_for();
        B_nestedFor b_nestedFor = new B_nestedFor();
        C_while c_while = new C_while();

        //a_for.testSimpleForStatement();
        //a_for.testForExample();
        //a_for.testForExample2();
        //a_for.testForExample3();
        //a_for.testForExample4();
        //a_for.testForExample5();

        //b_nestedFor.printTable();
        //b_nestedFor.printTable2();
        //b_nestedFor.printGugudan();
        //b_nestedFor.printTriangleStar();

        //c_while.testsimpleWhileStatement();
        //c_while.testWhileExample1();
        //c_while.testDoWhileExample1();

        /* switch + do ~ while */
        Scanner sc = new Scanner(System.in);
        int inputVal = 0;

        do {
            System.out.println("==== while 예시 선택 메뉴 ====");
            System.out.println("1. testsimpleWhileStatement()");
            System.out.println("2. testWhileExample1()");
            System.out.println("3. testDoWhileExample1()");
            System.out.println("0. 종료");
            System.out.print("메뉴 번호 입력 >>> ");

            inputVal = sc.nextInt();

            switch (inputVal) {
                case 1 : c_while.testsimpleWhileStatement(); break;
                case 2 : c_while.testWhileExample1(); break;
                case 3 : c_while.testDoWhileExample1(); break;
                case 0 : System.out.println("==== 프로그램 종료 ===="); break;
                default :
                    System.out.println("메뉴에 없는 번호 입니다.");
            }
        } while (inputVal != 0);

    }
}
