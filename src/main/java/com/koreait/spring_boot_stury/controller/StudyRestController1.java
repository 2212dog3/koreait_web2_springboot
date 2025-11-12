package com.koreait.spring_boot_stury.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// @Controller가 아닌 @RestController
@RestController
public class StudyRestController1 {

    @GetMapping("/study/test1")
    public String test1() {
        System.out.println("test1 컨트롤러 수신");
        log.info("test1 컨트롤러 수신");
        return "양호합니다.";
    }

    //localhost:8080/study/test3?name=홍길동&age=20
    @GetMapping("/study/test1")
    public String test2(@RequestParam("name") String str) {
        //RequestParam은 쿼리스트링의 key와 매개변수의 이름이 같으면 생략가능
        //숫자의 경우 알아서 매개변수 타입으로 변환(파싱)
        log.info("test2 컨트롤러 수신");
        log.info("들어온 데이터: {}, {}", str, age);
        return str;
    }
}
