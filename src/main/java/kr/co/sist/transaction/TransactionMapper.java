package kr.co.sist.transaction;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.exceptions.PersistenceException;

@Mapper
public interface TransactionMapper {
	public int insertTransaction(TransactionDTO tDTO) throws PersistenceException;
	public int insertTransaction2(TransactionDTO tDTO) throws PersistenceException;
}
