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

public class ErrorValidations extends BaseTest {

	@Test
	public void errorValidation() {
		String email = "jolly@tt.com";
		String password = "Manjhd";
		String expectedErrorMsg = "Incorrect email or password.";
		String actualErrorMsg = landingPage.errorValidations(email, password);
		//System.out.println("from test file" + actualErrorMsg);
		Assert.assertEquals(actualErrorMsg, expectedErrorMsg);

	}

}
