package Vivekjollyacademy.SeleniumFrameork;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.WebDriverListenerException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Vivekjollyacademy.TestComponents.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import vivekjollyPsageobjects.CartPage;
import vivekjollyPsageobjects.CheckoutPage;
import vivekjollyPsageobjects.LandingPage;
import vivekjollyPsageobjects.ProductCatalogue;
import vivekjollyPsageobjects.ThankyouPage;

public class SubmitOrderTest extends BaseTest {

	@Test
	public void submitOrder() throws IOException {

		String productName = "ZARA COAT 3";
		String country = "Ind";

		landingPage.loginApplication("jolly@gmail.com", "Hacker@maniac!@#");
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		productCatalogue.getProdList();
		productCatalogue.addToCrt(productName);
		CartPage cartPage = new CartPage(driver);
		cartPage.goToCartPage();
		List<WebElement> prodAddedInCartPage = cartPage.verifyProduct(productName);
		boolean match = prodAddedInCartPage.stream()
				.anyMatch(products2 -> products2.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		checkoutPage.goToCheckoutPage();
		checkoutPage.selectCountry(country);
		checkoutPage.placeOrder();
		ThankyouPage thankyouPage = new ThankyouPage(driver);
		String thanksText = thankyouPage.verifyThankyouText();
		System.out.println(thanksText);
		Assert.assertTrue(true, thanksText);

	}

}
