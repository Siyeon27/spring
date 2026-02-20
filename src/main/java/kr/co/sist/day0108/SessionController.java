package kr.co.sist.day0108;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class SessionController {
	@GetMapping("/useHttpSession")
	public String setSession(HttpSession session) {
		//값 할당
		session.setAttribute("sesName", "민병조");
		session.setAttribute("sesAge", 20);
		session.setAttribute("sessionValue", "HttpSession에 설정된 값");
		
		return "day0108/sessionResult";
	}//setSession
	
	@GetMapping("/useHttpSessionGet")
	public String setSessionGetValue(HttpSession session) {
		//값 얻기
		String name = (String)session.getAttribute("sesName");
		Integer age = (Integer)session.getAttribute("sesAge");
		
		System.out.println("세션의 이름: " + name);
		System.out.println("세션의 나이: " + age);
		
		return "day0108/sessionResult";
	}//setSessionGetValue
	
	@GetMapping("/useHttpSessionRemove")
	public String setSessionRemoveValue(HttpSession session) {
		//값 삭제
		session.removeAttribute("sesName");
		session.removeAttribute("sesAge");
		
		//세션을 무효화
		session.invalidate();
		
		//값 얻기
		String name = (String)session.getAttribute("sesName");
		Integer age = (Integer)session.getAttribute("sesAge");
		
		System.out.println("세션의 이름: " + name);
		System.out.println("세션의 나이: " + age);
		
		return "day0108/sessionResult";
	}//setSessionRemoveValue
}
