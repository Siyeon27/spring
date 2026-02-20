package kr.co.sist.login;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@Getter
@ToString
public class LoginVO {
	private String id, name;
	private boolean flag;
	private Date input_date;
}
