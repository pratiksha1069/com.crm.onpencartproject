package Webelement_Varify_method;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Utility_class.Base;
import Utility_class.Screenshot_crtDynamicName;

public class DWSdemo_verify_ElementToBePresent extends Base{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		preCondition();
		driver.findElement(By.partialLinkText("Digital downloads")).click();
//		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.className("ico-cart")).click();
		Thread.sleep(2000);
		List<WebElement> album3rd = driver.findElements(By.xpath("//a[text()='3rd Album']"));
		
		//element to be present
		
		if(album3rd.size()>0) {
			System.out.println("Test case is pass and product is present");
		}
		else {
			String filename=Screenshot_crtDynamicName.dynamicNameWithDateAndTime("album3rd");
			Screenshot_crtDynamicName.takeWebpageScreenshot(driver,"C:\\Users\\HP\\pratiksha\\com.crm.m8\\src\\StoreScreenshot\\"+filename+".png");
			driver.close();
			throw new Exception("Test case is not pass and product is present");
			
		}
		postCondition();

	}

}
