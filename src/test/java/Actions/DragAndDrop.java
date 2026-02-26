package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");

		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement dragBtn = driver.findElement(By.xpath("//div[contains(@id,'draggable')]"));
		
		WebElement dropBtn = driver.findElement(By.xpath("//div[contains(@id,'droppable')]"));
		
		Actions ac = new Actions(driver);
		
		ac.dragAndDrop(dragBtn,dropBtn).perform();
		
		
		driver.quit();

	}

}
