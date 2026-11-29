package rahulshettyacedemy;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AppTest {

    public static void main(String[] args) {

        String productName = "ZARA COAT 3";

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("https://rahulshettyacademy.com/client");

        // Login
        driver.findElement(By.id("userEmail")).sendKeys("prashantkande21@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Rutvik@6733");
        driver.findElement(By.id("login")).click();

        // Wait for Products
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

        WebElement prod = products.stream()
                .filter(product -> product.findElement(By.cssSelector("b"))
                        .getText().equalsIgnoreCase(productName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product Not Found"));

        // Add To Cart
        WebElement addToCart = prod.findElement(By.cssSelector(".card-body button:last-of-type"));

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", addToCart);
        wait.until(ExpectedConditions.elementToBeClickable(addToCart));
        js.executeScript("arguments[0].click();", addToCart);

        // Wait for Toast & Spinner
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));

        // Open Cart
        WebElement cart = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']")));
        cart.click();

        // Verify Product
        List<WebElement> cartProducts = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector(".cartSection h3")));

        boolean match = cartProducts.stream()
                .anyMatch(p -> p.getText().equalsIgnoreCase(productName));

        Assert.assertTrue(match);

        // Checkout
        WebElement checkout = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".totalRow button")));
        checkout.click();

        // Select Country
        WebElement country = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[placeholder='Select Country']")));

        Actions actions = new Actions(driver);
        actions.sendKeys(country, "India").perform();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

        driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ta-results")));

        // Place Order
        WebElement placeOrder = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".action__submit")));

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", placeOrder);
        wait.until(ExpectedConditions.elementToBeClickable(placeOrder));
        js.executeScript("arguments[0].click();", placeOrder);

        // Confirmation
        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")));

        System.out.println("Order Status : " + message.getText());

        Assert.assertTrue(message.getText().equalsIgnoreCase("THANKYOU FOR THE ORDER."));

        driver.quit();
        
        WebDriver driver = new ChromeDriver();\
        driver.get("URL";
        driver.manage().timeout().implicitelywait(Duration.ofSeconds(10));
        driver.findElement(By.id("username")).sendKeys(("psdsdsd");
        driver.findElement(By.id("password")).sendKeys("assdd");
        
        
        
        
        }
}