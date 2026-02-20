package kr.co.sist.emp;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpService {
	@Autowired(required = false)
	private EmpMapper em;
	
	public List<EmpDomain> searchAllEmp(){
		List<EmpDomain> list = null;
		
		try {
			list = em.selectAllEmp();
		} catch(PersistenceException pe) {
			pe.printStackTrace();
		}//end catch
		
		return list;
	}//searchAllEmp
	
	public List<EmpDomain> searchDeptEmp(int deptno){
		List<EmpDomain> list = null;
		
		try {
			list = em.selectDeptEmp(deptno);
		} catch(PersistenceException pe) {
			pe.printStackTrace();
		}//end catch
		
		return list;
	}//searchDeptEmp
	
	public boolean addEmp(EmpDTO empDTO) {
		boolean flag = false;
		
		try {
			int cnt = em.insertEmp(empDTO);
			
			flag = cnt == 1;
		} catch(PersistenceException pe) {
			pe.printStackTrace();
		}
		
		return flag;
	}
}
