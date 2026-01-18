package vivekjollyPsageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import vivekjolly.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userPassword")
	WebElement passwrd;

	@FindBy(id = "login")
	WebElement loginBtn;

	@FindBy(css = ".ng-trigger-flyInOut")
	WebElement errorMessage;
	//

	By loginToastBy = By.cssSelector("div[aria-label='Login Successfully']");
	By spinnerBy = By.cssSelector("ngx-spinner div");

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));

	public void loginApplication(String email, String password) {
		userEmail.sendKeys(email);
		passwrd.sendKeys(password);
		loginBtn.click();
		waitForinVisibility(spinnerBy);
		waitForinVisibility(loginToastBy);

	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}

	public String errorValidations(String email, String password) {
		userEmail.sendKeys(email);
		passwrd.sendKeys(password);
		loginBtn.click();

		waitForVisibility(errorMessage);
		System.out.println("from function" + " " + errorMessage.getText());
		return errorMessage.getText();
	}

}
