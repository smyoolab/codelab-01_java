package com.ohgiraffers.section02.dimensional;

public class Application2 {

    public static void main(String[] args) {
        /* 2차원 가변 배열
        *   - 1차원 배열 할당을 각각 지정해야 구현 가능
        * */
        int[][] arr = new int[3][];

        /* 각 1차원 배열 참조 변수(행) 마다 길이가 다른 1차원 배열 할당 */
        arr[0] = new int[4];
        arr[1] = new int[3];
        arr[2] = new int[5];

        int inputValue = 1;
        for (int i = 0; i < arr.length; i++) {
            System.out.println("arr["+i+"] 행 길이 = " + arr[i].length);

            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = inputValue++;
                System.out.printf("arr[%d][%d] == %d\n", i, j, arr[i][j]);
            }

            System.out.println();
        }

    }
}
