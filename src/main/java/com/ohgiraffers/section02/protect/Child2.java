package com.ohgiraffers.section02.protect;

import com.ohgiraffers.section02.finalkeyword.SuperClass;

public class Child2 {

    public void method() {
        SuperClass sClass = new SuperClass();

        // Child2 클래스는 SuperClass를 상속 받지 않아
        // protected 접근 불가
        //sClass.test3();

        sClass.test4();
    }
}
