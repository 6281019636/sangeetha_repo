package com.comcast.crm.contacttest;

	import java.io.FileInputStream;
	import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
    import java.util.Properties;
    import java.util.Random;

    import org.apache.poi.ss.usermodel.Cell;
    import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
    import org.jspecify.annotations.Nullable;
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
	
	public class CreateContactWithSupportDateTest {
		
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
			
		    String lastName = elib.getDataFromExcel("contact", 4, 2);
		  
		  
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
			
	         String startDate=jlib.getSystemDateYYYDDMM();
	         String endDate=jlib.getSystemDateYYYDDMM();
			
			
			driver.findElement(By.name("lastname")).sendKeys(lastName);
			
			driver.findElement(By.name("support_start_date")).clear();
			driver.findElement(By.name("support_start_date")).sendKeys(startDate);
			
			driver.findElement(By.name("support_end_date")).clear();
			driver.findElement(By.name("support_end_date")).sendKeys(endDate);
			
			
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
			//verify Header phone Number info Expected Result
			String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
			if(actStartDate.contains(startDate)) {
				System.out.println(startDate + "information is  verified==PASS");
			} else {
				System.out.println(startDate + "information is not verified==FAIL");
			}
			
			String actendDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
			if(actendDate.contains(endDate)) {
				System.out.println(endDate + "information is  verified==PASS");
			} else {
				System.out.println(endDate + "information is not verified==FAIL");
			}
			
			
			//step : logout
			Actions act=new Actions(driver);
			act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
			driver.findElement(By.linkText("Sign Out")).click();
			driver.quit();

		}


}

