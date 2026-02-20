package kr.co.sist.ajax;

import java.sql.Date;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class EmpDomain {
	private int empno, sal, comm;
	private String ename, job;
	private Date hiredate;
}
