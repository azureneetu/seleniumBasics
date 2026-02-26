package Basics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement mouseHoverBtn = driver.findElement(By.id("mousehover"));
	
		Actions ac = new Actions(driver);
		
		ac.moveToElement(mouseHoverBtn).perform();
		
		List<WebElement> dropDownList = driver.findElements(By.cssSelector("div.mouse-hover a"));
		
		for(WebElement drop : dropDownList) {
			String text = drop.getText();
			System.out.println(text);
			if(text.contains("Reload")) {
				drop.click();
			}
		}
		
		driver.close();

	}

}
