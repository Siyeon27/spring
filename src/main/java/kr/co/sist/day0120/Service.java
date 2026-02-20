package kr.co.sist.day0120;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component //Spring Container가 bean으로 인식
@org.springframework.stereotype.Service
public class Service {
//	@Qualifier("daoA")
//	@Autowired
//	private Dao dao;
	
	@Qualifier("daoB")
	@Autowired
	private kr.co.temp.Dao dao;
	
	public String useDAO() {
		return dao.selectMsg();
	}
}
