package com.oghiraffers.section02.abstractclass;

/* 추상 클래스 상속 받기 -> 오버라이딩 강제화 확인
*  ※ 부모 클래스의 abstract 메소드 선언 필수
* */
public class SmartPhone extends Product {

    /* 오버라이딩 규칙에 따라 접근제어자와 메서드 내용만 수정 가능 */
    @Override
    public void abstMethod() {
        System.out.println("Product의 abstMethod()를 SmartPhone이 오버라이딩함");
    }
}
