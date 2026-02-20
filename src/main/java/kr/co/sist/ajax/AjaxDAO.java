package kr.co.sist.ajax;

import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Repository;

import kr.co.sist.dao.MyBatisHandler;

@Repository
public class AjaxDAO {
	public List<DeptDomain> selectAllDept() throws PersistenceException{
		List<DeptDomain> list = null;
		
		SqlSession ss = MyBatisHandler.getInstance().getMyBatisHandler(false);
		
		list = ss.selectList("kr.co.sist.ajax.selectAllDept");
		
		if(ss != null) { ss.close(); }
		
		return list;
	}//selectAllDept
	
	public List<EmpDomain> selectEmpInDept(int deptno) throws PersistenceException{
		List<EmpDomain> list = null;
		
		SqlSession ss = MyBatisHandler.getInstance().getMyBatisHandler(false);
		
		list = ss.selectList("kr.co.sist.ajax.selectEmpInDept", deptno);
		
		if(ss != null) { ss.close(); }
		
		return list;
	}//selectEmpInDept
}
