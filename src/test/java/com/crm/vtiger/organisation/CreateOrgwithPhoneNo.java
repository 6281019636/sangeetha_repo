
package com.crm.vtiger.organisation;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.generic.baseutility.BaseClass;
import com.comcast.crm.generic.baseutility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutlity.JavaUtility;
import com.comcast.crm.generic.webdriverutlity.UtilityClassOject;
import com.comcast.crm.objectRepository.*;

public class CreateOrgwithPhoneNo extends ParameterExecution {

    @Test(groups= {"Sanity","Regression"},retryAnalyzer = com.crm.listenersUtility.RetryAnalyzerImplementation.class)
    public void createOrgWithPhoneNo() throws IOException {
       String b=System.getProperty("browser");
        System.out.println(b);
        String e=System.getProperty("env","qa");
        JavaUtility jlib = new JavaUtility();
        ExcelUtility elib = new ExcelUtility();

        int randomint = jlib.getRandomNumber();

        String OrgName = elib.getDataFromExcel("org", 7, 2) + randomint;
        String PhNo = elib.getDataFromExcel("org", 7, 3);

        WebDriver driver = UtilityClassOject.getDriver();

        HomePage hp = new HomePage(driver);
        OrgPage op = new OrgPage(driver);
        CreateNewOrgPage cno = new CreateNewOrgPage(driver);
        OrgInfoPage oip = new OrgInfoPage(driver);

        hp.Orgclick();
        op.CreateOrgClick();
        cno.CreateOrg(OrgName, PhNo);

        cno.SaveButton();

        String Phone = oip.validationwithPhone();

        Assert.assertTrue(Phone.contains(PhNo));

        System.out.println("Organization created with Phone Number");
    }
}
