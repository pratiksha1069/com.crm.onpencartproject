package WebDriver_Methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_By_WebElement_findElements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		  WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to ("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			List<WebElement> poll = driver.findElements(By.xpath("//strong[text()='Community poll']"));
//			if(poll.size()>0) {
//				System.out.println("iam in dws homepage and test case is pass.");
//			}
//			else {
//				driver.close();
//				System.out.println("iam  not in dws homepage and test case is not pass.");
//			}
//			driver.close();
			
			
			
			if(!poll.isEmpty()) {
				System.out.println("iam in dws homepage and test case is pass.");
			}
			else {
				driver.close();
				System.out.println("iam  not in dws homepage and test case is not pass.");
			}
			driver.close();
	}

}
