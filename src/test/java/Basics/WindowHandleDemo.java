package Basics;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowHandleDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String parentWindowHandle = driver.getWindowHandle();
		
		System.out.println("Parent Window Handle ="+parentWindowHandle);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement openWindowBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@id,'openwindow')]")));
		
		openWindowBtn.click();
		
		Set<String> windowHandles = driver.getWindowHandles();
		
		for(String handle : windowHandles) {
			
			if(!handle.equals(parentWindowHandle)) {
				driver.switchTo().window(handle);
				
				System.out.println("Child Window handle ="+handle);
			}
		}
		
		driver.switchTo().window(parentWindowHandle);
		
		driver.quit();

	}

}
