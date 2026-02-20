package kr.co.sist.member;

import java.sql.Date;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MemberDTO {
	private String id, password, name, email, addr;
	private Date inputDate;
}
