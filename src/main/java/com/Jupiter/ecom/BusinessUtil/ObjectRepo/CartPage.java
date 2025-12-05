package com.Jupiter.ecom.BusinessUtil.ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	WebDriver driver;

	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Empty Cart")
	private WebElement emptyCartButton;
	
	@FindBy(xpath = "//a[text()='Shopping']")
	private WebElement shoplink;
	
	public WebElement getShoplink() {
		return shoplink;
	}

	@FindBy(linkText = "Check Out")
	private WebElement checkOutButton;

	public WebElement getEmptyCartButton() {
		return emptyCartButton;
	}

	public WebElement getCheckOutButton() {
		return checkOutButton;
	}
	
	@FindBy(xpath = "//a[text()='Yes']")
	private WebElement confirmRemoveItem;

	public WebElement getConfirmRemoveItem() {
		return confirmRemoveItem;
	}
	
}
