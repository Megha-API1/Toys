package com.Jupiter.ecom.BusinessUtil.ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {

	WebDriver driver;

	public ContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="forename")
	private WebElement ForenameTextfield;

	@FindBy(id="surname")
	private WebElement SurnameTextfield;
	
	@FindBy(id="email")
	private WebElement emailTextfield;
	
	@FindBy(id="telephone")
	private WebElement TelephoneTextfield;
	
	@FindBy(id = "message")
	private WebElement MessageTextfield;
	
	@FindBy(xpath = "//a[text()='Submit']")
	private WebElement submitButton;
	
	@FindBy(xpath = "//div[@class='alert alert-success']")
	private WebElement successmessage;

	public WebElement getSuccessmessage() {
		return successmessage;
	}

	public WebElement getForenameTextfield() {
		return ForenameTextfield;
	}

	public WebElement getSurnameTextfield() {
		return SurnameTextfield;
	}

	public WebElement getEmailTextfield() {
		return emailTextfield;
	}

	public WebElement getTelephoneTextfield() {
		return TelephoneTextfield;
	}

	public WebElement getMessageTextfield() {
		return MessageTextfield;
	}

	public WebElement getSubmitButton() {
		return submitButton;
	}
	
}
