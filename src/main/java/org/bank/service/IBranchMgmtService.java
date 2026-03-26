package org.bank.service;

import java.util.List;


import org.bank.modelVO.BankVO;

public interface IBranchMgmtService {
	
	public List<BankVO> getAllBranchesReport();
	public String addBranchReportDetails(BankVO bankvo);
	//for edit operation
	public BankVO findBybranchid(Integer id);
	public String saveeditedbranchdetails(BankVO bankvo);
	//for delete operation
	public String deletebranchRecord(Integer id);

}
