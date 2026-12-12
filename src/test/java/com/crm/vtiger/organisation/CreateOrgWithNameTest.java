
package com.crm.vtiger.organisation;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutlity.JavaUtility;
import com.comcast.crm.generic.webdriverutlity.UtilityClassOject;
import com.comcast.crm.objectRepository.CreateNewOrgPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.OrgInfoPage;
import com.comcast.crm.objectRepository.OrgPage;

import com.comcast.crm.generic.baseutility.BaseClass;
import com.comcast.crm.generic.baseutility.ParameterExecution;
@Listeners(com.crm.listenersUtility.ListenerImplementation.class)
public class CreateOrgWithNameTest extends ParameterExecution{

    @Test(groups = {"Smoke", "Sanity", "Regression"},retryAnalyzer = com.crm.listenersUtility.RetryAnalyzerImplementation.class)
    public void createOrgWithName() throws IOException {

        JavaUtility jlib = new JavaUtility();
        ExcelUtility elib = new ExcelUtility();

        String OrgName = elib.getDataFromExcel("org", 1, 2) + jlib.getRandomNumber();

        WebDriver driver = UtilityClassOject.getDriver();
        HomePage hp = new HomePage(driver);
        OrgPage op = new OrgPage(driver);
        CreateNewOrgPage cno = new CreateNewOrgPage(driver);
        OrgInfoPage oip = new OrgInfoPage(driver);

        hp.Orgclick();
        op.CreateOrgClick();
        cno.CreateOrg(OrgName);

        cno.SaveButton();

        String name = oip.validationwithName();

        Assert.assertTrue(
            name.contains(OrgName),
            "Organization name is not matching"
        );

        System.out.println("Organization created successfully");
    }
}
