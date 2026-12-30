package com.ohgiraffers.section02.dimensional;

public class Application1 {

    public static void main(String[] args) {
        /* 다차원 배열 구조 이해 */

        /* 1. 2차원 배열 변수 선언 */
        int[][] iarr1;
        int iarr2[][];
        int[] iarr3[];

        /* 2. 2차원 배열 할당
        *   - 2차원 배열 == 1차원 배열 참조 변수의 묶음
        * */
        // iarr1 = new int[][];    // 크기 지정 X -> 생성 불가
        // iarr1 = new int[][4];   // 1차원 배열 참조 변수 묶음의 크기 지정 X -> 생성 불가
        iarr1 = new int[3][];      // 1차원 배열 참조 변수 묶음의 크기 지정 O

        /* 3. 1차원 배열 참조 변수마다 1차원 배열 할당
        *     주소를 관리하는 배열의 인덱스마다 배열을 할당한다.(heap)
        * */
        iarr1[0] = new int[4];
        iarr1[1] = new int[4];
        iarr1[2] = new int[4];

        /* 4. 한 번에 2차원 배열 할당 */
        iarr2 = new int[3][4];

        /* 5. 2중 for문을 이용해서 모든 배열 요소 순차적으로 접근 */
        System.out.println("iarr2.length = " + iarr2.length);   // 3 (행의 길이)

        int inputValue = 1;
        for (int i = 0; i < iarr2.length; i++) {    //  i = 0,1,2
            System.out.println("iarr2["+i+"].length = " + iarr2[i].length);   // 4 (열의 길이)

            for (int j = 0; j < iarr2[i].length; j++) { // j = 0,1,2,3
                iarr2[i][j] = inputValue++;
                System.out.printf("iarr2[%d][%d] == %d\n", i, j, iarr2[i][j]);
            }
        }

    }
}
