package kr.co.sist.transaction;

import org.apache.ibatis.type.Alias;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Alias("transactionDTO")
@Getter
@Setter
@ToString
public class TransactionDTO {
	private String name, addr;
}
