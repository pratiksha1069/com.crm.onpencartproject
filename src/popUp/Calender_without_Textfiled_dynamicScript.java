package popUp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Calender_without_Textfiled_dynamicScript {

	public static void main(String[] args) throws InterruptedException {
		
      //logic of today and afterDate
		LocalDate date = LocalDate.now();
		LocalDate afterDate = date.plusDays(120);
		//create formate
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String todayDate = date.format(formatter);
		String plusDate = afterDate.format(formatter);
		//script
		ChromeOptions options = new ChromeOptions();
		options.addArguments("disable-notifications");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("dvfarecal")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[contains(@id,'"+todayDate+"')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("divRtnCal")).click();
		for(;;) {
			 List<WebElement> returnDate = driver.findElements(By.xpath("//li[contains(@id,'"+plusDate+"')]"));
			if(returnDate.isEmpty()) {
				driver.findElement(By.id("img2Nex")).click();
				
			}
			else {
				returnDate.get(0).click();
				break;
			}
			Thread.sleep(1000);
			
		}
		Thread.sleep(2000);
		driver.close();
		
		
		}

}
