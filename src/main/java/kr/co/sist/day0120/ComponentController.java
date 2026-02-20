package kr.co.sist.day0120;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/day0120")
@Controller //WebApplicationContext Container에서 이 클래스를 웹 요청을 처리하는 bean으로 인식
public class ComponentController {
	@Autowired
	private Service service;
	
	@Autowired
	private ServiceField sf; //field 의존성 주입
	
	private ServiceConstructor sc;
	
	@Autowired //생성사 의존성 주입인 경우 Autowired를 생략할 수 있음
	public ComponentController(ServiceConstructor sc) { //생성자 의존성 주입
		this.sc = sc;
	}
	
	private ServiceSetter ss;
	
	@Autowired //setter method 의존성 주입
	public void setSs(ServiceSetter ss) {
		this.ss = ss;
	}
	
	@GetMapping("/useDi")
	public String useService(Model model) {
		System.out.println(sf + " / sf: " + sf.useDAO()); //field 의존성 주입
		System.out.println(sc + " / sc: " + sc.useDAO()); //생성자 의존성 주입
		System.out.println(ss + " / ss: " + ss.useDAO()); //setter method 의존성 주입
		
		model.addAttribute("msg", service.useDAO());
		
		return "/day0120/resultDi";
	}
}
