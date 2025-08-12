package com.testngframework;

import org.testng.annotations.Test;

public class TestGroup {
	
	@Test(groups= {"somke"})
	public void FirstTest()
	{
		System.out.println("login");
	}
	@Test
	public void SecondTest()
	{
		System.out.println("logout");
	}
	@Test
	public void ThirdTest()
	{
		System.out.println("homePage");
	}
	

}
