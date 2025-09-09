package firefox1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Browseropen{
	public static void main(String[] args) throws InterruptedException {
		
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.com");
	driver.getTitle();
	Thread.sleep(3000);
	driver.quit();
	
}
}
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class Browseropen {
//    public static void main(String[] args) throws InterruptedException {
//        // Setup ChromeDriver
//        WebDriverManager.chromedriver().setup();
//
//        // Initialize WebDriver
//        WebDriver driver = new ChromeDriver();
//
//        // Open a website
//        driver.get("https://www.google.com");
//        Thread.sleep(30000);
//
//        // Print page title
//        System.out.println("Title: " + driver.getTitle());
//
//        // Close browser
//        driver.quit();
//    }
//}
//
//	


