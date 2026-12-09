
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

import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutlity.WebDriverUtility;
import com.comcast.crm.objectRepository.LoginPage;

public class BaseClass {

    protected WebDriver driver;

    DataBaseUtility dlib = new DataBaseUtility();
    FileUtility flib = new FileUtility();
    WebDriverUtility wlib = new WebDriverUtility();

    // Connect to Database
    @BeforeSuite(alwaysRun = true)
    public void ConfigBS() throws SQLException {

        System.out.println("====== Connect to Database ======");

        // dlib.getDbconnection();

    }

    // Launch Browser
    
    @BeforeClass(alwaysRun = true)
    public void ConfigBC() throws IOException {

        System.out.println("====== Before Class Started ======");

        String BROWSER = flib.getDataFromPropertiesFile("browser");

        System.out.println("Browser from properties: " + BROWSER);

        if (BROWSER.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();

        }
        else if (BROWSER.equalsIgnoreCase("firefox")) {

            driver = new FirefoxDriver();

        }
        else if (BROWSER.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        }
        else {

            throw new IllegalArgumentException("Invalid browser: " + BROWSER);

        }

        System.out.println("Browser Launched Successfully");

    }

    // Login to Application
    @BeforeMethod(alwaysRun = true)
    public void ConfigBM() throws IOException {

        String url = flib.getDataFromPropertiesFile("url");
        String username = flib.getDataFromPropertiesFile("username");
        String password = flib.getDataFromPropertiesFile("password");

        driver.get(url);

        wlib.waitForPageToLoad(driver);

        driver.manage().window().maximize();

        LoginPage lp = new LoginPage(driver);

        lp.LoginApp(username, password);

        System.out.println("=========== Login to Application ===========");

    }


    // Logout from Application
    @AfterMethod(alwaysRun = true)
    public void ConfigAM() {

        System.out.println("=========== Logout the Application ===========");

    }

    // Close Browser
    @AfterClass(alwaysRun = true)
    public void ConfigAC() {

        if (driver != null) {

            driver.quit();

        }

        System.out.println("=========== Close the Browser ===========");

    }

    // Close Database Connection
    @AfterSuite(alwaysRun = true)
    public void ConfigAS() throws SQLException {

        System.out.println("====== After Suite Executed ======");

        // dlib.closeDbconnection();

    }

}
