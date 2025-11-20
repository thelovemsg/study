package com.example.study.effective.item17;

/**
 * 정적 팩토리 메서드의 장점
 * 1. 가독성 향상
 * 2. 오버로딩 가능
 * 3. 캐싱, 재사용, 싱글턴 등 생성 로직을 숨길 수 있다.
 * 4. 구현을 숨길 수 있다. => 인터페이스 혹은 부모 타입을 리턴할 수 있다.
 */
public class User {
    private final String name;

    private User(String name) {
        this.name = name;
    }

    public static User of(String name) {
        return new User(name);
    }
}
