package com.ohgiraffers.section02.finalkeyword;

public class SubClass extends SuperClass {

    @Override
    public void methodA() {}    // 오류 없음

    //@Override
    //public void methodB() {}  // 부모 클래스에서 final 메서드로 정의되어서 오버라이딩 불가능
}
