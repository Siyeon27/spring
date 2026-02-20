package kr.co.sist.transaction;

import org.apache.ibatis.exceptions.PersistenceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class TransactionController {
	@Autowired
	private TransactionService ts;
	
	@PostMapping("/emp/testTransaction")
	public String testTransaction(TransactionDTO tDTO) throws UncategorizedSQLException {
		String data = "";
		
		data = String.valueOf(ts.addTransaction(tDTO));
		
		return data;
	}
	
	@ExceptionHandler(UncategorizedSQLException.class)
	public ModelAndView exception(UncategorizedSQLException use) {
		ModelAndView mav = new ModelAndView();
		
		mav.setViewName("/err/err500");
		mav.addObject("msg", use.getMessage());
		
		return mav;
		
	}
}
