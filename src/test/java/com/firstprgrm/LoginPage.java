package com.firstprgrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
 public static void main(String[] args) throws InterruptedException {
	 
	 WebDriver driver=new ChromeDriver();
	 
	 driver.get("https://practicetestautomation.com/practice-test-login/");
	 
	 
	driver.findElement(By.name("username")).sendKeys("student");
	driver.findElement(By.name("password")).sendKeys("Password123");
	driver.findElement(By.id("submit")).click();
	
	System.out.println("hello github");
	
	 
 }

}
