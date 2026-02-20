package kr.co.sist.day0202;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class EmpJpaController {

    private final EmpRepository empRepository;
	@Autowired
	private EmpJpaService ejs;

    EmpJpaController(EmpRepository empRepository) {
        this.empRepository = empRepository;
    }
	
	@GetMapping("/")
	public String main() {
		return "index";
	}
	
	@PostMapping("/searchAllEmp")
	public String searchAllEmp(String column, String order, Model model) {
		model.addAttribute("empList", ejs.searchAllEmp(column, order));
		
		return "/emp/searchAllEmp";
	}
	
	@PostMapping("/searchOneEmp")
	public String searchOneEmp(Model model, int empno) {
		EmpEntity ee = ejs.searchOneEmp(empno);
		
		model.addAttribute("empData", ejs.searchOneEmp(empno));
		
		return "emp/searchOneEmp";
	}
	
	@PostMapping("/removeEmp")
	public String removeEmp(Model model, int empno) {
		boolean flag = ejs.removeEmp(empno);
		
		model.addAttribute("result", flag);
		
		return "emp/removeResult";
	}
	
	@PostMapping("/addEmp")
	public String addEmp(EmpEntity ee, Model model) {
		ejs.saveEmp(ee);
		
		return "emp/searchOneEmp";
	}
	
	@ExceptionHandler(NoSuchElementException.class)
	public ModelAndView nsee(NoSuchElementException nse) {
		ModelAndView mav = new ModelAndView();
		
		mav.setViewName("/err/empSearchErr.html");
		mav.addObject("errMsg", nse.getMessage());
		
		return mav;
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ModelAndView nsee(DataIntegrityViolationException dve) {
		ModelAndView mav = new ModelAndView();
		
		mav.setViewName("/err/empArrErr.html");
		mav.addObject("errMsg", dve.getMessage());
		
		return mav;
	}
	
}
