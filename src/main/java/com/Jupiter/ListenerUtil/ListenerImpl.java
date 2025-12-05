package com.Jupiter.ListenerUtil;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.Jupiter.ecom.GenericUtil.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerImpl implements ITestListener,ISuiteListener{

	public ExtentReports report;
	public static ExtentTest test;
	String time = new Date().toString().replace(" ", "_").replace(":", "_");
	
	@Override
	public void onStart(ISuite suite) {
		
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/adreport_"+time+".html");
		spark.config().setDocumentTitle("Jupiter suite Report");
		spark.config().setReportName("JupiterToys Report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("BROWSER", "CHROME");
	}
	
	@Override
	public void onFinish(ISuite suite) {
		report.flush();

	}
	
	@Override
	public void onTestStart(ITestResult res) {
		test = report.createTest(res.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
        test.log(Status.INFO, res.getMethod().getMethodName()+"==> STARTED <==");
	}
	
	@Override
	public void onTestSuccess(ITestResult res) {
		test.log(Status.PASS, res.getMethod().getMethodName()+"==> SUCCESS <==");
	}
		
	@Override
	public void onTestFailure(ITestResult res) {
		
		String testName=res.getMethod().getMethodName();
		String filePath = ((TakesScreenshot)BaseClass.sdriver).getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(filePath, testName+"_"+time);
        test.log(Status.FAIL, res.getMethod().getMethodName()+"==> FAILED <==");

	}
}
