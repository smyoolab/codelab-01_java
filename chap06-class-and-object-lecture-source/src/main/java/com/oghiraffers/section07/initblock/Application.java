package com.oghiraffers.section07.initblock;

public class Application {

    public static void main(String[] args) {
        Product p1 = new Product();
        System.out.println(p1.getInfomation());

        System.out.println("-----------------");

        Product p2 = new Product(50000);
        System.out.println(p2.getInfomation());
    }
}
