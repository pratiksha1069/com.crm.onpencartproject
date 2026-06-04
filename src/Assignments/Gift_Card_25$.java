//package Assignments;
//import org.openqa.selenium.By;
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//
//public class Gift_Card_25$ {
//
//	public static void main(String[] args) throws InterruptedException {
//		// TODO Auto-generated method stub
//		ChromeDriver driver = new ChromeDriver();
//
//		driver.manage().window().maximize();
//
//		driver.navigate().to("https://demowebshop.tricentis.com/");
//
//		WebElement login_click = driver.findElement(By.className("ico-login"));
//		login_click.click();
//
//		WebElement username = driver.findElement(By.id("Email"));
//		username.sendKeys("asflk@gmail.com");
//
//		WebElement pwd = driver.findElement(By.id("Password"));
//		pwd.sendKeys("Abcd@1234");
//
//		WebElement tick = driver.findElement(By.id("RememberMe"));
//		tick.click();
//
//		WebElement login = driver.findElement(By.cssSelector(".button-1.login-button"));
//		login.click();
//		// Add a product
//
//		WebElement addGift = driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button"));
//		addGift.click();
//
//		Thread.sleep(2000);
//
//		WebElement recipient_name = driver.findElement(By.cssSelector(".recipient-name"));
//		recipient_name.sendKeys("pratiksha");
//
//		Thread.sleep(2000);
//
//		WebElement recipient_email = driver.findElement(By.cssSelector(".recipient-email"));
//		recipient_email.sendKeys("pratiksha@gmail.com");
//		Thread.sleep(2000);
//
////		WebElement your_name = driver.findElement(By.id("sender-name"));
////		your_name.sendKeys("pratiksha");
//
//		Thread.sleep(2000);
//
////		WebElement youe_email = driver.findElement(By.id("sender-email"));
////		youe_email.sendKeys("pratiksha@gmail.com");
//
//		WebElement message = driver.findElement(By.className("message"));
//		message.sendKeys("This is dummy message");
//
//		Thread.sleep(2000);
//
//		WebElement qty = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
//		qty.sendKeys(Keys.CONTROL+ "a");
//		qty.sendKeys(Keys.DELETE);
//		qty.sendKeys("2");
//		
//		Thread.sleep(2000);
//
//		// add-to-cart-button-2
//
//		WebElement Add_button = driver.findElement(By.id("add-to-cart-button-2"));
//		Add_button.click();
//
//		
//		WebElement link3 = driver.findElement(By.className("ico-cart"));
//    	link3.click();
//		
//		WebElement gift_tick = driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/form/table/tbody/tr/td[1]/input"));
//		gift_tick.click();
//		
//		WebElement update_button = driver.findElement(By.cssSelector(".button-2.update-cart-button"));
//		update_button.click();
//		
//
//		
//		WebElement logout = driver.findElement(By.className("ico-logout"));
//		logout.click();
//
//		Thread.sleep(2000);
//
//		driver.close();
//	}
//
//
//
//
//
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        
//        driver.findElement(By.linkText("Message:")).sendKeys("hello");
//        driver.findElement(By.id("add-to-cart-button-2")).click();
////        Thread.sleep(2000);
//       // driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
//        
//        
//        
// //       driver.close();
//
//	}
//
//}
