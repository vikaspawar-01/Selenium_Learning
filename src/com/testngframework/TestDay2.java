package com.testngframework;

import org.testng.annotations.Test;

public class TestDay2 {
	
	// include and exclude test cases
	@Test
	public void FirstTest()
	{
		System.out.println("login");
	}
	@Test
	public void SecondTest()
	{
		System.out.println("logout");
	}
	@Test(groups= {"somke"})
	public void ThirdTest()
	{
		System.out.println("homePage");
	}


}
