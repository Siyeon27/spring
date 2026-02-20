package kr.co.sist.login;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	@Autowired
	LoginService ls;
	
	@PostMapping("/loginProcess")
	public String loginProcess(LoginEntity le, HttpSession session, Model model) {
		LoginVO lVO = ls.login(le);
		
		if(lVO == null) {
			model.addAttribute("loginResult", false);
		} else {
			model.addAttribute("loginResult", true);
			session.setAttribute("sessionName", lVO.getName());
			session.setAttribute("sessionInputDate", lVO.getInput_date());
			session.setAttribute("sessionId", lVO.getId());
		}
		
		return "redirect:/";
	}
}
