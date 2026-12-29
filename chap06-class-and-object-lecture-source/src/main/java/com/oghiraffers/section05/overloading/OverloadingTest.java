package com.oghiraffers.section05.overloading;

public class OverloadingTest {
    /* [오버로딩]
     *  동일한 클래스 내에는 동일한 이름의 생성자 혹은 메서드를 작성하지 못한다.
     *  하지만 매개변수의 [타입, 개수, 순서]를 다르게 작성하면 서로 다른 생성자나
     *  메서드로 인식하기 때문에 동일한 이름의 생성자나 메서드를 여러 개 작성할
     *  수 있게 해준다. 이것을 오버로딩(overloading)이라고 한다.
     *
     * - 같은 클래스 내에서 같은 이름의 메서드를 작성하는 기법
     *
     * 사용 이유
     * - 매개 변수의 종류에 따라서 메서드 동작이 조금씩 달라지는 경우
     *   서로 다른 이름으로 메서드를 관리하면 어렵기 때문에
     *   하나의 이름으로 관리
     *
     * 성립 조건
     * 1. 메서드 이름이 같아야 한다.
     * 2. 매개변수의 타입, 순서, 개수 중 하나라도 달라야 한다.
     * 3. 접근제어자, 반환형, 예외처리 무관 (신경 X)
     * */

    public static void main(String[] args) {
        OverloadingTest overloadingTest = new OverloadingTest();
    }

    public void test(){}
    public int test(int num){ return 1; }        // 매개 변수 개수 다름
    private void test(double num){}              // 타입 다름
    public void test(double num, String name){}  // 개수 다름
    public void test(String name, double num){}  // 순서 다름
    public void test(String a, String b){}       // 타입 다름

    // 에러 발생 -> 변수명이 달라져도 타입, 순서, 개수가 모두 일치하므로 오버로딩 성립 X
    // public void test(String b, String a){}

}
