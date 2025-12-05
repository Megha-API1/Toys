package com.Jupiter.ecom.Scenarios;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Jupiter.ListenerUtil.ListenerImpl;
import com.Jupiter.ListenerUtil.UtilityClassObject;
import com.Jupiter.ecom.BusinessUtil.ObjectRepo.CartPage;
import com.Jupiter.ecom.BusinessUtil.ObjectRepo.ContactPage;
import com.Jupiter.ecom.BusinessUtil.ObjectRepo.HomePage;
import com.Jupiter.ecom.BusinessUtil.ObjectRepo.ShopPage;
import com.Jupiter.ecom.GenericUtil.BaseClass;
import com.Jupiter.ecom.GenericUtil.ExcelUtility;
import com.aventstack.extentreports.Status;

@Listeners (ListenerImpl.class)

public class Scenarios extends BaseClass {
	
	@Test
	public void scenario1() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		ShopPage sp = new ShopPage(driver);
		CartPage cp = new CartPage(driver);
		
		String expectedItem = "Smiley Bear";
		
		hp.getStartShoppingLink().click();
		
		sp.getSmileyBearBuyButton().click();
		hp.getCartLink().click();
		String actItem = driver.findElement(By.xpath("//tr[@ng-repeat='item in cart.items()']/td[1]")).getText();
		Assert.assertEquals(actItem, expectedItem);
		cp.getCheckOutButton().click();
	}
	
	@Test
	public void scenario2() {
		
		HomePage hp = new HomePage(driver);
		ShopPage sp = new ShopPage(driver);
		CartPage cp = new CartPage(driver);
		
		String expectedItem = "Teddy Bear";
		
		hp.getShopLink().click();
		
		sp.getTeddyBearBuyButton().click();
		hp.getCartLink().click();
		String actItem = driver.findElement(By.xpath("//tr[@ng-repeat='item in cart.items()']/td[1]")).getText();
		Assert.assertEquals(actItem, expectedItem);
		UtilityClassObject.getTest().log(Status.INFO, "assertion passed");
		driver.findElement(By.xpath("//tr[@ng-repeat='item in cart.items()']/td[5]")).click();
	}
	
	@Test(dataProviderClass = ExcelUtility.class, dataProvider = "MultiData")
	public void scenario3(String forename, String email, String message) {
		
		HomePage hp = new HomePage(driver);
		ShopPage sp = new ShopPage(driver);
		CartPage cp = new CartPage(driver);
		ContactPage contp = new ContactPage(driver);
		
		hp.getContactLink().click();
		
		contp.getForenameTextfield().sendKeys(forename+new Random().nextInt(20));
		contp.getEmailTextfield().sendKeys(email);
		contp.getMessageTextfield().sendKeys(message);
		contp.getSubmitButton().click();
		String headermessage = contp.getSuccessmessage().getText();
		Assert.assertTrue(headermessage.contains("we appreciate your feedback."),"Contact not created");
	}
	
	@Test
	public void scenario4() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		ShopPage sp = new ShopPage(driver);
		CartPage cp = new CartPage(driver);
		
		hp.getStartShoppingLink().click();
		
		List<WebElement> buy = driver.findElements(By.xpath("//a[text()='Buy']"));
		for(WebElement b : buy) {
			b.click();
		}
		hp.getCartLink().click();
		cp.getEmptyCartButton().click();
		cp.getConfirmRemoveItem().click();
		List<WebElement> l = driver.findElements(By.xpath("//tr[@ng-repeat='item in cart.items()']"));
		Assert.assertTrue(l.isEmpty(), "Cart not empty");
	
	}
	
	@Test
	public void scenario5() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);
		ShopPage sp = new ShopPage(driver);
		CartPage cp = new CartPage(driver);
		
		hp.getStartShoppingLink().click();
		
		sp.getSmileyBearBuyButton().click();
		sp.getTeddyBearBuyButton().click();
		hp.getCartLink().click();
		cp.getShoplink().click();
		Assert.assertTrue(wlib.currenturl(driver).contains("shop"));
	}
	
	
}
