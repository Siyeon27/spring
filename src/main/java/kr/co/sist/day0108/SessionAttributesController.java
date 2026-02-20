package kr.co.sist.day0108;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import jakarta.servlet.http.HttpSession;

@SessionAttributes({"sesName","sesAge"})
@Controller
public class SessionAttributesController {
	@GetMapping("/useSessionAttributes")
	public String useSessionModel(Model model) {
		model.addAttribute("sesName", "이지원");
		model.addAttribute("sesAge", 27);
		model.addAttribute("modelValue", "Model에 설정된 값");
		
		return "day0108/sessionAttributesResult";
	}//useSessionModel
	
	@GetMapping("/useSessionAttributesGet")
	public String useSessionModelGet(Model model) {
		String name = (String)model.getAttribute("sesName");
		Integer age = (Integer)model.getAttribute("sesAge");
		
		System.out.println(name);
		System.out.println(age);
		
		return "day0108/sessionAttributesResult";
	}//useSessionModelGet
	
	/**
	 * Model에 설정된 값은 HttpSession으로는 삭제되지 않는다
	 * @param session
	 * @return
	 */
	@GetMapping("/useSessionAttributesRemove")
	public String useSessionModelRemove(HttpSession session) {
		session.removeAttribute("sesName");
		session.removeAttribute("sesAge");
		
		String name = (String)session.getAttribute("sesName");
		Integer age = (Integer)session.getAttribute("sesAge");

		System.out.println(name);
		System.out.println(age);
		
		return "day0108/sessionAttributesResult";
	}//useSessionModelRemove
	
	@GetMapping("/useSessionAttributesRemove2")
	public String useSessionModelRemove2(SessionStatus ss, Model model) {
		ss.setComplete();
		
		String name = (String)model.getAttribute("sesName");
		Integer age = (Integer)model.getAttribute("sesAge");

		System.out.println(name);
		System.out.println(age);
		
		return "redirect:/index.html";
	}//useSessionModelRemove2
}
