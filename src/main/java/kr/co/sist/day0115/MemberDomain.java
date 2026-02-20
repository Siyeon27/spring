package kr.co.sist.day0115;

import java.sql.Date;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MemberDomain {
	private int num, age;
	private String name, gender, tel;
	private Date input_date;
	private String[] hobby;
}
