package Vivekjollyacademy.SeleniumFrameork;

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

import io.github.bonigarcia.wdm.WebDriverManager;
import vivekjollyPsageobjects.LandingPage;

public class StatndAloneTest {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
		String productName = "ZARA COAT 3";
		String country = "Ind";
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		LandingPage landingPage = new LandingPage(driver);
		driver.findElement(By.id("userEmail")).sendKeys("jolly@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Hacker@maniac!@#");
		driver.findElement(By.id("login")).click();

		// 1️⃣ Wait for login toast
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div[aria-label='Login Successfully']")));

		// 2️⃣ Wait for loading spinner inside cards
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("ngx-spinner div")));

		// 3️⃣ Get all products
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		// 4️⃣ Find Zara Coat 3 card
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("ZARA COAT 3"))
				.findFirst().orElseThrow();

		// 5️⃣ Select the real Add to Cart button inside that card
		WebElement addToCartBtn = prod.findElement(By.cssSelector("button.btn.w-10"));

		// 6️⃣ Wait for THIS EXACT button
		wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));

		// 7️⃣ Click the button
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", addToCartBtn);

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("#toast-container")));

		driver.findElement(By.cssSelector("[routerlink='dashboard/cart']")).click();
		List<WebElement> products1 = driver.findElements(By.cssSelector(".infoWrap .cartSection h3"));
		boolean match = products1.stream().anyMatch(products2 -> products2.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);

		WebElement checkoutBtn = driver.findElement(By.cssSelector(".subtotal button"));

		js.executeScript("arguments[0].click();", checkoutBtn);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[placeholder='Select Country']")));
		driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys(country);
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results span")));
		List<WebElement> suggestedCountry = driver.findElements(By.cssSelector(".ta-results span"));
		System.out.println(suggestedCountry.size());

		WebElement item = suggestedCountry.stream().filter(cntry -> cntry.getText().equalsIgnoreCase("India"))
				.findFirst().orElse(null);
		WebElement clickableCountry = item.findElement(By.xpath("(//span[contains(text(),'India')])[2]"));

		js.executeScript("arguments[0].click();", clickableCountry);

		WebElement placeOrderBtn = driver.findElement(By.cssSelector(".btnn"));
		js.executeScript("arguments[0].click();", placeOrderBtn);

		String thanksText = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(true, thanksText);

		driver.quit();

	}

}
