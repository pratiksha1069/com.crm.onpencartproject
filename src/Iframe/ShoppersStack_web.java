package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShoppersStack_web {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to ("https://shoppersstack.com/");
     	Thread.sleep(2000);
		driver.findElement(By.id("loginBtn")).click();
	}

}
