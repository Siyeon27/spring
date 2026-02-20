package kr.co.sist.manage;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@RequestMapping("/manage")
@Controller
public class ManageController {
	@GetMapping("/")
	public String adminLoginFrm() {
		
		return "manage/loginFrm";
	}//adminLoginFrm
	
	@PostMapping("/loginProcess")
	public String adminLoginProcess(HttpSession session) {
		session.setAttribute("userId", "abc");
		
		return "manage/loginProcess";
	}//adminLoginProcess
	
	@GetMapping("/dashboard")
	public String dashboard() {
		
		return "manage/dashboard";
	}//dashboard
	
	@GetMapping("/memberList")
	public String memberList() {
		
		return "manage/memberList";
	}//member
}
