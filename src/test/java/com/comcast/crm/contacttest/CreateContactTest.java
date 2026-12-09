package com.comcast.crm.contacttest;

	import java.io.IOException;
	import java.time.Duration;
	import java.util.Properties;
    import java.util.Random;
    import java.util.Scanner;

	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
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
	
	public class CreateContactTest {	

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
			
			//read testScript  data from excel file
			//step 1: get the excel path location and java object of the physical excelfile
			  String lastName1 = elib.getDataFromExcel("contact", 1,2)+jlib.getRandomNumber();
			  	  
			WebDriver driver=null;
			if(browser.equals("chrome")) {
				driver=new ChromeDriver();
			}
			else if(browser.equals("firefox")) {
				driver=new FirefoxDriver();
			}
			else if(browser.equals("edge")) {
				driver=new EdgeDriver();
			}else {
				driver=new ChromeDriver();
			}
		
			//step1: login to app
			wlib.waitForPageToLoad(driver);
			driver.get(Url);
			
			driver.findElement(By.name("user_name")).sendKeys(user);
			driver.findElement(By.name("user_password")).sendKeys(pass);
			driver.findElement(By.id("submitButton")).click();
			
			//step2: navigate to organization module
			driver.findElement(By.linkText("Contacts")).click();
			
			//step3: click on "create organization module" button
			driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			
			//step4:enter all the details and create new Organization
			driver.findElement(By.name("lastname")).sendKeys(lastName1);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
			//verify Header lastName info Expected Result
			String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
			if(actLastName.contains(lastName1)) {
				System.out.println(lastName1 + "is verified==PASS");
			} else {
				System.out.println(lastName1 + "is not verified==FAIL");
			}
			
			
			//step 5: logout
			Actions act=new Actions(driver);
			act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
			driver.findElement(By.linkText("Sign Out")).click();
			driver.quit();

		}


}


