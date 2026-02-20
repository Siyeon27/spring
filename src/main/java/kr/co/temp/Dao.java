package kr.co.temp;

import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

//@Component //Spring Container가 bean으로 인식하여 객체화 수행(singleton)
@Component("daoB")
public class Dao {
	public String selectMsg() {
		return "내일의 온도는 -20도입니다";
	}
}
