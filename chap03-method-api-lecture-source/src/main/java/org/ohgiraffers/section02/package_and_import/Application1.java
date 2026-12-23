package org.ohgiraffers.section02.package_and_import;

public class Application1 {

    public static void main(String[] args) {
        // 실제 클래스 명 == 패키지명 + 클래스명

        /*
        다른 패키지에 존재하는 클래스를 가져와서 사용하려면
        어디에서 위치한 클래스인지 패키지명 + 클래스명을 모두 명시
        */
        org.ohgiraffers.section01.method.Calculator cal = new org.ohgiraffers.section01.method.Calculator();

        System.out.println("add : " + cal.add(500,600));
        System.out.println("minus : " + cal.minus(1000,600));
        System.out.println("multi : " + cal.multi(1000,600));
        System.out.println("divide : " + cal.divide(1000,600));
        System.out.println("mod : " + cal.mod(1000,600));
    }
}
