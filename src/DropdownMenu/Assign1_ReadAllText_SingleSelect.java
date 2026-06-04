package DropdownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assign1_ReadAllText_SingleSelect {   ///print on consol

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/HP/Downloads/demo%20(2).html");
		 List<WebElement> single = driver.findElements(By.xpath("//select[@id='standard_cars']/option"));
//		Select sel = new Select(single);
		for(WebElement web : single) {
			System.out.println(web.getText());
			Thread.sleep(1000);
		}	
		driver.close();
	}

}
