package com.example.study.effective.item19;

import java.time.Instant;

/**
 * 상속을 고려해 설계하고 문서화하라. 그러지 않았다면 상속을 금지하라.
 *
 * 상속용 클래스를 설계하기란 결고 만만치 않다.
 * 클래스 내부에서 스스로를 어떻게 사용하는지(자기사용 패턴) 모두 문서로 남겨야 하며, 일단 문서화한 것은 그 클래스가 쓰이는 한
 * 반드시 지켜야 한다.
 */
public class Sub extends Super{

    private final Instant instant;

    public Sub() {
        instant = Instant.now();
    }

    @Override
    public void overrideMe() {
        System.out.println(instant);
    }

    public static void main(String[] args) {
        Sub sub = new Sub();
        sub.overrideMe();
    }
}
