package vivekjollyPsageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vivekjolly.AbstractComponents.AbstractComponents;

public class ThankyouPage extends AbstractComponents{
	
	
	WebDriver driver;
	public ThankyouPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//driver.findElement(By.cssSelector(".hero-primary")).getText();
	@FindBy(css=".hero-primary")
	WebElement thankyouText;
	
	public String verifyThankyouText() {
		return thankyouText.getText();
	}
	

}
