package com.oghiraffers.section03.interfaceimplements;

public class Application2 {

    public static void main(String[] args) {

        Calculrator calculrator = new YSMCalculrator();
        //Calculrator calculrator = new JHSCalculrator();

        System.out.println("plus = " + calculrator.plus(1,2));
        System.out.println("minus = " + calculrator.minus(3,2));
        System.out.println("multiple = " + calculrator.multiple(2,3));
        System.out.println("divided = " + calculrator.divided(6,3));
        System.out.println("mod = " + calculrator.mod(5,2));

    }
}
