
package com.crm.vtiger.contacts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.generic.baseutility.BaseClass;
import com.comcast.crm.generic.baseutility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutlity.UtilityClassOject;
import com.comcast.crm.generic.webdriverutlity.WebDriverUtility;
import com.comcast.crm.objectRepository.*;
@Listeners(com.crm.listenersUtility.ListenerImplementation.class)
public class CreateContactWithOrgTest extends ParameterExecution {

    @Test(groups= {"Sanity", "Regression"},retryAnalyzer = com.crm.listenersUtility.RetryAnalyzerImplementation.class)
    public void createContactWithOrg() throws IOException {

        ExcelUtility elib = new ExcelUtility();
        WebDriverUtility wblib = new WebDriverUtility();

        String ContactName = elib.getDataFromExcel("contact", 7, 2);
        String OrgName = elib.getDataFromExcel("contact", 7, 3);

        WebDriver driver = UtilityClassOject.getDriver();
        HomePage hp = new HomePage(driver);
        ContactsPage cp = new ContactsPage(driver);
        CreateNewContacts cnc = new CreateNewContacts(driver);

        hp.Contactclick();
        cp.CreateContactsClick();

        cnc.CreateContactWithOrg(ContactName);
        wblib.switchToOnUrl(driver, "module=Accounts");
        driver.findElement(By.xpath("//a[text()='" + OrgName + "']")).click();
        wblib.switchToOnUrl(driver, "module=Contacts");
        cnc.SaveBtn();

        String org_name = driver.findElement(By.xpath("//a[text()='" + OrgName + "']")).getText();

        Assert.assertTrue(org_name.contains(OrgName));

        System.out.println("Contact created with Organization");
    }
}
