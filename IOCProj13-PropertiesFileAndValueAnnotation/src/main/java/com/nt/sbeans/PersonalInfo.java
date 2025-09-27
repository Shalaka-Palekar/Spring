package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("pInfo")
public class PersonalInfo {

	@Value("1001")
	private Integer id;
	@Value("${per.name}")
	private String name;
	@Value("${per.email}")
	private String email;
	@Value("${per.address}")
	private String address;
	@Value("${per.ms}")
	private Boolean ms;
	
	@Value("${user.name}")
	private String uname;
	@Value("${os.name}")
	private String osname;
	@Value("${os.version}")
	private String osversion;
	
	
	@Value("${Path}")
	private String pathData;


	@Override
	public String toString() {
		return "PersonalInfo [id=" + id + ", name=" + name + ", email=" + email + ", address=" + address + ", ms=" + ms
				+ ", uname=" + uname + ", osname=" + osname + ", osversion=" + osversion + ", pathData=" + pathData
				+ "]";
	}
	
	
	

	
}
