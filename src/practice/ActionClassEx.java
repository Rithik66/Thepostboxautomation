package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClassEx {

	public static void main(String[] args) throws InterruptedException {
		 System.setProperty("webdriver.chrome.driver",
	                "C:\\Users\\rithi\\eclipse-workspace\\Thepostboxautomation\\Driver\\chromedriver.exe");
		 
	        ChromeDriver driver = new ChromeDriver();
	        
//	        driver.get("https://www.browserstack.com/");
//	        Actions action = new Actions(driver);
//	        WebElement element = driver.findElement(By.xpath("//a[text()='Get started free']"));
//	        Thread.sleep(2000);
//	        // click action performing through action class
//	        action.moveToElement(element).click().perform();
	        
	        //2.Mouse Hover
//	        JavascriptExecutor js = ((JavascriptExecutor)driver);
//	        js.executeScript("scroll(0,600)");
//	        Thread.sleep(3000);
//	        
//	        WebElement appTest = driver.findElement(By.xpath("//h4[text()='App Testing']"));
//	        Actions ac = new Actions(driver);
//	        ac.moveToElement(appTest).perform();
	        
	        //3.perform double click
//	        driver.get("https://www.facebook.com/");
//	        WebElement email = driver.findElement(By.id("email"));
//	        email.sendKeys("Rithik");
//	        Actions action = new Actions(driver);
//	        action.doubleClick(email).perform();
	        
	     // 4. Drag and Drop
//	        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
//
//	        // to handle frame
//	        WebElement iframe = driver.findElement(By.xpath("//iframe[@class='demo-frame lazyloaded']"));
//	        driver.switchTo().frame(iframe);
//
//	        // Identifying images //source
//	        WebElement image1 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
//	        WebElement image2 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
//	        WebElement image3 = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
//	        WebElement image4 = driver.findElement(By.xpath("//img[@alt='On top of Kozi kopka']"));
//
//	        // Identify trash //target
//	        WebElement trashBox = driver.findElement(By.id("trash"));
//
//	        // To perform Drag and Drop
//	        Actions action = new Actions(driver);
//
//	        // Drag images Drop it in trashBox
//	        action.dragAndDrop(image1, trashBox).perform();
//	        Thread.sleep(2000);
//	        // action.dragAndDrop(image2, trashBox).perform();
//	        action.dragAndDropBy(image2, 400, 0).perform();
//	        Thread.sleep(2000);
//
//	        action.dragAndDrop(image3, trashBox).perform();
//	        action.clickAndHold(image3).moveToElement(trashBox).release().perform();
//	        Thread.sleep(2000);
//
//	        action.dragAndDrop(image4, trashBox).perform();
//	        Thread.sleep(5000); // 5secs
	        
	        
	     // 5. Context Click
//	        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
//	        driver.manage().window().maximize();
//
//	        // Right click the button to launch right click menu options
//	        Actions action = new Actions(driver);
//	        WebElement link = driver.findElement(By.cssSelector(".context-menu-one"));
//	        action.contextClick(link).perform();
//
//	        // Click on Edit link on the displayed menu options
//	        WebElement element = driver.findElement(By.cssSelector(".context-menu-icon-copy"));
//	        element.click();
	        
	       

}

}
