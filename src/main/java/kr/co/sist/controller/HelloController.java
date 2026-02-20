package kr.co.sist.controller;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


//@Controller
public class HelloController {
	
//	@RequestMapping(value="/", method = RequestMethod.GET)
	@GetMapping("/")
	public String hello(Model model) {
		model.addAttribute("name", "박시연");
		model.addAttribute("date", new SimpleDateFormat("yyyy-MM-dd EEEE kk:mm:ss").format(new Date()));
		
		return "hello";
	}//hello
}//class
