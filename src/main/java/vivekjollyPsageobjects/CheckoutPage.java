package vivekjollyPsageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import vivekjolly.AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents{
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".subtotal button")
	WebElement checkoutBtn;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement countryBox;
	
	@FindBy(css=".btnn")
	WebElement placeOrderBtn;
	
	
	By countryInputBoxBy = By.cssSelector("[placeholder='Select Country']");
	By countryDropdownBy = By.cssSelector(".ta-results span");
	
	public void goToCheckoutPage() {
        //checkoutBtn.click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", checkoutBtn);
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[placeholder='Select Country']")));
		waitForVisibility(countryInputBoxBy);
	}
	
	public void selectCountry(String country) {
		//driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys(country);
		countryBox.sendKeys(country);
		waitForVisibility(countryDropdownBy);
		List<WebElement>suggestedCountry= driver.findElements(By.cssSelector(".ta-results span"));
		System.out.println(suggestedCountry.size());
		
		WebElement item = suggestedCountry.stream().filter(cntry->cntry.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
		WebElement clickableCountry = item.findElement(By.xpath("(//span[contains(text(),'India')])[2]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", clickableCountry);
	}
	
	public void placeOrder() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", placeOrderBtn);
	}
	
	
	
	
	
	

}
