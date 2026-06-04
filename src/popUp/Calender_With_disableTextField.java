package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_With_disableTextField {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demo.automationtesting.in/Datepicker.html");
	      driver.findElement(By.id("datepicker1")).click();
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//td[@date-month='3']/a[text()='1']")).click();
	      
	      
	      
	}

}
