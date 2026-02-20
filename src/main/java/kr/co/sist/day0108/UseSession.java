package kr.co.sist.day0108;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class UseSession {
	@GetMapping("/useHttpSession2")
	public String useSessionValue(HttpSession session, Model model) {
		System.out.println("session에만 존재: " + session.getAttribute("sessionValue"));
		System.out.println("Model(SessionAttribute)에만 존재: " + model.getAttribute("modelValue"));
		
		return "day0108/sessionResult2";
	}
}
