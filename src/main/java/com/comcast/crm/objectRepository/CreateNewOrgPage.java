package com.comcast.crm.objectRepository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class CreateNewOrgPage {
		
		WebDriver driver;
		
		public CreateNewOrgPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		//Rule1:Create seperate java class
		//Rule2:Object Creation
		
		@FindBy(name="accountname")
		private WebElement OrgName;
		
		@FindBy(id="phone")
		private WebElement Phone;
		
		@FindBy(name="industry")
		private WebElement Industry;
		
		@FindBy(name="accounttype")
		private WebElement Type;
		
		@FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
		private WebElement SaveButton;
		
		//Rule3:Object Intialisation
		//Rule4: Object Encapsulation
		
		public WebElement getOrgName() {
			return OrgName;
		}

		public WebElement getPhone() {
			return Phone;
		}

		public WebElement getIndustry() {
			return Industry;
		}
		
		public WebElement getType() {
			return Type;
		}
		public WebElement getSaveButton() {
			return SaveButton;
		}
		
		//Rule5: provide action
		
		public void CreateOrg(String Org_Name) {
			driver.manage().window().maximize();
			OrgName.sendKeys(Org_Name);	
			
		}
		public void CreateOrg(String Org_Name,String ph_no) {
			driver.manage().window().maximize();
			OrgName.sendKeys(Org_Name);	
			Phone.sendKeys(ph_no);
		}
		public void SaveButton() {
			SaveButton.click();
		}
		

	}
