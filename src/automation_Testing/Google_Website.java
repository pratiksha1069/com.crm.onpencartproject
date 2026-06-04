package automation_Testing;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google_Website {

	public static void main(String[] args) {
		// open browser
		ChromeDriver driver = new ChromeDriver();
		// Maximize 
		driver.manage().window().maximize();
		// open website
		driver.get("https://www.google.com/");
		// close the browser
		driver.close();

	}

}
