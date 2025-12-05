package com.Jupiter.ecom.BusinessUtil.ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShopPage {

	WebDriver driver;

	public ShopPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//h4[text()='Smiley Bear']/following-sibling::*/a[text()='Buy']")
	private WebElement smileyBearBuyButton;

	@FindBy(xpath = "//h4[text()='Teddy Bear']/following-sibling::*/a[text()='Buy']")
	private WebElement TeddyBearBuyButton;
	
	public WebElement getSmileyBearBuyButton() {
		return smileyBearBuyButton;
	}
	
	public WebElement getTeddyBearBuyButton() {
		return TeddyBearBuyButton;
	}
	
}
