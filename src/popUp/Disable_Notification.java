package popUp;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Disable_Notification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       ChromeOptions options = new ChromeOptions();
       options.addArguments("--disable-notifications");
       ChromeDriver driver = new ChromeDriver(options);
       driver.manage().window().maximize();
       driver.get("https://www.easemytrip.com/");
	}

}
