
package com.crm.vtiger.organisation;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.comcast.crm.generic.baseutility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutlity.JavaUtility;
import com.comcast.crm.generic.webdriverutlity.UtilityClassOject;
import com.comcast.crm.generic.webdriverutlity.WebDriverUtility;
import com.comcast.crm.objectRepository.*;
@Listeners(com.crm.listenersUtility.ListenerImplementation.class)
public class CreateOrgwithIndustryAndTypeTest extends ParameterExecution {

    @Test(groups = {"Sanity", "Regression"},retryAnalyzer = com.crm.listenersUtility.RetryAnalyzerImplementation.class)
    public void createOrgWithIndustryAndType() throws IOException {

        JavaUtility jlib = new JavaUtility();
        ExcelUtility elib = new ExcelUtility();
        WebDriverUtility wblib = new WebDriverUtility();

        int randomint = jlib.getRandomNumber();

        String OrgName = elib.getDataFromExcel("org", 4, 2) + randomint;
        String Industry = elib.getDataFromExcel("org", 4, 3);
        String Type = elib.getDataFromExcel("org", 4, 4);

        WebDriver driver = UtilityClassOject.getDriver();
        HomePage hp = new HomePage(driver);
        OrgPage op = new OrgPage(driver);
        CreateNewOrgPage cno = new CreateNewOrgPage(driver);
        OrgInfoPage oip = new OrgInfoPage(driver);

        hp.Orgclick();
        op.CreateOrgClick();
        cno.CreateOrg(OrgName);

        wblib.selectByVisibleText(cno.getIndustry(), Industry);
        wblib.selectByVisibleText(cno.getType(), Type);

        cno.SaveButton();

        String IndName = oip.validationwithIndustry();
        Assert.assertTrue(IndName.contains(Industry));

        String TypeName = oip.validationwithtype();
        Assert.assertTrue(TypeName.contains(Type));

        System.out.println("Organization created with Industry and Type");
    }
}
