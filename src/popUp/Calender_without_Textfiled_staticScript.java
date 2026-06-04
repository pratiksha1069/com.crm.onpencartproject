package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Calender_without_Textfiled_staticScript {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("disable-notifications");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("dvfarecal")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("fiv_2_28/04/2026")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("divRtnCal")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("img2Nex")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("img2Nex")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("img2Nex")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("fiv_3_26/08/2026")).click();
		

	}

}
