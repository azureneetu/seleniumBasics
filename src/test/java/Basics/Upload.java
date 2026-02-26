package Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Upload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/upload-download");

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	
		WebElement uploadBtn = driver.findElement(By.id("uploadFile"));
		
		uploadBtn.sendKeys("C:\\Users\\NeetuJayapalan\\Desktop\\NCPL_Study Materials\\GitCommands.txt");
		
		driver.quit();

	}

}
