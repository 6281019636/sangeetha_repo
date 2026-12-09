package com.comcast.crm.objectRepository;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class OrgInfoPage {
		
		WebDriver driver;
		
		public OrgInfoPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		//Rule1:Create seperate java class
		//Rule2:Object Creation
		
		@FindBy(xpath="//span[@id='dtlview_Organization Name']")
		private WebElement validateOrgName;
		
		@FindBy( id="dtlview_Phone")
		private WebElement ValidatePhone;
		
		@FindBy(xpath="//span[@id='dtlview_Industry']")
		private WebElement validateIndustry;
		
		@FindBy(id="dtlview_Type")
		private WebElement validateType;
		
		//Rule3:Object Intialisation
		//Rule4: Object Encapsulation
		
		public WebElement getvalidateOrgName() {
			return validateOrgName;
		}

		public WebElement getValidatePhone() {
			return ValidatePhone;
		}

		public WebElement getvalidateIndustry() {
			return validateIndustry;
		}
		
		public WebElement getvalidateType() {
			return validateType;
		}
		
		//Rule5: provide action
		
		public String validationwithName() {
			return validateOrgName.getText();
		}
		public String validationwithIndustry() {
			return validateIndustry.getText();
		}
		public String validationwithtype() {
			return validateType.getText();
		}
		public String validationwithPhone() {
			return ValidatePhone.getText();
		}

	}

