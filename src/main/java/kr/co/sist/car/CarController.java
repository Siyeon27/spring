package kr.co.sist.car;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/car")
@Controller
public class CarController {
	@Autowired
	private CarService cs;
	
	@GetMapping("/carAllSearch")
	public String carAllSearch(Model model) {
		List<CarModelDomain> list = cs.searchCar();
		
		model.addAttribute("allCarList", cs.searchCar());
		
		return "car/carAllSearch";
	}//carAllSearch
}//class
