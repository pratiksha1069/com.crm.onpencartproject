package Webelement_Varify_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Utility_class.Base;

public class ElementToBeEnable_isEnable extends Base{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
     preCondition();
     WebElement excellent = driver.findElement(By.id("pollanswers-1"));
     if(excellent.isEnabled()) {
    	 System.out.println("test case is pass and excellent btn enable");
    	 excellent.click();
    	 Thread.sleep(2000);
     }
     else {
    	 postCondition();
    	 throw new Exception("test case is not pass and excellent btn enable");
    	 
     }
     postCondition();
	}

}
