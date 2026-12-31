package com.oghiraffers.section03.interfaceimplements;

public interface InterProduct {

    // 모든 필드는 public static final만 가능하다.
    // 상수형 필드(public static final을 작성하지 않아도 자동으로 붙음)
    public static final double PI1 = 3.1415;
    public static final int MAX_NUM = 100;

    // public static final을 생략해도 자동으로 작성된다.(생략 가능)
    int MIN_NUM = 0;
    double PI2 = 3.14;

    // 생성자는 가질 수 없다!
    // public InterProduct(){}

    // 추상 메서드 (묵시적으로 모든 메서드는 public abstract)
    // 기본적으로 메소드는 public abstract여야 한다.
    public abstract void nonStaticmethod();

    // public abstract를 생략해도 자동으로 작성된다.(생략 가능)
    void abstMethod();

    /* jdk 1.8(java 8)에서 추가된 기능 */
    /* 1) static 메서드 선언 , 정의가 가능하다. */
    public static void staticMethod(){
        System.out.println("InterProduct에 정의된 staticMethod()");
    }

    /* 2) default 메서드 선언, 정의할 수 있다
    *   - default 키워드 명시
    *   - non-static 메서드만 가능
    *   - 오버라이딩이 강제되지 않는다.
    * */
    public default void defaultMethod(){
        System.out.println("InterProduct에 정의된 defaultMethod()");
    }
}
