package com.comcast.crm.contacttest;

	import java.io.FileInputStream;
	import java.io.IOException;
	import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
    import java.util.Random;
import java.util.Set;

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
	
	public class CreateContactWithOrgTest {
		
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
			String orgName = elib.getDataFromExcel("contact", 7,2)+jlib.getRandomNumber();
			String LastName=elib.getDataFromExcel("contact", 4,2);
		  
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
			driver.findElement(By.linkText("Organizations")).click();
			
			//step3: click on "create organization module" button
			driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
			
			//step4:enter all the details and create new Organization
			driver.findElement(By.name("accountname")).sendKeys(orgName);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
			//verify Header phone Number info Expected Result
			String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			if(headerInfo.contains(orgName)) {
				System.out.println(orgName + "header verified==PASS");
			} else {
				System.out.println(orgName + "header not verified==FAIL");
			}
			
			//step 5 : verify to Organization module
			driver.findElement(By.linkText("Contacts")).click();
			
			//step 6 : click on "create Organization" Button
			driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			
			//step 7 : enter all the details & create new Organization
			driver.findElement(By.name("lastname")).sendKeys(LastName);
			driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
			
			//switch to child window
			
			wlib.switchToOnUrl(driver,"module=Accounts");
			
			driver.findElement(By.name("search_text")).sendKeys(orgName);
			driver.findElement(By.name("search")).click();
			driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
			
			//switch to parent window
			Set<String> set1 = driver.getWindowHandles();
			Iterator<String> it1 = set1.iterator();
			
			
			while(it1.hasNext()) {
				String windowID = it1.next();
				driver.switchTo().window(windowID);
				
				String actUrl = driver.getCurrentUrl();
				if(actUrl.contains("Contacts&actions")) {
					break;
				}
			}
			
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
			//verify Header Phone Number info Expected Result
			
			headerInfo =driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			if(headerInfo.contains(LastName)) {
				System.out.println(LastName +"header verified==PASS");
			}else {
				System.out.println(LastName+"header is verified==FAIL");
			}
			
			
			//verify Header OrgName into Expected Result
			
			String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
			System.out.println(actOrgName);
			
			if(actOrgName.trim().equals(orgName)) {
				System.out.println(orgName+"information is create==PASS");
			}else {
				System.out.println(orgName+"information is not created==FAIL");
			}
			
			
			//step : logout
			Actions act=new Actions(driver);
			act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
			driver.findElement(By.linkText("Sign Out")).click();
			driver.quit();

		}


}


