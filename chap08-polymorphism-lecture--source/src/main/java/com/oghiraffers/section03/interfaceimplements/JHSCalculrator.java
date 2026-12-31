package com.oghiraffers.section03.interfaceimplements;

public class JHSCalculrator implements Calculrator {

    @Override
    public int plus(int num1, int num2) {
        return num1 + num2;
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
        if (num2 == 0)
            return Double.POSITIVE_INFINITY;
        return (double) num1 / num2;
    }

    @Override
    public int mod(int num1, int num2) {
        int result = num1 % (num2 == 0 ? 1 : num2);
        return result;
    }
}
