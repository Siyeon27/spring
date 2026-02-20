package kr.co.sist.day0107;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

import static org.springframework.web.bind.annotation.RequestMethod.GET;
import static org.springframework.web.bind.annotation.RequestMethod.POST;

@RequestMapping("/data")
@Controller
public class DataSendController {

    private final ParamService paramService;

    DataSendController(ParamService paramService) {
        this.paramService = paramService;
    }
	//요청명: /data/useRequest, GET과 POST로 요청 가능.
	@RequestMapping(value="/useRequest", method= {GET, POST})
	public String useRequest(HttpServletRequest request, Model model) {
		ParamDTO pDTO = new ParamDTO();
		
		pDTO.setName("임성우");
		pDTO.setAge(25);
		pDTO.setHobby(new String[] {"게임", "조기축구", "음악 감상"});
		
		System.out.println("------------" + request);
		System.out.println("------------" + model);
		
		request.setAttribute("data", pDTO);
		
		return "data/dataResult";
	}//useRequest
	
	@RequestMapping(value="/useModel", method= {GET, POST})
	public String useModel(HttpServletRequest request, Model model) {
		ParamDTO pDTO = new ParamDTO();
		
		pDTO.setName("임성우");
		pDTO.setAge(25);
		pDTO.setHobby(new String[] {"게임", "조기축구", "음악 감상"});
		
		model.addAttribute("data", pDTO);
		model.addAttribute("ip", request.getRemoteAddr());
		model.addAttribute("ua", request.getHeader("User-Agent"));
		
		ParamService ps = new ParamService();
		
		model.addAttribute("psData", ps.searchParam());
		
		return "data/dataResult";
	}//useModel
	
	@RequestMapping(value="/useModelAndView", method= {GET, POST})
	//반환형을 ModelAndView로 설정
	public ModelAndView useModelAndView(HttpServletRequest request) {
		ParamDTO pDTO = new ParamDTO();
		
		pDTO.setName("박현욱");
		pDTO.setAge(26);
		pDTO.setHobby(new String[] {"게임", "조기축구", "음악 감상"});
		
		//ModelAndView 클래스를 생성
		ModelAndView mav = new ModelAndView();
		
		//view명 설정 
		mav.setViewName("data/dataResult");
		
		mav.addObject("data", pDTO);
		mav.addObject("ip", request.getRemoteAddr());
		mav.addObject("ua", request.getHeader("User-Agent"));
		
		ParamService ps = new ParamService();
		
		mav.addObject("psData", ps.searchParam());
		
		return mav;
	}//useModelAndView
}//class
