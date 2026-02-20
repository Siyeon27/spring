package kr.co.sist.car;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class CarMakerDomain extends CarCountryDomain {
	private String maker, model;
}
