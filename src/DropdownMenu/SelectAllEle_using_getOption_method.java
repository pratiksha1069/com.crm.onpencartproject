package DropdownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectAllEle_using_getOption_method {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to ("file:///C:/Users/HP/Downloads/demo%20(2).html");
		Thread.sleep(2000);
		WebElement multiSelect = driver.findElement(By.id("multiple_cars"));
		
		Select sel = new Select(multiSelect);
		List<WebElement> options = sel.getOptions();
		int i =0;
		for(WebElement web : options) {
			sel.selectByIndex(i++);
			Thread.sleep(1000);
		}
	}

}
