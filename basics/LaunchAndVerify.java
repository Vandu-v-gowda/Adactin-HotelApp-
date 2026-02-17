package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchAndVerify {
    public static void main(String[] args) {
        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        // Launch application
        driver.get("https://www.google.com");
        // Get title and URL
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        // Verify application launch
        if (title.contains("Google") && url.contains("google.com")) {
            System.out.println("Application launched successfully");
            System.out.println("Title: " + title);
            System.out.println("URL: " + url);
        } else {
            System.out.println("Application launch failed");
        }

        // Close browser
        driver.quit();
    }
}
