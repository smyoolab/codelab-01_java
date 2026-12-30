package com.oghiraffers.section01.polymorphism;

public class Goat extends Animal {

    private String animalName = "염소";

    @Override
    public void eat() {
        System.out.println(animalName+"는 풀을 뜯어 먹습니다.");
    }

    @Override
    public void move() {
        System.out.println(animalName+"는 절벽을 오르내립니다.");
    }

    @Override
    public void sleep() {
        System.out.println(animalName+"는 옆으로 누워서 잡니다.");
    }

    public void heading(){
        System.out.println(animalName+"는 박치기를 합니다.");
    }
}
