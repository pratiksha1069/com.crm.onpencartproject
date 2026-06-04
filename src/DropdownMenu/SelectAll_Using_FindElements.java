package DropdownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectAll_Using_FindElements {

	private static final By By = null;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to ("file:///C:/Users/HP/Downloads/demo%20(2).html");
			Thread.sleep(2000);
			List<WebElement> ele = driver.findElements(By.xpath("//select[@id='multiple_cars']/option"));			
			for(WebElement all:ele) {
			all.click();
			Thread.sleep(1000);
			}
	}

	
}
