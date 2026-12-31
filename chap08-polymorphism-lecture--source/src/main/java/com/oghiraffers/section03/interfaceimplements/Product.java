package com.oghiraffers.section03.interfaceimplements;

/* 부모 클래스 - 상속(extands) - 자식 클래스
*  부모 인터페이스 - 상속(implements:"구현") - 자식 클래스
*  부모 인터페이스 - 상속(extands) - 자식 인터페이스
*  부모 클래스 - 상속(X,불가) - 자식 인터페이스
*
* - 클래스는 단일 상속만 가능
* - 인터페이스는 다중 상속이 가능함
* */
// 클래스 상속은 extends 키워드가 implements 키워드 보다 먼저 선언되어 순서대로 작성해야 한다.
public class Product extends Object implements InterProduct, java.io.Serializable {

    @Override
    public void nonStaticmethod() {
        System.out.println("Product가 구현한 nonStaticMethod()");
    }

    @Override
    public void abstMethod() {
        System.out.println("Product가 구현한 abstMethod()");
    }
}
