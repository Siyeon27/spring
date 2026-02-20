package kr.co.sist.member.login;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import kr.co.sist.member.MemberDomain;

import static org.springframework.web.bind.annotation.RequestMethod.GET;
import static org.springframework.web.bind.annotation.RequestMethod.POST;

@RequestMapping("/member")
@Controller
public class LoginController {
	@Autowired
	private LoginService ls;
	
	@GetMapping("/loginFrm")
	public String loginFrm() {
		
		
		return "login/loginFrm";
	}//loginFrm
	
	@PostMapping("/loginProcess")
	public String loginProcess(LoginDTO lDTO, HttpSession session, HttpServletRequest request, Model model) {
		String url = "/login/loginProcess";
		
		lDTO.setIp(request.getRemoteAddr());
		
		MemberDomain md = ls.searchOneMember(lDTO);
		
//		System.out.println(lDTO);
//		System.out.println(md);
		
		if("S".equals(lDTO.getResult())) {
			session.setAttribute("userId", lDTO.getId());
			session.setAttribute("userName", md.getName());
			session.setAttribute("userEmail", md.getEmail());
			
			// 성공하면 메인
			url = "redirect:/";
		}//end if
		
		model.addAttribute("errFlag", lDTO.getResult() != null); //null이나 F
		model.addAttribute("errMsg", lDTO.getResult() == null ? "아이디가 존재하지 않습니다" : "비밀번호가 일치하지 않습니다"); //null이나 F
		
		return url;
	}//loginProcess
	
	@RequestMapping(value="/logout", method= {GET, POST})
	public String logout(HttpSession session) {
		session.removeAttribute("userId");
		session.removeAttribute("userEmail");
		session.removeAttribute("userName");
		
		session.invalidate();
		
		return "redirect:/";
	}//logout
}
