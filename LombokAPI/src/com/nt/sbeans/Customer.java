package com.nt.sbeans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;


//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@RequiredArgsConstructor
//@EqualsAndHashCode
//@ToString
@Data
public class Customer {
	
	@NonNull
	private int cid;	
	private String cname;
	private String address;
	private String camount;

}
