package com.ohgiraffers.section01.extand;

/* Car 클래스를 상속 받음 */
public class FireCar extends Car {

    /* 기본 생성자 */
    public FireCar(){
        /* super() 생성자
        * - 자식 객체 생성 시 부모 객체를 생성하기 위하여
        *   부모의 생성자를 호출하는메서드
        * - 미작성 시 컴파일러가 자동 추가
        * - 항상 자식 생성자 첫 번째 줄에 작성해야 함.
        *
        * - 자식 객체가 생성될 때 부모 객체가 있어야 하므로,
        *   부모 생성자를 호출해야 하는데, 부모 이름을 직접
        *   쓰는게 아니라 super라고 쓴다.
        * */

        System.out.println("FireCar 기본 생성자 호출됨");
    }

    /* FireCar만의 기능 */
    public void sprayWater(){
        System.out.println("물을 뿌립니다.");
    }

    /* 오버라이딩
    * - 부모로 부터 상속 받은 메서드를 자식이 재정의 하는 것(덮어쓰기)
    * - 성립 조건
    * 1) 메서드명, 매개 변수, 반환형 모두 동일
    * 2) 접근 제어자는 같거나 넓은 범위
    *
    * ***** Annotation 이란? *****
    * - @(엣) 시작
    * - 컴파일러를 위한 주석
    * - 컴파일러에게 상황 설명 또는 추가 명령을 내리는 구문
    * */

    /* @Override 어노테이션
    * - 역할 1 : 개발자가 메서드 오버라이딩 여부를 확인하는 용도
    * - 역할 2 : 컴파일러에게 오버라이딩 성립 요건이 맞는지 확인하라는 명령
    * */
    @Override
    public void soundHorn() {
        System.out.println("삐뽀삐뽀~~!!!");
    }

}
