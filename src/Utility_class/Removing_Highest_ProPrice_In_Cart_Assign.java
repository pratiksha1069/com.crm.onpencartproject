package Utility_class;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Removing_Highest_ProPrice_In_Cart_Assign extends Base{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		preCondition();
		Thread.sleep(2000);
		login();
		driver.findElement(By.linkText("Digital downloads")).click();
		List<WebElement> cart = driver.findElements(By.xpath("//input[@value='Add to cart']"));
		for(WebElement web : cart) {
			web.click();
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
		
		}
	}
}


	


