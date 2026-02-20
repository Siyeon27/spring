package kr.co.sist.day0107;
import kr.co.sist.controller.RequestMethodController;
import kr.co.sist.day0109.CookieController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class ParamController {

    private final CookieController cookieController;

    private final RequestMethodController requestMethodController;
	@Autowired
	private ParamService ps;

    ParamController(RequestMethodController requestMethodController, CookieController cookieController) {
        this.requestMethodController = requestMethodController;
        this.cookieController = cookieController;
    }
	
	@GetMapping("/param_form")
	public String paramForm() {
		return "day0107/paramFrm";
	}
	
	/**
	 * HttpServletRequest를 사용한 web parameter 받기
	 *  - web parameter 처리 보다는 접속자의 정보를 얻을 때 사용
	 * @param request
	 * @return
	 */
	@PostMapping("/request")
	public String useRequest(HttpServletRequest request) {
		System.out.println("-----서버명-----" + request.getServerName());
		
		String ip = request.getRemoteAddr();
		String ua = request.getHeader("User-Agent");
		
		System.out.println("접속자 ip: " + ip);
		System.out.println("접속자 ua: " + ua);
		
		//파라미터 받기
		String name = request.getParameter("name");
		String age = request.getParameter("age");
		String[] hobby = request.getParameterValues("hobby");
		
		ParamDTO pDTO = new ParamDTO();
		
		pDTO.setName(name);
		pDTO.setAge(Integer.parseInt(age));
		pDTO.setHobby(hobby);
		
		ps.businessLogic(pDTO);
		
		return "day0107/paramResult";
	}//useRequest
	
	@PostMapping("/primitive")
	public String usePrimitive(String name, @RequestParam(defaultValue="0") int age, String[] hobby) {
		//DTO를 생성하고 값을 할당
		ParamDTO pDTO = new ParamDTO();
		
		pDTO.setName(name);
		pDTO.setAge(age);
		pDTO.setHobby(hobby);
		
		ps.businessLogic(pDTO);
		
		return "day0107/paramResult";
	}//usePrimitive
	
	@PostMapping("/dto")
	public String useDTO(HttpServletRequest request, ParamDTO pDTO) {
		//부가적인 정보 받기
		String ip = request.getRemoteAddr();
		String ua = request.getHeader("User-Agent");
		
		pDTO.setIp(ip);
		pDTO.setUserAgent(ua);
		
		ps.businessLogic(pDTO);
		
		return "day0107/paramResult";
	}//useDTO
}//class
