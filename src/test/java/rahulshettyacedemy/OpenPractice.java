package rahulshettyacedemy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OpenPractice {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/?utm_source=chatgpt.com");
		String title = driver.getTitle();
		System.out.println(title);
		System.out.println("CurrentURL is :" + driver.getCurrentUrl());
		driver.findElement(By.id("name")).sendKeys("Prashant");
		driver.findElement(By.id("email")).sendKeys("prashantkande22@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9503913694");
		driver.findElement(By.xpath("//textarea[contains(@id,'textarea')]")).sendKeys("Samangoan road nashik road ");
		driver.findElement(By.id("male")).click();
		driver.findElement(By.xpath("//input[contains(@id,'female')]")).click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// WebDriverWait wait = new WebDriverWait(driver,)

		// { "friday", "saturday", "sunday"};

		String[] days = { "friday", "saturday", "sunday" };

		for (String day : days) {
			driver.findElement(By.id(day)).click();

		}
		
		WebElement element =driver.findElement(By.id("country"));
		
		Select select = new Select(element);
		
		select.selectByVisibleText("canada");
		
		
		//element.click();
		//driver.quit();

	}

}
