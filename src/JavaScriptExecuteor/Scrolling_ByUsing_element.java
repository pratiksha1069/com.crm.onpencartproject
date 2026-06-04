package JavaScriptExecuteor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling_ByUsing_element {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to ("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		WebElement dropbtn = driver.findElement(By.className("dropbtn"));
//		driver.executeScript("arguments[0].scrollIntoView(true);",dropbtn);
		driver.executeScript("arguments[0].scrollIntoView(false);",dropbtn);
	}

}
