package ScreenShot;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import Utility_class.Screenshot_crtDynamicName;

public class Assign_dws_Simple_Comp_AddProduct_Succes {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
			
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Actions act=new Actions(driver);
		act.scrollByAmount(0,1000);
		
	    WebElement computer = driver.findElement(By.xpath("//img[@alt='Picture of Simple Computer']"));
	    String expected_name="Simple Compute";
	    computer.click();
		driver.findElement(By.xpath("//label[text()='Slow ']")).click();
		driver.findElement(By.id("product_attribute_75_6_32_99")).click();
		driver.findElement(By.id("product_attribute_75_3_33_103")).click();
		act.scrollByAmount(0,500);
		driver.findElement(By.id("product_attribute_75_8_35_107")).click();
		
		driver.findElement(By.id("add-to-cart-button-75")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.xpath("//li[@id='topcartlink']/a")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement ele = driver.findElement(By.className("product-name"));
		
		String actual_name=ele.getText();
		
		if(actual_name.equals(expected_name)) {
			
			System.out.println(" Product successfully added to cart");
		}
		else {
			String filename=Screenshot_crtDynamicName.dynamicNameWithDateAndTime("simplecomputer");
			Screenshot_crtDynamicName.takeWebpageScreenshot(driver,"C:\\Users\\HP\\pratiksha\\com.crm.m8\\src\\StoreScreenshot\\"+filename+".png");
			driver.close();
			throw new Exception("add to shopping cart is unsuccesfully and Testcase is fail");
		}
		
			
		}
		

	}


