package WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_By_WebElement_findElement {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
	
		   WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to ("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			try {
				driver.findElement(By.xpath("//strong[text()='Community poll']"));
				System.out.println("i am in dws page");	
			}
			catch(Exception e) {
				driver.close();
				throw new Exception("test case is fail and i not in dws page");
			}
							
			driver.close();
	}

}
