package DropdownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assign3_Verify_DDP_and_selectAllActionDropdown {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		String expected_url ="https://demowebshop.tricentis.com/digital-downloads";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/digital-downloads");
		Thread.sleep(1000);
	    String actual_url=driver.getCurrentUrl();
	    if(expected_url.equals(actual_url)) {
			System.out.println("i am in ddp home page");
			
			WebElement dropdown = driver.findElement(By.name("products-orderby"));
			Select sel = new Select(dropdown);
			List<WebElement> options = sel.getOptions();
			int i =0;
			for(WebElement web : options) {
				dropdown= driver.findElement(By.name("products-orderby"));//we create the new reference for object because
				                                                          //  select one option then page refresh so to select next option
				                                                          // we create new object for that single_select_dropdownmenu.
				sel= new Select(dropdown);
				sel.selectByIndex(i++);
				Thread.sleep(1000);
		}
	    }
	    
		else {
			driver.close();
			throw new Exception("i am  not in ddp home page");
		}	
	    
	    driver.close();
}
}
