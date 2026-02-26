package Table;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class StaticWebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List<WebElement> noOfRows = driver.findElements(By.xpath("//table[@name='courses']/tbody/tr"));
		
		
		for(WebElement row : noOfRows) {
			
			List<WebElement> Cells = row.findElements(By.xpath("//table[@name='courses']//tr//td"));
				
				for(WebElement eachCell : Cells) {
					
					System.out.println(eachCell.getText());
				
				
				
			}
		}
		
		System.out.println("Rows ="+noOfRows.size());
		
		List<WebElement> noOfColumns = driver.findElements(By.xpath("//table[@name='courses']//tr//th"));
		
		System.out.println("Columns ="+noOfColumns.size());
		
		
		
		driver.quit();

	}

}
