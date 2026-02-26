package Basics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		List<WebElement> checkBoxList = driver.findElements(By.xpath("//input[starts-with(@id,'checkBoxOption')]"));

		for (WebElement checkBox : checkBoxList) {

			checkBox.click();
		}

		for (WebElement checkBox : checkBoxList) {

			System.out.println(checkBox.isSelected());
		}
		
		driver.quit();

	}

}
