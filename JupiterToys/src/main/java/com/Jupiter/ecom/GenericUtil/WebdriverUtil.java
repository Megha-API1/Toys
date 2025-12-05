package com.Jupiter.ecom.GenericUtil;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtil {
	
	public void selectByVT(WebElement ele,String text) {
		Select sel = new Select(ele);
		sel.selectByVisibleText(text);
	}
	
	public void wait(WebDriver driver,int time) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
	}
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void waitToClick(WebDriver driver, WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();;
	}
	
	public void alertaccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public String currenturl(WebDriver driver) {
		return driver.getCurrentUrl();
	}
}
