
package com.crm.vtiger.contacts;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.generic.baseutility.BaseClass;
import com.comcast.crm.generic.baseutility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutlity.UtilityClassOject;
import com.comcast.crm.objectRepository.*;

@Listeners(com.crm.listenersUtility.ListenerImplementation.class)
public class CreateContactWithNameTest extends ParameterExecution {

    @Test(groups= {"Smoke", "Sanity", "Regression"}, retryAnalyzer = com.crm.listenersUtility.RetryAnalyzerImplementation.class)
    public void createContactWithName() throws IOException {

        ExcelUtility elib = new ExcelUtility();

        String ContactName = elib.getDataFromExcel("contact", 1, 2);

        WebDriver driver = UtilityClassOject.getDriver();
        HomePage hp = new HomePage(driver);
        ContactsPage cp = new ContactsPage(driver);
        CreateNewContacts cnc = new CreateNewContacts(driver);
        ContactsInfoPage cip = new ContactsInfoPage(driver);

        hp.Contactclick();
        cp.CreateContactsClick();
        cnc.CreateContact(ContactName);
        cnc.SaveBtn();

        String name = cip.ValidateWithName();

        Assert.assertTrue(name.contains(ContactName));

        System.out.println("Contact created successfully");
    }
}
