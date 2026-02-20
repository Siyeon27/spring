package kr.co.sist.dept;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.exceptions.PersistenceException;

@Mapper
public interface DeptMapper {
	//<select id="selectAllDept" resultType="deptDomain">
	public List<DeptDomain> selectAllDept() throws PersistenceException;
}
