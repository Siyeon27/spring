package kr.co.sist.car;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import kr.co.sist.dao.MyBatisHandler;

@Repository("carDAO")
public class CarDAO {
	public List<CarModelDomain> selectCar() throws PersistenceException {
		List<CarModelDomain> carList = null;
		
		SqlSession ss = MyBatisHandler.getInstance().getMyBatisHandler(false);
		
		carList = ss.selectList("kr.co.sist.car.selectCar");
		
		if(ss != null) { ss.close(); }
		
		return carList;
	}
	
}
