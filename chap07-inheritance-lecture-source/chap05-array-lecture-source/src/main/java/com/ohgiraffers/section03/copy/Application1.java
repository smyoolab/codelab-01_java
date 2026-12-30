package com.ohgiraffers.section03.copy;

import java.util.Arrays;

public class Application1 {

    public static void main(String[] args) {
        /* 얕은 복사 : 주소만 복사하여 같은 객체(배열)을 참조하는 것 */

        /* 원본 배열 */
        int[] origin ={1, 2, 3, 4, 5};

        /* 얕은 복사 적용 */
        int[] copyArr = origin; // origin 배열에 연결되어 있는 배열 주소만 복사

        /* hashCode() 확인 */
        System.out.println("origin.hashCode  = " + origin.hashCode());
        System.out.println("copyArr.hashCode = " + copyArr.hashCode());

        /* 배열에 저장된 값 출력해서 확인 */
        // Arrays.toString() : 배열을 하나의 문자열로 만들어서 반환
        System.out.println(Arrays.toString(origin));
        System.out.println(Arrays.toString(copyArr));

        /* 얕은 복사 적용시 같이 참조하는 주소의 배열 데이터가 변경될 경우 함께 영향 받는 것을 확인 */
        origin[0] = 100;
        System.out.println(Arrays.toString(origin));
        System.out.println(Arrays.toString(copyArr));


    }
}
