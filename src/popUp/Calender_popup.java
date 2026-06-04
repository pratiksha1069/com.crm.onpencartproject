package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_popup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://demo.automationtesting.in/Datepicker.html");
	      driver.findElement(By.id("datepicker2")).sendKeys("04/14/2026");
	      
	}

}
