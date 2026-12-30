package com.oghiraffers.section07.initblock;

public class Product {

    /* 필드(==멤버 변수)
    * 1. 인스턴스 변수 (non-static)
    *   - 생성 : new 연산자에 의해서 생성
    *   - 소멸 : 참조되지 않을 때 GC에 의해서 제거
    *   - 소멸상황 : Heap 영역의 객체를 매핑하던 참조 주소를 잃었을 경우,
    *               예시) 인스턴스 변수 = null 또는 얕은복사로 다른 참조주소를 연결하여
    *                    기존 참조주소가 미아가 될 경우...
    * 2. 클래스 변수 (static)
    *   - 생성 : 프로그램 실행 시
    *   - 소멸 : 프로그램 종료 시
    * */

    /* 1. JVM 기본 값 */
    private int productNumber;

    /* 2. 명시적 초기화 */
    private String name = "머랭롤";    // 변수에 직접 값 대입
    private int price = 8000;
    private static String brand = "투썸";

    /* 3. 초기화 블럭 */
    /* 인스턴스 초기화 블럭 */
    {
        price = 13000;
        System.out.println("인스턴스 초기화 블럭 동작함.");
    }

    /* static 초기화 블록 (클래스 변수 초기화 용도)
    *   - 프로그램 실행 시 1회만 동작함
    * */
    static {
        // price = 10000;   // 프로그램 시작 시점에 Product 인스턴스 생성 X
                            // -> 인스턴스 변수 price 초기화 불가능
        brand = "매머드";
        System.out.println("static 초기화 블럭 동작함.");
    }

    /* 4. 생성자 */
    /* 기본 생성자 */
    public Product() {
        System.out.println("기본 생성자 동작함.");
    }

    /* 매개변수 생성자 */
    public Product(int price){
        this.price = price;
        System.out.println("매개 변수 생성자 동작함.");
    }

    /** 객체에 저장된 필드 값을 하나의 문자열로 만들어서 반환하는 메서드 */
    public String getInfomation() {
        /* String.format("") : printf처럼 문자열을 패턴으로
        *                      입력하여 완성된 문자열을 반환 */
        return String.format("productNumber: %d , name: %s , price: %d , brand: %s",
                productNumber, name, price, Product.brand);
    }

}
