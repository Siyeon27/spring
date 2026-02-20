package kr.co.sist.car;

import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CarService {
	@Qualifier("carDAO")
	@Autowired(required = false)
	private CarDAO cDAO;
	
	public List<CarModelDomain> searchCar(){
		List<CarModelDomain> carList = null;
		
		try {
			carList = cDAO.selectCar();
			//옵션의 문자열 길이가 20자를 초과하면 19자까지만 보여주고 뒤에 ...을 붙여줌
			String option = "";
			
			for(int i = 0; i < carList.size(); i++) {
				option = carList.get(i).getCar_option();
				
				if(option != null && option.length() > 20) {
					option = option.substring(0, 20) + "...";
					
					carList.get(i).setCar_option(option);
				}//end if
					
			}//end for
			
		} catch(PersistenceException pe) {
			pe.printStackTrace();
		}//end catch
		
		return carList;
	}
	
}
