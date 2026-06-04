package WebDriver_Methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_By_Title {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		 String expected_title= "Demo Web Shop ";
		   WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to ("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			String actual_title= driver.getTitle();
			System.out.println(actual_title);
			if(expected_title.equals(actual_title)) {
				System.out.println("i am in dws page");
			}
			else {
				driver.close();
				throw new Exception("i am  not in dws page");
			}
			driver.close();

	}

}
