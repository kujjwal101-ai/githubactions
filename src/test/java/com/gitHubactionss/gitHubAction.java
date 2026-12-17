package com.gitHubactionss;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;





public class gitHubAction {
	
	 WebDriver driver;
	 
	 @Test 
	 public void initialize() {
	/* ChromeOptions options = new ChromeOptions(); 
	 options.addArguments("--headless=new");
	 options.addArguments("--no-sandbox");
	 options.addArguments("--disable-dev-shm-usage");
     options.addArguments("--window-size=1920,1080");
     options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");
	
	  WebDriver driver = new ChromeDriver(options);*/ 
	 
	 FirefoxOptions options = new FirefoxOptions();
	 options.addArguments("-headless");
	 options.addArguments("--width=1920");
	 options.addArguments("--height=1080");

	 WebDriver driver = new FirefoxDriver(options);
	// WebDriver driver = new FirefoxDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 driver.get("https://www.amazon.com/");
	 driver.findElement(By.xpath("//button[contains(text(),'Continue shopping')]")).click();
	 driver.findElement(By.xpath("//button[contains(text(),'Continue shopping')]")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement allIcon = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='nav-hamburger-menu']")));
		allIcon.click();
		System.out.println("clicked successfully on the All icon");
		//driver.findElement(By.xpath("(//*[@id='hmenu-content']/descendant::div[contains(text(),'Prime Video')])[1]")).click();
		
		//System.out.println("clicked successfully on the Prime Video icon");
		driver.quit();
}}
