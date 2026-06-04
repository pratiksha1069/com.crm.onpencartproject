package Webelement_Varify_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ElementToBeDisplayed_isDisplayed {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/shop/men");
		Thread.sleep(2000);
		WebElement gen = driver.findElement(By.xpath("//a[@data-group='genz']"));
		Actions act = new Actions(driver);
		act.moveToElement(gen).perform();
		//WebElement tshirt = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@data-reactid='874' and text()='T-shirts Under 299']")));
		Thread.sleep(2000);
		WebElement tshirt = driver.findElement(By.xpath("//a[@data-reactid='874']"));
		
		if(tshirt.isDisplayed()) {
			System.out.println("test case is not pass");
		}
		else {
			driver.close();
			throw new Exception("test case is not pass");
		}
		driver.close();
	}

}
