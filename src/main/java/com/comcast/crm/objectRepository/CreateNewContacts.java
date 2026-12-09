package com.comcast.crm.objectRepository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class CreateNewContacts {
	WebDriver driver;
		
		public CreateNewContacts(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		//Rule1:Create seperate java class
		//Rule2:Object Creation
		
		@FindBy(name="lastname")
		private WebElement ContactLastName;
		
		@FindBy(xpath="(//img[@src='themes/softed/images/select.gif'])[1]")
		private WebElement orgClick;
		
		@FindBy(name="support_start_date")
		private WebElement Supportdate;
		
		@FindBy(name="support_end_date")
		private WebElement Enddate;
		
		@FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
		private WebElement SaveButton;
		
		//Rule3:Object Intialisation
		//Rule4: Object Encapsulation
		
		public WebElement getContactLastName() {
			return ContactLastName;
		}

		public WebElement getorgClick() {
			return orgClick;
		}

		public WebElement getSupportdate() {
			return Supportdate;
		}
		
		public WebElement getEnddate() {
			return Enddate;
		}
		public WebElement getSaveButton() {
			return SaveButton;
		}
		
		//Rule5: provide action
		
		public void CreateContact(String Contact_Name) {
			driver.manage().window().maximize();
			ContactLastName.sendKeys(Contact_Name);	
		}
		
		public void CreateContactWithOrg(String Contact_Name) {
			driver.manage().window().maximize();
			ContactLastName.sendKeys(Contact_Name);	
			orgClick.click();		
		}
		
		public void CreateOrgwithdate(String Contact_Name,String StartDate,String End_date) {
			driver.manage().window().maximize();
			ContactLastName.sendKeys(Contact_Name);	
			Supportdate.clear();
			Supportdate.sendKeys(StartDate);
			Enddate.clear();
			Enddate.sendKeys(End_date);
			
		}
		
		public void SaveBtn() {		
			SaveButton.click();
		}
		

	}

