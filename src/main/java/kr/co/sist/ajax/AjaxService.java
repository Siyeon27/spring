package kr.co.sist.ajax;

import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.ibatis.exceptions.PersistenceException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AjaxService {
	@Autowired(required=false)
	private AjaxDAO aDAO;
	
	/**
	 * 조회 결과로 JSONObject 생성 후 반환
	 * @return
	 */
	public String searchAllDept(){
		List<DeptDomain> list=null;
		JSONObject jsonObj = new JSONObject();
		
		jsonObj.put("flag", false);
		
		try {
			list=aDAO.selectAllDept();
			jsonObj.put("flag", true);
			
			JSONObject jsonTemp = null;
			JSONArray jsonArr = new JSONArray();
			
			for(DeptDomain dd : list) {
				jsonTemp = new JSONObject();
				
				jsonTemp.put("deptno", dd.getDeptno());
				jsonTemp.put("dname", dd.getDname());
				jsonTemp.put("loc", dd.getLoc());
				
				jsonArr.add(jsonTemp);
			}//end for
			
			jsonObj.put("data", jsonArr);
			
		} catch (PersistenceException e) {
			e.printStackTrace();
		}//end catch
		
		return jsonObj.toJSONString();
	}//searchAllDept
	
	public String searchEmpInDept(int deptno){
		List<EmpDomain> list=null;
		JSONObject jsonObj = new JSONObject();
		
		jsonObj.put("flag", false);
		
		try {
			list=aDAO.selectEmpInDept(deptno);
			jsonObj.put("flag", true);
			
			JSONObject jsonTemp = null;
			JSONArray jsonArr = new JSONArray();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd EEEE");
			
			for(EmpDomain ed : list) {
				jsonTemp = new JSONObject();
				
				jsonTemp.put("empno", ed.getEmpno());
				jsonTemp.put("ename", ed.getEname());
				jsonTemp.put("sal", ed.getSal());
				jsonTemp.put("comm", ed.getComm());
				jsonTemp.put("job", ed.getJob());
				jsonTemp.put("hiredate", sdf.format(ed.getHiredate()));
				
				jsonArr.add(jsonTemp);
			}//end for
			
			jsonObj.put("data", jsonArr);
			
		} catch (PersistenceException e) {
			e.printStackTrace();
		}//end catch
		
		return jsonObj.toJSONString();
	}//searchEmpInDept
}
