package com.qa.automation.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.qa.automation.driver.DriverManager;

public class BrowserTest {

	@Test
	public void verifierOuvertureSite() {
		
		// Initialiser le driver et ouvrir SauceDemo
		DriverManager.initialiserDriver();
		
		System.out.println("Le site SauceDemo a été ouvert");
		
	}
	
	@AfterMethod
	public void fermerNavigateur() {
		
		// Fermer le driver après le test
		DriverManager.quitDriver();
		
	}
}
