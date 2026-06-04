package ScreenShot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Utility_class.Screenshot_crtDynamicName;

public class FullPracticla_example {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
        String expected_url= "https://demowebshop.tricentis.com";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("pratiksha1414@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("pass123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(1000);
		String actual_url = driver.getCurrentUrl();
		if(expected_url.equals(actual_url)) {
			System.out.println("login is successfull and test case pass");
		}
		else {
			String fileName =Screenshot_crtDynamicName.dynamicNameWithDateAndTime("Login");
			Screenshot_crtDynamicName.takeWebpageScreenshot(driver, "C:\\Users\\HP\\pratiksha\\com.crm.m8\\src\\StoreScreenshot\\"+fileName+".png");
			driver.close();
			throw new Exception("login is unsuccessfull and test case is file");
			
		}
		driver.close();
		
	}

}
