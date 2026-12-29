package com.oghiraffers.section03.abstraction;

public class CarRacer {

    // 필드
    private Car car = new Car();

    /** 시동 걸기 */
    public void startUp(){
        System.out.println("[카레이서] 시동걸기");
        car.startUp();
    }

    /** 엑셀레이터 밟기 */
    public void stepAccelerator(){
        System.out.println("[카레이서] 엑셀레이터 밟기");
        car.go();
    }

    /** 브레이크 밟기 */
    public void stepBreak(){
        System.out.println("[카레이서] 브레이크 밟기");
        car.stop();
    }

    /** 시동 끄기 */
    public void turnOff(){
        System.out.println("[카레이서] 시동 끄기");
        car.turnOff();
    }

}
