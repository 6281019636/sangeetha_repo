package com.comcast.crm.generic.webdriverutlity;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	
	public void waitForPageToLoad(WebDriver driver){
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));		
	}
	public void waitForElePresent(WebDriver driver,WebElement ele){
	 WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
	 wait.until(ExpectedConditions.visibilityOf(ele));
	}
	public void switchToOnUrl(WebDriver driver,String partialUrl) {
		Set<String> id=driver.getWindowHandles();
		 Iterator<String> it1= id.iterator();
		 while(it1.hasNext()) {
			 String windowId1= it1.next();
			 driver.switchTo().window(windowId1);
			 String mainurl=driver.getCurrentUrl();
			 if(mainurl.contains(partialUrl)) {
				 break;
			 }
			}	 
	}
	public void switchToOnTitle(WebDriver driver,String partialTitle) {
		Set<String> id=driver.getWindowHandles();
		 Iterator<String> it1= id.iterator();
		 while(it1.hasNext()) {
			 String windowId= it1.next();
			 driver.switchTo().window(windowId);
			 String mainurl=driver.getTitle();
			 if(mainurl.contains(partialTitle)) {
				 break;
			 }
			}	 
	}
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);		
	}
	public void switchToFrame(WebDriver driver,String nameId) {
		driver.switchTo().frame(nameId);		
	}
	public void switchToFrame(WebDriver driver,WebElement ele) {
		driver.switchTo().frame(ele);		
	}
	
	public void switchToAlertAccept(WebDriver driver){
		driver.switchTo().alert().accept();		
	}
	public void switchToAlertDismiss(WebDriver driver){
		driver.switchTo().alert().dismiss();	
	}
	public void selectByVisibleText(WebElement ele,String text) {
		Select sel= new Select(ele);
		sel.selectByVisibleText(text);
	}
	public void selectByIndex(WebElement ele,int index) {
		Select sel= new Select(ele);
		sel.selectByIndex(index);
	}
	public void selectByValue(WebElement ele,String value) {
		Select sel= new Select(ele);
		sel.selectByValue(value);
	}
	public void mouseMoveOnEle(WebDriver driver,WebElement ele) {
		Actions act= new Actions(driver);
		act.moveToElement(ele).perform();		
	}
	public void doubleclick(WebDriver driver,WebElement ele) {
		Actions act= new Actions(driver);
		act.doubleClick(ele).perform();		
	}

}