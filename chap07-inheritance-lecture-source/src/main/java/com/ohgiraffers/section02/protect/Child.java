package com.ohgiraffers.section02.protect;

import com.ohgiraffers.section02.finalkeyword.SuperClass;

public class Child extends SuperClass {

    /* protected 접근 제어자
     * - 같은 패키지 + 상속 관계까지 범위
     *
     * (default) 접근 제어자
     * - 같은 패키지 범위
     * - 아무것도 작성하지 않아야 한다.
     * */

    /* 부모클래스 메서드
    * private void test1(){}
    * void test2(){}
    * protected void test3(){}
    * public void test4(){}
    * */

    public void method(){
        // test1();
        // test2();
        test3();  // 상속관계 OK - protected
        test4();  // public OK - public
    }

}
