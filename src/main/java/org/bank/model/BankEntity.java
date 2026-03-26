//model class
package org.bank.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Table(name = "Bank_Branch_Table")
@Entity
@Data
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor

@SQLDelete(sql = "UPDATE Bank_Branch_Table SET active_sw='INACTIVE' WHERE branchId=? AND version=?")
@SQLRestriction("active_sw<>'INACTIVE'")
public class BankEntity {
	
	
	//data properties
	@Id
	@SequenceGenerator(name = "bank_seq_gen",sequenceName = "bank_sequence_gen",allocationSize = 1,initialValue = 1000)
	@GeneratedValue(generator = "bank_seq_gen",strategy = GenerationType.SEQUENCE)
	private Integer branchId;
	@Column(length =30)
	@NonNull
	private String branchName;
	@Column(length =30)
	@NonNull
	private String branchCode;
	@Column(length =30)
	@NonNull
	private String branchAddrs;
	@Column(length =30)
	@NonNull
	private String managerName;
	@Column(length =10)
	@NonNull
	private String contactNumber;
	
	//meta properties
	@Version
	private Integer version;
	@CreationTimestamp
	private LocalDateTime created_on;
	@UpdateTimestamp
	private LocalDateTime update_on;
	@Column(length=30)
	private String created_by;
	@Column(length = 30)
	private String updated_by;
	@Column(length =30)
	private String active_sw = "ACTIVE";
	

}
