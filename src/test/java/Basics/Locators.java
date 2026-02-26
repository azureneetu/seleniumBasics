package Basics;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Locators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	//	WebElement radioBtn3 = driver.findElement(By.xpath("//input[contains(@value,'radio3')]"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement radioBtn3 =wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@value,'radio3')]")));
		
		radioBtn3.click();
		
		System.out.println(radioBtn3.isSelected());

		driver.quit();

	}

}
