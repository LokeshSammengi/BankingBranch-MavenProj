package org.bank.controller;

import java.util.List;
import java.util.Map;

import org.bank.modelVO.BankVO;
import org.bank.service.IBranchMgmtService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BankingBranchController {
	
	//use service
	@Autowired
	private IBranchMgmtService branchService;
		
	@GetMapping("/")
	public String bankBranchHomePage() {
		//return logical view name
		return "welcome_Page";
	}
	
	@GetMapping("/branchesReport")//to launch the branch report page
	public String displayBranchReport(Map<String,Object>map) {
		
		List<BankVO> listbankvo=branchService.getAllBranchesReport();
		//keep in the shared memory
		map.put("listbankvo",listbankvo);
		//return logical view page
		return "branches_ReportaPage";
	}
	
	@GetMapping("/add") 
	public String addingBranchReport(@ModelAttribute("branchrecord")BankVO bankvo) {
		//return logical view name
		return "insert_Branch_RecordDetails_Page";
	}
	
	@PostMapping("/add")
	public String registerBranchDetails(@ModelAttribute("branchrecord")BankVO bankvo,
										Map<String,Object>map,RedirectAttributes attr) {
		//use service
		String msg =branchService.addBranchReportDetails(bankvo);
//		List<BankVO> listbankvo = branchService.getAllBranchesReport();
//		keep in the shared memory		
//		map.put("resultMsg", msg);
//		map.put("listbankvo",listbankvo);
//		return logical view name
		attr.addFlashAttribute("resultMsg",msg);
		return "redirect:branchesReport";		
	}
	@GetMapping("/edit")
	public String editBankDetails(@RequestParam("branchno") Integer branchno,
								@ModelAttribute("bankvodetails")BankVO bankvo
									)
	{
		//use service
		BankVO bankvo_service=branchService.findBybranchid(branchno);
		//keep the bankvo details in the shared memory
//		map.put("bankvodetails", bankvo);
		BeanUtils.copyProperties(bankvo_service,bankvo);
		//return the logical view name
		return "edit_branch_form_page";	
	}
	@PostMapping("/edit")
	public String savedBankDetails(@ModelAttribute("bankvodetails")BankVO bankvo,
									RedirectAttributes attr) {
		//use service
		String msg =branchService.saveeditedbranchdetails(bankvo);
		//keep the msg in shared memory
		attr.addFlashAttribute("resultMsg", msg);
		return "redirect:branchesReport";
	}
	
	@GetMapping("/delete")
	public String removeBankRecordDetails(@RequestParam("branchno")Integer branchno,
										RedirectAttributes attr) {
		//call service
		String msg = branchService.deletebranchRecord(branchno);
		//keep in shared memory
		attr.addFlashAttribute("resultMsg",msg);
		//return redirect to showreport
		return "redirect:branchesReport";
		}
	

}
