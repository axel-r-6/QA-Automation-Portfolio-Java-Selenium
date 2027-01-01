package com.qa.automation.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverManager {

	private static WebDriver driver;
	
	// Initialiser le navigateur Chrome
	public static void initialiserDriver() {
		
		driver = new ChromeDriver();
		
		// Ouvrir le site SauceDemo
		driver.get("https://www.saucedemo.com/");
		
		// Agrandir la fenêtre du navigateur
		driver.manage().window().maximize();

	}

	
	// Récupérer le navigateur
	public static WebDriver getDriver() {
		return driver;
	}
	
	// Fermer le navigateur
	public static void quitDriver() {
		
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}
