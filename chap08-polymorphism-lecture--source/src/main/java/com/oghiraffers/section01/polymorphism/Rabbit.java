package com.oghiraffers.section01.polymorphism;

public class Rabbit extends Animal {

    private String animalName = "토끼";

    @Override
    public void eat() {
        System.out.println(animalName+"는 당근을 먹습니다.");
    }

    @Override
    public void move() {
        System.out.println(animalName+"는 뒷발로 움직입니다.");
    }

    @Override
    public void sleep() {
        System.out.println(animalName+"는 움크리고 잡니다.");
    }

    public void jump(){
        System.out.println(animalName+"는 깡총깡총 뜁니다.");
    }
}
