package practice;
import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class Exercise {

	
	
	    public static void main(String[] args) throws Exception {

	        // Step 1: Set ChromeDriver path
	        System.setProperty("webdriver.chrome.driver",
	                "C:\\Users\\rithi\\eclipse-workspace\\Thepostboxautomation\\Driver\\chromedriver.exe");

	        // Step 2: Launch browser
	        ChromeDriver driver = new ChromeDriver();
	        driver.get("https://www.facebook.com/");
//	        Thread.sleep(2000);

	        // Step 3: Get text of Login button and Signup link
	        String loginText = driver.findElement(By.name("login")).getText();
	        String signupText = driver.findElement(By.linkText("Create new account")).getText();

	        System.out.println("Login Button Text: " + loginText);
	        System.out.println("Signup Link Text: " + signupText);

	        // Step 4: Compare texts
	        if (!loginText.equals(signupText)) {
	            // If NOT equal → take screenshot
	            File tempFile = driver.getScreenshotAs(OutputType.FILE);
	            File destFile = new File("./Screenshot/LoginSignupNotEqual.png");
	            FileHandler.copy(tempFile, destFile);
	            System.out.println("Text not equal — Screenshot taken.");
	        } else {
	            // If equal → perform login
	            driver.findElement(By.id("email")).sendKeys("your_email_here");
	            driver.findElement(By.id("pass")).sendKeys("your_password_here");
	            driver.findElement(By.name("login")).click();
	            System.out.println("Text equal — Logged in successfully.");
	        }

	        driver.close();
	    }
	}



