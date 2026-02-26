package Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement frameBtn = driver.findElement(By.id("courses-iframe"));
		
		driver.switchTo().frame(frameBtn);
		
		String text = driver.findElement(By.xpath("//a[contains(text(),'Courses')]")).getText();
		
		System.out.println(text);
		
		driver.switchTo().defaultContent();

	}

}
