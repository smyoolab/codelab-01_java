package com.oghiraffers.section02.abstractclass;

public class SmartWatch extends Product{

    /* 오버라이딩 규칙에 따라 접근제어자와 메서드 내용만 수정 가능 */
    @Override
    public void abstMethod() {
        System.out.println("Product의 abstMethod()를 SmartWatch가 오버라이딩함");
    }
}
