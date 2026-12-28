package com.oghiraffers.section02.encapsulation.problem2;

public class Application {

    /* 객체의 필드에 직접 접근하면 발생하는 유지보수 문제점 */
    public static void main(String[] args) {
        Monster monster1 = new Monster();
        //monster1.name = "드라큘라"; // 직접 접근
        monster1.setInfo("드라큘라"); // 간접 접근
        monster1.hp = 200;
        // System.out.println("monster1 name : " + monster1.name);   // 직접 접근
        System.out.println("monster1 name : " + monster1.getInfo()); // 간접 접근
        System.out.println("monster1 hp : " + monster1.hp);

        Monster monster2 = new Monster();
        monster2.setInfo("프랑켄슈타인");
        monster2.setHp(300);       // Monster 객체의 필드에 간접 접근
        System.out.println("monster2 name : " + monster2.getInfo()); // 간접 접근
        System.out.println("monster2 hp : " + monster2.hp);

        Monster monster3 = new Monster();
        monster3.setInfo("미이라");
        monster3.setHp(-400);      // Monster 객체의 필드에 간접 접근
        System.out.println("monster3 name : " + monster3.getInfo()); // 간접 접근
        System.out.println("monster3 hp : " + monster3.hp);
    }
}
