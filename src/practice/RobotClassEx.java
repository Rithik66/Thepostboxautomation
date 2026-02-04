package practice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClassEx {

	public static void main(String[] args) throws InterruptedException, AWTException {
		 System.setProperty("webdriver.chrome.driver",
	                "C:\\Users\\rithi\\eclipse-workspace\\Thepostboxautomation\\Driver\\chromedriver.exe");
		 
		 ChromeDriver driver = new ChromeDriver();
		 
		// Ctrl + C and Ctrl + V using Robot class
		 driver.get("https://www.facebook.com/");

		 WebElement email = driver.findElement(By.id("email"));
		 email.sendKeys("Rithik");

		 Actions actions = new Actions(driver);
		 actions.doubleClick(email).perform();

		 Robot r = new Robot();

		 r.keyPress(KeyEvent.VK_CONTROL);
		 r.keyPress(KeyEvent.VK_C);
		 r.keyRelease(KeyEvent.VK_CONTROL);
		 r.keyRelease(KeyEvent.VK_C);

		 Thread.sleep(1000);

		 r.keyPress(KeyEvent.VK_TAB);
		 r.keyRelease(KeyEvent.VK_TAB);

		 r.keyPress(KeyEvent.VK_CONTROL);
		 r.keyPress(KeyEvent.VK_V);
		 r.keyRelease(KeyEvent.VK_CONTROL);
		 r.keyRelease(KeyEvent.VK_V);

	}

}
