package com.oghiraffers.section04.construtor;

import java.util.Date;

public class User {
    /* 필드 */
    private String id;
    private String pwd;
    private String name;
    private Date enrollDate;

    /* [생성자 작성법]
    * public 클래스명([매개변수]){
    *   수행할 코드
    * }
    * */

    /* 1. 기본 생성자 (Default Constructor)
     * - 매개 변수가 없는 생성자
     * - 클래스 내에 생성자가 1개도 없다면 (==0개)
     *   컴파일러에 의해서 자동으로 추가된다.
     * */
    public User() {
        System.out.println("User 기본 생성자 호출됨");
    }

    /* 2. 매개변수 있는 생성자
    * 초기화할 필드가 여러 개 있을 경우 사용
    * */
    public User(String id, String pwd, String name) {
        this.id = id;
        this.pwd = pwd;
        this.name = name;
        System.out.println("User 생성과 동시에 id, pwd, name 초기화");
    }

    /* 3. this() 생성자를 이용한 코드 중복 제거 */
    public User(String id, String pwd, String name, Date enrollDate) {
        this(id, pwd, name);    // 같은 클래스 내 다른 생성자 호출 시 this() 작성
                                // this() 생성자는 반드시 첫 번째로 작성해야 함.
        this.enrollDate = enrollDate;
        System.out.println("User 생성과 동시에 id, pwd, name, enrollDate 초기화");
    }

    /* 4. 복사 생성자 */
    public User(User otherUser) {
        this(otherUser.id, otherUser.pwd, otherUser.name, otherUser.enrollDate);

        /* 생성자는 heap 영역의 주소값을 갖고 있으므로 매개변수 생성자의 필드값을 변경하면 매개변수 생성자가 영향을 받는다.!! */
        otherUser.id = "user999";
    }

}
