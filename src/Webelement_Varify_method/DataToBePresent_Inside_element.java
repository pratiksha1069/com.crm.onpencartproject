package Webelement_Varify_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Utility_class.Base;

public class DataToBePresent_Inside_element extends Base {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		 String expected_text = "computer";
		preCondition();
		 WebElement search = driver.findElement(By.id("small-searchterms"));
		search.sendKeys(expected_text);
        String actual_text = search.getAttribute("value");	
        if(expected_text.equals(actual_text)) {
        	System.out.println("test case is pass and data adding in text field");
        }
        else {
        	postCondition();
        	throw new Exception("test case is not pass and data is not adding in text field");
        }
        postCondition();
	}

}
