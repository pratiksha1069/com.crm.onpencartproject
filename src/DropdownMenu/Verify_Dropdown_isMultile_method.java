package DropdownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Verify_Dropdown_isMultile_method {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to ("file:///C:/Users/HP/Downloads/demo%20(2).html");
		Thread.sleep(2000);
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		Select sel = new Select(singleSelect);
		sel.selectByVisibleText("Toyota");
		
		if(sel.isMultiple()) {
			sel.deselectByVisibleText("Toyota");
			System.out.println("Deselect is perform");
		}
		else {
			System.out.println("Deselect is not perform");
			System.out.println("because dropdown menu is singleSelect");
		}
		Thread.sleep(2000);
		driver.close();
	}

}
