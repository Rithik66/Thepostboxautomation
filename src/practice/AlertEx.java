package practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertEx {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver",
	                "C:\\Users\\rithi\\eclipse-workspace\\Thepostboxautomation\\Driver\\chromedriver.exe");
		 
		
	        ChromeDriver driver = new ChromeDriver();
	        
//	        //1.Simple Alert Example
//	        driver.get("https://www.selenium.dev/documentation/webdriver/interactions/alerts/");
//	        driver.findElement(By.linkText("See an example alert")).click();
//	        
//	        Alert alert = driver.switchTo().alert();
//	        //Storethe alert text in a variable and verify it
//	        
//	        alert.getText();
//	        System.out.println();
//	        //press the OK button
//	        alert.accept();
	        
	        //2.confimation pop up
//	        driver.get("https://www.selenium.dev/documentation/webdriver/interactions/alerts/");
//	        driver.findElement(By.linkText("see a sample confirm")).click();
//	        
//	        Alert alert = driver.switchTo().alert();
//	        //Store the alert text in a variable and verify it
//	        
//	        String text = alert.getText();
//	        System.out.println(text);
//	        //press the ok button
//	        alert.dismiss();
	        
	        //3.prompt Alert Example
	        driver.get("https://www.selenium.dev/documentation/webdriver/interactions/alerts/");
	        driver.findElement(By.linkText("See a sample prompt")).click();
	        
	        Alert alert = driver.switchTo().alert();
	        //Store the alert text in a variable and verify it
	        
	        String text = alert.getText();
	        System.out.println(text);
	        
	        
	        alert.sendKeys("selenium");
	        alert.accept();
//	        
	        
	        //context click
//	        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
//	        driver.manage().window().maximize();
//	        //Right click the button to launch right the menu option
//	        Actions action = new Actions(driver);
//	        WebElement link = driver.findElement(By.cssSelector(".context-menu-one"));
//	        action.contextClick(link).perform();
//	        //click on edit link on the displayed menu option
//	        WebElement element = driver.findElement(By.cssSelector(".context-menu-icon-copy"));
//	        element.click();
//	        
	        
	        
	        }

}
