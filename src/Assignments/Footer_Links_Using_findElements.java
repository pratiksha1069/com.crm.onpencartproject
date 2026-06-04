package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Footer_Links_Using_findElements {



	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");

		
		
		List<WebElement> footer = driver.findElements(By.xpath("//div[@class='column follow-us']//ul/li/a"));

			int size = footer.size();

			for (int i = 0; i < size; i++) {

			    footer = driver.findElements(By.xpath("//div[@class='column follow-us']//ul/li/a"));

			    String link = footer.get(i).getAttribute("href"); // get URL

			    driver.navigate().to(link);   // open link
			    Thread.sleep(1000);

			    driver.navigate().back();     // come back
			    Thread.sleep(1000);
			}
		 }
	}


