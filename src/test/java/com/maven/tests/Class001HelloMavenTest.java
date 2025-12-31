package com.maven.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Class001HelloMavenTest {
	@Test
	public void testGoogle() {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
		System.out.println("Testing Jenkins auto trigger");
		
		driver.quit();
	}
}
