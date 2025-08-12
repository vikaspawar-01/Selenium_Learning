package com.testngframework;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestAnnotation {
	

	@Test
	public void Homescreen() // execute 3
	{
		System.out.println(" @ test home screen ");//automation
		
	}

	@BeforeTest    
	public void Login()
	{
		System.out.println("Before test login ");//automation
		
	}
	
	@AfterTest
	public void logout()  
	{
		System.out.println("after test logout ");//automation
		
	}
	@BeforeSuite (groups= {"somke"})
	public void appopen()
	{
		System.out.println("before suite app launch ");//automation
		
	}
	@AfterSuite   // execute at last 
	public void appclose()
	{
		System.out.println("After suite ");//automation
		
	}
	@BeforeMethod
	public void appmethod()
	{
		System.out.println("Before method ");//automation
		
	}
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println("After method ");//automation
		
	}	
	@BeforeClass
	public void classbefore()
	{
		System.out.println("Before class ");//automation
		
	}
	@AfterClass
	public void afterclass()
	{
		System.out.println("After class ");//automation
	}	
	

}
