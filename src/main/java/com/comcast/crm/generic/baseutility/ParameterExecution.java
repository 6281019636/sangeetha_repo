package com.comcast.crm.generic.baseutility;

	import java.io.IOException;
	import java.sql.SQLException;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.AfterClass;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.Parameters;

    import com.comcast.crm.generic.databaseutility.DataBaseUtility;
    import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutlity.UtilityClassOject;
import com.comcast.crm.generic.webdriverutlity.WebDriverUtility;
    import com.comcast.crm.objectRepository.LoginPage;
  

	public class ParameterExecution {
		
		//protected  WebDriver driver;
		
		DataBaseUtility dlib = new DataBaseUtility();
		FileUtility flib= new FileUtility();
		WebDriverUtility wlib = new WebDriverUtility();

		@BeforeSuite(alwaysRun = true)
		public void ConfigBS() throws SQLException {
			dlib.getDbconnection();
			System.out.println("======connect to databse========");

		}
		@Parameters("browser")
		@BeforeClass
		public void ConfigBC(String BROWSER) throws IOException {		

			    System.out.println("Before Class Started");
			    System.out.println("Browser from properties: " + BROWSER);

			    WebDriver driver = null;
			    if(BROWSER.equals("chrome")) {
			        driver = new ChromeDriver();
			    }
			    else if(BROWSER.equals("firefox")) {
			        driver = new FirefoxDriver();
			    }
			    else if(BROWSER.equals("edge")) {
			        driver = new EdgeDriver();
			    }
			    else {
			        driver = new ChromeDriver();
			    }

			    UtilityClassOject.setDriver(driver);
			    System.out.println("Browser Launched Successfully");
			}
		

		@BeforeMethod
		public void ConfigBM() throws IOException {
			
			WebDriver driver = UtilityClassOject.getDriver();
			
			String url= flib.getDataFromPropertiesFile("url");
			String username= flib.getDataFromPropertiesFile("username");
			String password= flib.getDataFromPropertiesFile("password");
			driver.get(url);
			wlib.waitForPageToLoad(driver);
			driver.manage().window().maximize();
			LoginPage lp= new LoginPage(driver);
			lp.LoginApp(username, password);
			System.out.println("===========login to application=========");
		}

		@AfterMethod
		public void ConfigAM() throws InterruptedException {
			System.out.println("=======Logout the application=========");
			
		}
		
		@AfterClass
		public void ConfigAC() {
			WebDriver driver = UtilityClassOject.getDriver();
			driver.quit();
			System.out.println("=========Close the browser=========");
		}
		
		@AfterSuite
		public void ConfigAS() throws SQLException {
			System.out.println("=====After Suite Executed========");
			dlib.closeDbconnection();		
			
		}
		

	}
	
