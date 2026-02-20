package kr.co.sist.main;
import static org.springframework.web.bind.annotation.RequestMethod.GET;
import static org.springframework.web.bind.annotation.RequestMethod.POST;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import kr.co.sist.board.BoardController;

@Controller
public class MainController {
	@RequestMapping(value="/", method= {GET, POST})
	public String main(HttpServletRequest request, HttpSession session) {
		
		System.out.println("main 요청방식---------" + request.getMethod());
		System.out.println("세션값---------" + session.getAttribute("userId"));
		System.out.println("세션값---------" + session.getAttribute("userName"));
		System.out.println("세션값---------" + session.getAttribute("userEmail"));
		
		return "index";
	}
}
