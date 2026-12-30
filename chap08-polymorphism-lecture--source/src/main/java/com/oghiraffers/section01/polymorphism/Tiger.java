package com.oghiraffers.section01.polymorphism;

public class Tiger extends Animal {

    private String animalName = "호랑이";

    @Override
    public void eat() {
        System.out.println(animalName+"는 고기를 뜯어 먹습니다.");
    }

    @Override
    public void move() {
        System.out.println(animalName+"는 위엄있게 움직입니다.");
    }

    @Override
    public void sleep() {
        System.out.println(animalName+"는 드르렁 코를 골면서 잡니다.");
    }

    public void bite(){
        System.out.println(animalName+"는 이빨로 물어 뜯습니다.");
    }
}
