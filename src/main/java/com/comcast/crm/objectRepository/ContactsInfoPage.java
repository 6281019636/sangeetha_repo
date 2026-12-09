package com.comcast.crm.objectRepository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class ContactsInfoPage {
	WebDriver driver;
		
		public ContactsInfoPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		//Rule1:Create seperate java class
		//Rule2:Object Creation
		
		@FindBy(id="dtlview_Last Name")
		private WebElement validateName;
		
		@FindBy( id="dtlview_Support Start Date")
		private WebElement validateSupportdate;
		
		@FindBy(name="support_end_date")
		private WebElement validateEnddate;

		
		//Rule3:Object Intialisation
		//Rule4: Object Encapsulation
		
		public WebElement getvalidateName() {
			return validateName;
		}
		
		public WebElement getvalidateSupportdate() {
			return validateSupportdate;
		}
		
		public WebElement getvalidateEnddate() {
			return validateEnddate;
		}

		
		//Rule5: provide action
		
		public String ValidateWithName() {
			return validateName.getText();
		}
		
		public String validateSupportdate() {
			return validateSupportdate.getText();		
		}
		
		public String validateEnddate() {
			return validateEnddate.getText();
			
		}

	}
