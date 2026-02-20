package kr.co.sist.day0120;

import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

//@Component //Spring Container가 bean으로 인식하여 객체화 수행(singleton) 클래스 명이 유일한 경우
@Component("daoA") //클래스 명이 중복될 때
public class Dao {
	public String selectMsg() {
		return "오늘의 온도는 -10도입니다";
	}
}
