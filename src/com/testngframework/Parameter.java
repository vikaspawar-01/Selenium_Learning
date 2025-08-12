package com.testngframework;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameter {
	
	@Parameters({ "URL" })
	@Test
	public void WebloginHomeLoan(String uname)
	{
		System.out.println("webloginhomePersonalLoan");
		System.out.println(uname);
		
	}
	

}
