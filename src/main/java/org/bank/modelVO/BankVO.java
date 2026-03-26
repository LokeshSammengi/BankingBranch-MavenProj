//model class
package org.bank.modelVO;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class BankVO {
	
	
	//data properties
	private Integer branchId;
	
	@NonNull
	private String branchName;

	@NonNull
	private String branchCode;

	@NonNull
	private String branchAddrs;

	@NonNull
	private String managerName;

	@NonNull
	private String contactNumber;
	
	
	

}
