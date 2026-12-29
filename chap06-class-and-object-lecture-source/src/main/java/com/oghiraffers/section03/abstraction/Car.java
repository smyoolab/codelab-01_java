package com.oghiraffers.section03.abstraction;

public class Car {

    // 필드(속성)
    private boolean isOn;   // 시동 여부
    private int speed;      // 현재 시속

    // 메서드(기능)
    /** 시동 걸기 */
    public void startUp() {
        // 시동이 걸린 경우 : "이미 시동이 걸려 있습니다." 출력
        if(isOn) {
            System.out.println("이미 시동이 걸려 있습니다.");

        // 시동이 안 걸린 경우 : isOn의 값을 true로 변경, "시동을 걸었습니다." 출력
        } else {
            this.isOn = true;
            System.out.println("시동을 걸었습니다.");
        }
    }

    /** 앞으로 가기 */
    public void go(){
        if(isOn){
            System.out.println("차가 움직입니다.");
            this.speed += 10;
            System.out.println("현재 차의 시속은 " + speed + "km/h 입니다.");
        } else {
            System.out.println("시동이 걸려 있지 않습니다. 시동을 먼저 걸어주세요.");
        }
    }

    /** 멈추기 */
    public void stop() {
        if(isOn){
            if(this.speed > 0) {
                System.out.println("브레이크를 밟았습니다.");
                this.speed -= 10;
                System.out.println("현재 차의 시속은 " + speed + "km/h 입니다.");
            } else {
                System.out.println("차가 멈춰 있습니다.");
            }
        }
    }

    /** 시동 끄기 */
    public void turnOff() {
        if(isOn) {
            if(this.speed > 0) {
                System.out.println("달리는 중에는 시동을 끌 수 없습니다.");
                this.speed -= 10;
                System.out.println("현재 차의 시속은 " + speed + "km/h 입니다.");
            } else {
                System.out.println("시동을 끕니다.");
                isOn = false;
            }
        } else {
            System.out.println("이미 시동이 꺼져 있습니다.");
        }
    }

}
