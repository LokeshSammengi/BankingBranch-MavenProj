package org.bank.service;

import java.util.LinkedList;
import java.util.List;

import org.bank.dao.IBankingManagementRepo;
import org.bank.model.BankEntity;
import org.bank.modelVO.BankVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BranchMgmtService implements IBranchMgmtService {

	// get repo
	@Autowired
	private IBankingManagementRepo bankRepo;

	@Override
	public List<BankVO> getAllBranchesReport() {
		// use repo
		List<BankEntity> listBankEntity = bankRepo.findAll();
		// create list of bankentity
		List<BankVO> listBankVO = new LinkedList<BankVO>();
		listBankEntity.forEach(entities -> {
			BankVO bankvo = new BankVO();
			// copy the entities to bankvo
			BeanUtils.copyProperties(entities, bankvo);
			listBankVO.add(bankvo);
		});
		return listBankVO;
	}

	@Override
	public String addBranchReportDetails(BankVO bankvo) {

		BankEntity bankentity = new BankEntity();
		// copy the bankvo to bankentity
		BeanUtils.copyProperties(bankvo, bankentity);
		bankentity.setCreated_by(System.getProperty("user.name"));
		// now use repo
		Integer id = bankRepo.save(bankentity).getBranchId();

		// return save msg
		return bankentity.getBranchName() + " successfully added in SBI record with id - " + id;
	}

	@Override
	public BankVO findBybranchid(Integer id) {
		//use repo
		BankEntity bankentity = bankRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("invalid bank id"));
		//create bank vo 
		BankVO bankvo = new BankVO();
		//convert the bankentity to bankvo
		BeanUtils.copyProperties(bankentity, bankvo);
		//return the vo object
		return bankvo;		
	}
	@Override
	public String saveeditedbranchdetails(BankVO bankvo) {
	
		//crate the bankentity
		BankEntity bankentity = bankRepo.findById(bankvo.getBranchId()).orElseThrow(()-> new IllegalArgumentException("invalid id no"));
		//update the versioning
		bankentity.setUpdated_by(System.getProperty("user.name"));
		//convert the bankvo details to bankentites details
		BeanUtils.copyProperties(bankvo, bankentity);
		//user repo
		Integer branch_id = bankRepo.save(bankentity).getBranchId();
		
		return branch_id+ " has been updated succefully....";
	}
	
	@Override
	public String deletebranchRecord(Integer id) {
		
		//crate the bankentity
		 bankRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("invalid id no"));
		//use repo
		bankRepo.deleteById(id);
		//return msg
		return id+" has been deleted from the record";
	}
				
		
}
