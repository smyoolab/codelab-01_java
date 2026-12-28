package com.ohgiraffers.section01.array;

public class Application1 {

    public static void main(String[] args) {
        /* 배열 선언 */
        int arr1[]; // int[] 주소를 저장할 참조형 변수 선언
        int[] arr2;

        /* 배열 할당 */
        arr1 = new int[5];  // heap에 생성된 int[]의 주소를 arr에 대입
                            // == arr1이 생성된 int[]을 참조함
        // new : heap 영역에 새로운 배열/객체 할당 후 주소 반환
        // int[5] : int형 변수 5개를 생성 -> 5개의 묶음 == int[] 자료형
        //          각각 0부터 시작하는 index 번호 부여

        /* 배열 요소에 접근하여 값 대입하기 */
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        arr1[3] = 40;
        arr1[4] = 50;

        /* 배열 요소에 접근하여 값 출력하기 (배열 + for문) */
        // arr1.length : arr1이 참조하는 배열의 길이를 반환
        for (int i=0; i<arr1.length; i++) {
            System.out.println("arr1["+i+"] = " + arr1[i]);
        }

        System.out.println("==== 향상된 for문 ====");
        /* 향상된 for문
        * [작성법]
        * for(배열 요소를 저장할 변수 선언 : 배열명){
        *   반복 수행할 코드
        * }
        * - 작성된 배열의 첫 번째 요소(0) 부터
        *   마지막 요소(배열.length-1) 까지
        *   하나씩 순차적으로 변수에 저장하는 반복문
        * */
        for (int item : arr1) {
            System.out.println(item);
        }

        /* 향상된 for문 + 배열 + 약간의 응용 */
        // arr1에 저장된 모든 배열 요소의 합 구하기
        // 1. 일반 for문
        int forSum1 = 0;
        for (int i = 0; i < arr1.length; i++) {
            forSum1 += arr1[i];
        }
        System.out.println("배열 요소 합1 = " + forSum1);

        // 2. 향상된 for문
        int forSum2 = 0;
        for (int item : arr1) {
            forSum2 += item;
        }
        System.out.println("배열 요소 합2 = " + forSum2);

    }
}
