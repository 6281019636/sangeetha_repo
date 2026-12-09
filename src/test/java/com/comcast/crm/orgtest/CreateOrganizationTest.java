package com.comcast.crm.orgtest;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutlity.JavaUtility;
import com.comcast.crm.generic.webdriverutlity.WebDriverUtility;

public class CreateOrganizationTest {
	
	
public static void main(String[] args) throws IOException {

	
	//create object
	FileUtility flib=new FileUtility();
	ExcelUtility elib=new ExcelUtility();
	JavaUtility jlib=new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
	
	//read common data 
	String browser = flib.getDataFromPropertiesFile("browser");
	String Url = flib.getDataFromPropertiesFile("url");
	String user = flib.getDataFromPropertiesFile("username");
	String pass = flib.getDataFromPropertiesFile("password");
	
	
	// read test script data from excel file
	
	String orgName = elib.getDataFromExcel("org", 1,2)+jlib.getRandomNumber();
	
	

	WebDriver driver = null; // the intialization is taken in run time
	if (browser.equals("Chrome")) {
		driver = new ChromeDriver();
	} else if (browser.equals("Firefox")) {
		driver = new FirefoxDriver();
	} else if (browser.equals("edge")) {
		driver = new EdgeDriver();
	} else {
		driver = new ChromeDriver();
	}

//	  WebDriver driver = new FirefoxDriver(); // browser is hardcoded
//	FirefoxDriver driver = new FirefoxDriver();

	// step1: login to app
	wlib.waitForPageToLoad(driver);
	driver.get(Url); // url is hardcoded and next converted to data taken from property file

	driver.findElement(By.name("user_name")).sendKeys(user); // data is also hardcoded
	driver.findElement(By.name("user_password")).sendKeys(pass);
	driver.findElement(By.id("submitButton")).click();

	// step2 :navigation to organization module
	driver.findElement(By.linkText("Organizations")).click();

	// step3 : create a organization button
	driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

	// step-4 enter all the details in organization
	driver.findElement(By.name("accountname")).sendKeys(orgName);
	driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	
	
     //verify header msg expected result
	String headerinfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
	if(headerinfo.contains(orgName)) {
		System.out.println(orgName + "is created==pass");
	}
	else {
		System.out.println(orgName + "is not created==fail");
	}
	
	//verify header orgname info expected result
	String actorgname=driver.findElement(By.id("dtlview_Organization Name")).getText();
	if(actorgname.contains(orgName)) {
		System.out.println(orgName + "is created==pass");
	}
	else {
		System.out.println(orgName + "is not created==fail");
	}
	
	//step-5 : logout
	Actions act=new Actions(driver);
	act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
	driver.findElement(By.linkText("Sign Out")).click();
	driver.quit();


}
}
