package kr.co.sist.day0128;

import org.springframework.stereotype.Service;

@Service
public class TestPointcutService {
	
	public String test() {
		return "매개변수 없는 method";
	}
	
	public String test(String msg) {
		return "매개변수 있는 method";
	}
	
	public String searchMember(String msg) {
		return "searchMember method";
	}
}
