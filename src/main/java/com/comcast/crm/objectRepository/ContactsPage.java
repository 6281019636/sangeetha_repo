package com.comcast.crm.objectRepository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class ContactsPage {
		
		WebDriver driver;
		
		public ContactsPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		//Rule1:Create seperate java class
		//Rule2:Object Creation
		
		@FindBy(xpath="//img[@alt='Create Contact...']")
		private WebElement CreateContactbtn;
		
		@FindBy(xpath="//input[@class='txtBox']")
		private WebElement SearchBox;
		
		@FindBy(id="bas_searchfield")
		private WebElement ContactDD;
		
		@FindBy(name="submit")
		private WebElement SearchNow;
		
		//Rule3:Object Intialisation
		//Rule4: Object Encapsulation
		
		public WebElement getCreateContactbtn() {
			return CreateContactbtn;
		}

		public WebElement getSearchBox() {
			return SearchBox;
		}

		public WebElement getContactDD() {
			return ContactDD;
		}
		
		public WebElement getSearchNow() {
			return SearchNow;
		}
		
		//Rule5: provide action
		
		public void CreateContactsClick() {
			driver.manage().window().maximize();
			CreateContactbtn.click();				
		}
		public void SearchOrg(String OrgName) {
			SearchBox.sendKeys(OrgName);		
		}
		

	}

