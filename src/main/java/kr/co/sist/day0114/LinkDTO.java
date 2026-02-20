package kr.co.sist.day0114;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class LinkDTO {
	private String url, name, addr, linkText, profile, profile2;
	private int age;
}
