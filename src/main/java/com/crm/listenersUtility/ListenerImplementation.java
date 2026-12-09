package com.crm.listenersUtility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.webdriverutlity.UtilityClassOject;


public class ListenerImplementation implements ITestListener, ISuiteListener
{
	public ExtentReports report;
	public ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		System.out.println("----- Suite Execution Started -------");
		String date = new Date().toString().replaceAll(" ", "_").replaceAll(":", "-");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceRepots/report"+" "+date+".html");
		spark.config().setDocumentTitle("Extent Report");
		spark.config().setReportName("Report");
		spark.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows 11");
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("----- Suite Execution Finished -------");
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getMethod().getMethodName() + "----- Execution Started -------");
		test=report.createTest(result.getMethod().getMethodName());
		UtilityClassOject.setTest(test);
		UtilityClassOject.getTest().log(Status.INFO, "----- Execution Started -------");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName() + "----- Execution Succesfull -------");
		UtilityClassOject.getTest().log(Status.PASS, "----- Execution Succesfull -------");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getMethod().getMethodName() + "----- Execution Failed -------");
		UtilityClassOject.getTest().log(Status.FAIL, "----- Execution Failed -------");
		TakesScreenshot ts = (TakesScreenshot)UtilityClassOject.getDriver();
		String src=ts.getScreenshotAs(OutputType.BASE64);
		
		UtilityClassOject.getTest().addScreenCaptureFromBase64String(src, result.getMethod().getMethodName());
		UtilityClassOject.getTest().log(Status.FAIL, result.getThrowable());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(result.getMethod().getMethodName() + "----- Execution Skipped -------");
		UtilityClassOject.getTest().log(Status.SKIP, "----- Execution Skipped -------");
	}
	
}