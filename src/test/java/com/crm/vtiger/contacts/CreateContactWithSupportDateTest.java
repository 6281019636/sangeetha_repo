
package com.crm.vtiger.contacts;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.generic.baseutility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutlity.JavaUtility;
import com.comcast.crm.generic.webdriverutlity.UtilityClassOject;
import com.comcast.crm.objectRepository.*;
@Listeners(com.crm.listenersUtility.ListenerImplementation.class)
public class CreateContactWithSupportDateTest extends ParameterExecution {

    @Test(groups= {"Sanity", "Regression"},retryAnalyzer = com.crm.listenersUtility.RetryAnalyzerImplementation.class)
    public void createContactWithSupportDate() throws IOException {

        JavaUtility jlib = new JavaUtility();
        ExcelUtility elib = new ExcelUtility();

        String ContactName = elib.getDataFromExcel("contact", 4, 2);

        WebDriver driver = UtilityClassOject.getDriver();
        HomePage hp = new HomePage(driver);
        ContactsPage cp = new ContactsPage(driver);
        CreateNewContacts cnc = new CreateNewContacts(driver);
        ContactsInfoPage cip = new ContactsInfoPage(driver);

        hp.Contactclick();
        cp.CreateContactsClick();

        String AddDate = jlib.getSystemDateYYYDDMM();
        String dataReq = jlib.getReqDateYYYYMMDD(30);

        cnc.CreateOrgwithdate(ContactName, AddDate, dataReq);
        cnc.SaveBtn();

        String Suppdate = cip.validateSupportdate();

        Assert.assertTrue(Suppdate.contains(AddDate));

        System.out.println("Contact created with Support Start Date");
    }
}
