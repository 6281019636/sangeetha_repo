package com.comcast.crm.objectRepository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class HomePage {
		
		WebDriver driver;
		
		public HomePage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		//Rule1:Create seperate java class
		//Rule2:Object Creation
		
		@FindBy(xpath="//a[text()='Organizations']")
		private WebElement OrgLink;
		
		@FindBy(xpath="//a[text()='Contacts']")
		private WebElement ContactsLink;
		
		//Rule3:Object Intialisation
		//Rule4: Object Encapsulation
		
		public WebElement getOrgLink() {
			return OrgLink;
		}

		public WebElement getContactsLink() {
			return ContactsLink;
		}	
		
		//Rule5: provide action
		
		public void Orgclick() {
			OrgLink.click();				
		}
		public void Contactclick() {
			driver.manage().window().maximize();
			ContactsLink.click();				
		}

	}

