package vivekjollyPsageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vivekjolly.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[routerlink='/dashboard/cart']")
	WebElement cartLink;

	@FindBy(css = "")
	WebElement addedProduct;

	@FindBy(css = ".infoWrap .cartSection h3")
	List<WebElement> prodAddedInCartPage;

	public void goToCartPage() {
		cartLink.click();
	}

	public List<WebElement> verifyProduct(String prodName) {

		return prodAddedInCartPage;
	}

}
