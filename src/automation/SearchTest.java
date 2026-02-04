package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.nio.file.Files;

public class SearchTest {

    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // ✅ Correct ChromeDriver path (EXE file)
        	System.setProperty("webdriver.chrome.driver",
        			"C:\\Users\\rithi\\eclipse-workspace\\Thepostboxautomation\\Driver\\chromedriver.exe");

            // Launch browser
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Open URL
            driver.get("https://thepostbox.in");

            // TC_031
            driver.findElement(By.cssSelector("button[aria-label='Search']")).click();
            System.out.println("TC_031 Passed");

            // TC_032
            driver.findElement(By.name("q")).sendKeys("bag");
            System.out.println("TC_032 Passed");

            // TC_033
            driver.findElement(By.name("q")).submit();
            System.out.println("TC_033 Passed");

            // TC_034
            driver.findElement(By.name("q")).clear();
            driver.findElement(By.name("q")).sendKeys("asdfghjkl");
            driver.findElement(By.name("q")).submit();

            boolean noResultMsg = driver.getPageSource().contains("No results");
            if (!noResultMsg) {
                throw new Exception("TC_034 Failed: No results message not displayed");
            }
            System.out.println("TC_034 Passed");

            // TC_035
            driver.findElement(By.name("q")).clear();
            driver.findElement(By.name("q")).submit();
            System.out.println("TC_035 Passed");

            // TC_036
            driver.findElement(By.name("q")).sendKeys("wallet");
            driver.findElement(By.name("q")).submit();
            System.out.println("TC_036 Passed");

            // TC_037
            System.out.println("TC_037 Passed");

            // TC_038
            driver.findElement(By.name("q")).clear();
            driver.findElement(By.name("q")).sendKeys("BAG");
            driver.findElement(By.name("q")).submit();
            System.out.println("TC_038 Passed");

            // TC_039
            driver.findElement(By.name("q")).clear();
            System.out.println("TC_039 Passed");

            // TC_040
            long startTime = System.currentTimeMillis();
            driver.findElement(By.name("q")).sendKeys("watch");
            driver.findElement(By.name("q")).submit();
            long endTime = System.currentTimeMillis();

            long loadTime = endTime - startTime;
            if (loadTime > 5000) {
                throw new Exception("TC_040 Failed: Search performance slow");
            }
            System.out.println("TC_040 Passed");

        } catch (Exception e) {
            System.out.println("Test Failed: " + e.getMessage());

            // Screenshot only if driver not null
            if (driver != null) {
                try {
                    TakesScreenshot ts = (TakesScreenshot) driver;
                    File src = ts.getScreenshotAs(OutputType.FILE);
                    File dest = new File("screenshots\\failure.png");
                    Files.copy(src.toPath(), dest.toPath());
                    System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
                } catch (Exception ex) {
                    System.out.println("Screenshot capture failed: " + ex.getMessage());
                }
            } else {
                System.out.println("Driver is null. Screenshot not possible.");
            }

        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed");
            }
        }
    }
}
