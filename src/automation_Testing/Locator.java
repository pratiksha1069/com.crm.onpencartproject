package automation_Testing;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
       ChromeDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       //enter into flipcard page
       driver.navigate().to("https://demowebshop.tricentis.com/");
       Thread.sleep(2000);
       //find the element
//       WebElement searchField = driver.findElement(By.tagName("input"));
       //perform the action
//       searchField.sendKeys("laptop");
       
//      WebElement  searchButton = driver.findElement(By.className("button-1"));
     
 //     driver.findElement(By.name("q")).sendKeys("chocolate");
       
//       driver.findElement(By.id("small-searchterms")).sendKeys("Unique");
       
//       driver.findElement(By.linkText("Register")).click();
       
//       driver.findElement(By.partialLinkText("Shopping ")).click();
       
       
//       driver.findElement(By.id("small-searchterms")).sendKeys("lipstick");
//       Thread.sleep(2000);
//       driver.findElement(By.cssSelector("input[value='Search']")).click();
       
       //without syntax of cssSelector (id-># , className-> . (space replace with .))
       
//         driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("lipstick");
//         driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
//         Thread.sleep(2000);
         
       
        WebElement register = driver.findElement(By.className("ico-register"));
        String reg = register.getText();
        System.out.println(reg);
        Thread.sleep(2000);
         
//       searchButton.click();       
//       Thread.sleep(2000);
//       WebElement login = driver.findElement(By.className("v1zwn27"));
//       login.click();
         driver.close();
       
	}

}
