package kr.co.sist.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import lombok.Getter;
import lombok.Setter;

@Scope("prototype")
@Service
@Getter
@Setter
public class ScopeService {
	private String name, addr; //서비스 객체가 하나로 생성되고 상태를 가진다
	
	public String msg() {
		return getName() + " / " + getAddr() + " / 오늘은 화요일 입니다.";
	}
}
