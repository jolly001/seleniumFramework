package vivekjollyPsageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vivekjolly.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {
	WebDriver driver;
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}		
	
	
	
	@FindBy(css=".mb-3")
	List <WebElement> products;

	
	By loginToastBy= By.cssSelector("div[aria-label='Login Successfully']");
	By spinnerBy = By.cssSelector("ngx-spinner div");
	By addToCartBtnBy = By.cssSelector("button.btn.w-10");
	By addedToCartToastBy = By.id("#toast-container");
	
	public List<WebElement> getProdList() {
			waitForinVisibility(loginToastBy);
			waitForinVisibility(spinnerBy);
		return products;
	}
	
	public WebElement getProdByName(String ProdName) {
		WebElement prod = getProdList().stream()
		        .filter(product -> product.findElement(By.cssSelector("b"))
		        .getText().equalsIgnoreCase(ProdName))
		        .findFirst()
		        .orElseThrow();
		return prod;

	}
	
	public void addToCrt(String ProdName) {
		
		WebElement prod=getProdByName(ProdName);
		WebElement addToCartBtn = prod.findElement(By.cssSelector("button.btn.w-10"));
		prod.findElement(addToCartBtnBy);
		waitForEleToBrClicable(addToCartBtnBy);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();",addToCartBtn);
		waitForinVisibility(addedToCartToastBy);
	}

}
