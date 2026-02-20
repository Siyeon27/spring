package kr.co.sist.dept;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeptService {
	@Autowired(required = false)
	private DeptMapper dm;
	
	public List<DeptDomain> searchAllDept(){
		List<DeptDomain> list = null;
		
		try {
			list = dm.selectAllDept();
		} catch(PersistenceException pe) {
			pe.printStackTrace();
		}
		
		return list;
	}
}
