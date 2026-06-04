package Utility_class;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Cross_Browser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String browser="chrome";
		if(browser.equals("chrome")) {
			ChromeDriver driver = new ChromeDriver();
		}
		else if(browser.equals("edge")) {
			EdgeDriver driver = new EdgeDriver();
		}
		else if(browser.equals("safari")) {
		SafariDriver driver = new SafariDriver();
	}

else {
		ChromeDriver driver = new ChromeDriver();
}
}
}
