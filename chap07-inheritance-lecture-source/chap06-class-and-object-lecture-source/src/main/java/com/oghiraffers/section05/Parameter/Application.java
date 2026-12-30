package com.oghiraffers.section05.Parameter;

import java.util.Arrays;

public class Application {

    public static void main(String[] args) {
        /* 메서드 호출 시 전달 가능한 자료형
        * - 기본 자료형 (실제 값(data) 저장)
        * - 기본 자료형 배열, 클래스 자료형, 클래스 자료형 배열, 가변 인자
        *   (주소 값(reference) 저장)
        * */
        ParameterTest pTest = new ParameterTest();

        /* 메서드 호출 시 전달인자에 작성된 변수는
        *  변수가 아닌 "저장된 값만 복사"해서 메서드로 전달한다.
        * */
        int num = 0;
        pTest.testPrimitiveTypeParameter(num);

        /* 배열의 참조 주소가 복사되어 전달 되므로 "얕은복사"가 되어
        *  매개 변수 배열의 요소 값이 변경됨
        * */
        int[] iarr = {1,2,3,4,5};
        pTest.testPrimitiveTypeArrayParameter(iarr);
        System.out.println("iarr = " + Arrays.toString(iarr));

        /* rectangle에 저장된 값 == 생성된 Rectangle 인스턴스 참조 주소가
        *  전달되어 얕은 복사가 이루어저 rectangle 필드 변수에 값이 변경됨
        * */
        Rectangle rectangle = new Rectangle(0, 0);
        pTest.testClassTypeParameter(rectangle);
        System.out.println("rectangle width = " + rectangle.getWidth());
        System.out.println("rectangle height = " + rectangle.getHeight());

        /* 매개 변수를 가변 인자로 전달 방법 확인 */
        pTest.testVariableLengthArrayParameter("김유신", "게임", "영화", "독서", "주식", "등산", "드라이브");
        pTest.testVariableLengthArrayParameter("이순신", "국궁", "검술", "서예");
    }
}
