package com.comcast.crm.objectRepository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class OrgPage {
		WebDriver driver;
		
		public OrgPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		//Rule1:Create seperate java class
		//Rule2:Object Creation
		
		@FindBy(xpath="//img[@alt='Create Organization...']")
		private WebElement CreateOrgbtn;
		
		@FindBy(xpath="//input[@class='txtBox']")
		private WebElement SearchBox;
		
		@FindBy(id="bas_searchfield")
		private WebElement OrgDD;
		
		@FindBy(name="submit")
		private WebElement SearchNow;
		
		//Rule3:Object Intialisation
		//Rule4: Object Encapsulation
		
		public WebElement getCreateOrgbtn() {
			return CreateOrgbtn;
		}

		public WebElement getSearchBox() {
			return SearchBox;
		}

		public WebElement getOrgDD() {
			return OrgDD;
		}
		
		public WebElement getSearchNow() {
			return SearchNow;
		}
		
		//Rule5: provide action
		
		public void CreateOrgClick() {
			driver.manage().window().maximize();
			CreateOrgbtn.click();				
		}
		public void SearchOrg(String OrgName) {
			driver.manage().window().maximize();
			SearchBox.sendKeys(OrgName);		
			
		}
		
	}
