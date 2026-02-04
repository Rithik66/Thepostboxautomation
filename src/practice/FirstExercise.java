package practice;

import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstExercise {

	public static void main(String[] args) throws InterruptedException {
		// step 1: system config
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rithi\\eclipse-workspace\\Thepostboxautomation\\Driver\\chromedriver.exe");
		
		// step 2: webdriver creation
		
		ChromeDriver driver = new ChromeDriver();
		
		//1.get - It is used to navigate to an appliction 
         driver.get("https://www.facebook.com/");
//		Thread.sleep(5000);
//		driver.close();
         
         //2.get title
//       String myPagetitle = driver.getTitle();
//       System.out.println("The Title Of the webpage is : "+myPagetitle);
//       
       
       //getwindowHandle - to capture the window id of a webpage
//       String windowHandle = driver.getWindowHandle();
//       System.out.println("The ID (handle) of the window is : "+windowHandle);
         
         // Navigate to url
//         driver.get("https://www.selenium.dev/selenium/web/window_switching_tests/page_with_frame.html");
         
         //click on the link to open a new window
//         driver.findElement(By.linkText("open new window")).click();
         
         //fetch handles of all windows, there will be two, [0]- default , [1] - new window
//         Set<String> windowHandles2 = driver.getWindowHandles();
//         int i =0;
//         for (String num : windowHandles2) {
//        	 i++;
//        	 System.out.println("window number "+i+"ID is "+num);
//         }
         //close the current page where the driver control is present
//         driver.close();
//           driver.quit();
         //getCurrentUrl - to capture the url of the webpage.
//         String currentUrl = driver.getCurrentUrl();
//         System.out.println("The url of the page is : "+currentUrl);
         
         //getPageSource - to capture the source code (HTML)
//         String PageSource = driver.getPageSource();
//         System.out.println(PageSource);
         
//         driver.manage().window().maximize();
         
         //Navigate URL
         driver.get("https://www.instagram.com/");//1st
         Thread.sleep(3000);
         
         driver.navigate().to("https://www.facebook.com/");//2nd
         Thread.sleep(3000);
         
         //Navigate methods
         Navigation nav = driver.navigate();
         nav.back();// Navigate back to Insta
         
         nav.forward(); // navigate to facebook
         Thread.sleep(3000);
         
         nav.refresh();

	}

}
