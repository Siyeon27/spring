package kr.co.sist.main;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import kr.co.sist.dept.DeptService;

import static org.springframework.web.bind.annotation.RequestMethod.GET;
import static org.springframework.web.bind.annotation.RequestMethod.POST;

import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class MainController {
	@Autowired
	private DeptService ds;
	
	@RequestMapping(value="/",method={GET, POST})
	public String main(Model model) {
		model.addAttribute("deptList", ds.searchAllDept());
		
		return "/index";
	}
}
