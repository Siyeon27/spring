package kr.co.sist.day0120;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component //Spring Container가 bean으로 인식
@org.springframework.stereotype.Service
public class ServiceSetter {
	public String useDAO() {
		return "Setter method 의존성 주입";
	}
}
