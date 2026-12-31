package com.oghiraffers.section03.interfaceimplements;

public class YSMCalculrator implements Calculrator, Calculrator2 {

    @Override
    public int plus(int num1, int num2) {
        int result = num1 + num2;
        System.out.println("YSMCalculrator plus : "+num1+" + "+num2+" = " + result);
        return result;
    }

    @Override
    public int minus(int num1, int num2) {
        return num1 - num2;
    }

    @Override
    public int multiple(int num1, int num2) {
        return num1 * num2;
    }

    @Override
    public double divided(int num1, int num2) {
        return (double)num1 / num2;
    }

    @Override
    public int mod(int num1, int num2) {
        return num1 % num2;
    }
}
