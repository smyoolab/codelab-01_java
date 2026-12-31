package com.oghiraffers.section02.abstractclass;

public class Application {

    public static void main(String[] args) {

        // 추상 클래스를 참조 변수 타입으로 사용 가능한가? (O)
        Product p;

        /* 추상 클래스인 Product 참조 변수의 묶음(배열) 생성 */
        Product[] products = new Product[2];
        // products[0] = new Product();    // 추상클래스는 인스턴스 생성 불가

        // 추상 클래스 참조 변수로 자식 인스턴스를 참조 가능한가? (O)
        // (업캐스팅 상태)
        products[0] = new SmartPhone();
        products[1] = new SmartWatch();

        for (int i = 0; i < products.length; i++) {
            /* 동적 바인딩을 이용한 메서드 호출 */
            products[i].abstMethod();

            /* 업캐스팅으로 부모추상클래스의 고유 메서드 호출 가능 */
            products[i].nonStaticMethod();
            products[i].staticMethod();
        }

        System.out.println("\n=====================\n");

        /* 추상클래스를 상속 받으면 부모추상클래스의 고유 메서드를 상속 받아 사용 할 수 있음 */
        SmartPhone smartPhone = new SmartPhone();
        smartPhone.nonStaticMethod();
        smartPhone.staticMethod();
    }
}
