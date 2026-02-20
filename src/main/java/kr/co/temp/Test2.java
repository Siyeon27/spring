package kr.co.temp;

import org.springframework.stereotype.Component;

@Component
public class Test2 {
	public String msg() {
		return "이것이 컴포넌트 스캔 - 다른 패키지의 클래스를 읽어들일 때 사용";
	}
}
