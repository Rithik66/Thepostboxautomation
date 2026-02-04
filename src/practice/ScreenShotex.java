package practice;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotex {

    public static void main(String[] args) throws InterruptedException, IOException {

        // Step 1: System config
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\rithi\\eclipse-workspace\\Thepostboxautomation\\Driver\\chromedriver.exe");

        // Step 2: WebDriver creation
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        Thread.sleep(2000);

        // Step 3: Take screenshot of login button
        File tempfile = driver.findElement(By.name("login"))
                              .getScreenshotAs(OutputType.FILE);

        // Step 4: Naming the screenshot
        String fileName = "TC002.png";

        // Step 5: Define destination folder
        File sourcefolder = new File("./Screenshot/" + fileName);

        // Step 6: Copy file
        FileHandler.copy(tempfile, sourcefolder);

        driver.close();
    }
}
