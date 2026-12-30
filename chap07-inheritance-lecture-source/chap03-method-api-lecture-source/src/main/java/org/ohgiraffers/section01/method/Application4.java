package org.ohgiraffers.section01.method;

public class Application4 {
    public static void main(String[] args) {

        //  메서드 호출
        Application4 application4 = new Application4();
        int result = application4.testMethod();
        System.out.println("result = " + result);

        /* 메서드 호출 시 값 전달하고 리턴값 돌려 받기 */
        System.out.println( application4.twoNumberSum(10.2,4.6));
    }

    // 리턴 타입(반환형)
    // - void : 리턴할 값이 없음
    // - 기본 자료형 : 메서드가 종료되고 호출한 곳으로 돌아갈 때
    //                기본 자료형 값을 들고 돌아감
    // - String : 메서드가 종료되고 호출한 곳으로 돌아 갈 때
    //            String을 들고 돌아감
    public int testMethod(){
        // return 들고 돌아갈 값;
        return 1234;
    }

    /**
     *  전달 받은 두 실수를 더해서 반환하는 메서드
     * @param num1
     * @param num2
     * @return num1 + num2
     */
    public double twoNumberSum(double num1, double num2){

        return num1 + num2;

    }
}
