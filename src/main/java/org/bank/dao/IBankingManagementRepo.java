package org.bank.dao;

import org.bank.model.BankEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBankingManagementRepo extends JpaRepository<BankEntity,Integer> {

}
