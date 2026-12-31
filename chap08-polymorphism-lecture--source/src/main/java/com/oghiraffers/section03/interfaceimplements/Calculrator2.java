package com.oghiraffers.section03.interfaceimplements;

public interface Calculrator2 {
    // public static final 묵시적 적용됨
    double PI = 3.14;
    int MAX_NUM = 100;
    int MIN_NUM = -100;

    // public abstract
    int plus(int num1, int num2);

    int minus(int num1, int num2);

    int multiple(int num1, int num2);

    double divided(int num1, int num2);

    int mod(int num1, int num2);
}
