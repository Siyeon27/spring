package kr.co.sist.dept;

import org.apache.ibatis.type.Alias;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Alias("deptDomain")

@Getter
@Setter
@ToString
public class DeptDomain {
	private int deptno;
	private String dname, loc;
}
