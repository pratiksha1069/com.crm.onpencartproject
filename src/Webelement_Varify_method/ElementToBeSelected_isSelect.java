package Webelement_Varify_method;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;

import Utility_class.Base;

public class ElementToBeSelected_isSelect extends Base {

	public static void main(String[] args) throws Exception {
		
		// TODO Auto-generated method stub
		preCondition();
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
	     if(excellent.isSelected()) {
	    	 System.out.println("test case is pass and excellent btn selected");
	    	
	     }
	     else {
	    	 postCondition();
	    	 throw new Exception("test case is not pass and excellent btn not selected");
	    	 
	     }
	     postCondition();
		}

	}


