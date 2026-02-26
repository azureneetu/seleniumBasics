package Basics;

import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement dropDownBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("dropdown-class-example")));
		
		dropDownBtn.click();
		
		Select sc = new Select(dropDownBtn);
		
		List<WebElement> dropList = sc.getOptions();
		
		Set<String> countrySet = new LinkedHashSet<>();
		
		for(WebElement country : dropList) {
			
			System.out.println(country.getText());
		}
		
		for(WebElement country : dropList) {
			
			String text = country.getText();
			
			countrySet.add(text);
		}
		
		if(dropList.size() == countrySet.size()) {
			System.out.println("Duplicate is not found");
		}
		
		else {
			System.out.println("Duplicate is found");
		}
		
		System.out.println(countrySet);
		
		sc.selectByValue("option1");
		
		driver.quit();
		
		

	}

}
