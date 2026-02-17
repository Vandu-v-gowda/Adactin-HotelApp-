package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
import java.time.Duration;

public class ParaBankLinksCount {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        System.out.println("ParaBank Title: " + driver.getTitle());
        
        // BASIC LOCATOR: By.tagName("a") - counts ALL links
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("🔗 TOTAL LINKS (By.tagName('a')): " + allLinks.size());
        
        // BASIC LOCATOR: Specific link by linkText
        List<WebElement> logInLinks = driver.findElements(By.linkText("Log In"));
        System.out.println("🔗 'Log In' links (By.linkText): " + logInLinks.size());
        
        // BASIC LOCATOR: Links by partialLinkText
        List<WebElement> registerLinks = driver.findElements(By.partialLinkText("Register"));
        System.out.println("🔗 'Register' links (By.LinkText): " + registerLinks.size());
        List<WebElement> ForgotLinks= driver.findElements(By.partialLinkText("forgot"));
        System.out.println("🔗 'Forgot' links (By.partialLinkText): " + ForgotLinks.size());
        // Print all links
        System.out.println("\n📋 ALL LINKS:");
        for (int i = 0; i < allLinks.size(); i++) {
            System.out.println((i+1) + ". " + allLinks.get(i).getText());
        }
        
        
    }
}

