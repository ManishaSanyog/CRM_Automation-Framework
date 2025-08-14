package com.ninjaCRM;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateContactTest {

	public static void main(String[] args) throws IOException, InterruptedException {

		FileInputStream fis = new FileInputStream("E:\\java programs\\ninja-crm\\src\\main\\resources\\Properties");

		// load()=>Load all the keys from prop file
		Properties pobj = new Properties();
		pobj.load(fis);

		String BROWSER = pobj.getProperty("bro");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("us_name");
		String PASSWORD = pobj.getProperty("us_pwd");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get(URL);

		// Login

		WebElement un = driver.findElement(By.id("username"));
		un.click();
		un.sendKeys(USERNAME);
		Thread.sleep(2000);

		WebElement pw = driver.findElement(By.id("inputPassword"));
		pw.click();
		pw.sendKeys(PASSWORD);
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		Thread.sleep(2000);

	}

}
