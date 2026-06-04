package automation_Testing;

import org.openqa.selenium.chrome.ChromeDriver;

public class Banking_App {

	public static void main(String[] args) {

        // Open the browser
        ChromeDriver driver = new ChromeDriver();

        // Maximize the browser
        driver.manage().window().maximize();

        // Enter into Demo Web Shop page
        driver.get("https://www.kotak.bank.in/en/home.html");

        // Close the browser
        driver.close();
    }

}
