package DropdownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class getFirstOption_fromDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    ChromeDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("file:///C:/Users/HP/Downloads/demo%20(2).html");
    WebElement multiSelect = driver.findElement(By.id("multiple_cars"));
    Select sel = new Select(multiSelect);
    List<WebElement> options = sel.getOptions();
	int i =0;
	for(WebElement web : options) {
		sel.selectByIndex(i++);
	}
	 WebElement store = sel.getFirstSelectedOption();
	
     System.out.println(store.getText());
     System.out.println("hashcode :" +store.hashCode());
     System.out.println( sel.getAllSelectedOptions());
    System.out.println("wrapped ele:" +sel.getWrappedElement());
        driver.close();
     	
	}
}

