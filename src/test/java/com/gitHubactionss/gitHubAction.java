package com.gitHubactionss;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

//import com.sun.tools.javac.util.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class gitHubAction {
	
	/*
	 * @BeforeTest public void intializa() { ChromeOptions options = new
	 * ChromeOptions(); options.addArguments("--headless");
	 * options.addArguments("--no-sandbox");
	 * options.addArguments("--disable-dev-shm-usage");
	 * WebDriverManager.chromedriver().setup(); WebDriver driver = new
	 * ChromeDriver(options); driver.get("https://www.google.com");
	 * //Assert.assertEquals(driver.getTitle(), "Google"); }
	 */
	
	@Test
	
	public void test1() {
		System.out.println("Test 1");
	}
	
	@Test
	public void test2() {
		System.out.println("Test 2");
	}
	
	@Test
	public void test3() {
		System.out.println("Test 3");
	}
}
