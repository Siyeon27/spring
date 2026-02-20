package kr.co.sist.emp;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.exceptions.PersistenceException;

@Mapper
public interface EmpMapper {
	public List<EmpDomain> selectAllEmp() throws PersistenceException;
	//<select id="selectDeptEmp" parameterType="int" resultType="empDomain">
	public List<EmpDomain> selectDeptEmp(int deptno) throws PersistenceException;
	public int insertEmp(EmpDTO empDTO) throws PersistenceException;
}
