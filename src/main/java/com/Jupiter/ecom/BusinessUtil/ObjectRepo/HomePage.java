package com.Jupiter.ecom.BusinessUtil.ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[text()='Start Shopping »']")
	private WebElement startShoppingLink;
	
	@FindBy(xpath = "//a[text()='Home']")
	private WebElement homeLink;
	
	@FindBy(xpath = "//a[text()='Shop']")
	private WebElement shopLink;
	
	@FindBy(xpath = "//a[text()='Contact']")
	private WebElement contactLink;
	
	@FindBy(xpath = "//a[contains(text(),'Cart')]")
	private WebElement cartLink;
	
	@FindBy(xpath = "//a[contains(text(),'Login']")
	private WebElement loginLink;

	public WebElement getStartShoppingLink() {
		return startShoppingLink;
	}
	
	public WebElement getLoginLink() {
		return loginLink;
	}

	public WebElement getHomeLink() {
		return homeLink;
	}

	public WebElement getShopLink() {
		return shopLink;
	}

	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getCartLink() {
		return cartLink;
	}
	
}

