import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverNavigationDemo {
    public static void main(String[] args) {
        // Set path to your chromedriver executable
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        WebDriver driver = new ChromeDriver();

        // Using driver.get()
        driver.get("https://www.example.com");
        System.out.println("Page title after driver.get(): " + driver.getTitle());

        // Using driver.navigate().to()
        driver.navigate().to("https://www.wikipedia.org");
        System.out.println("Page title after driver.navigate().to(): " + driver.getTitle());

        // Navigation example: back, forward, refresh
        driver.navigate().back();
        System.out.println("Back to: " + driver.getTitle());

        driver.navigate().forward();
        System.out.println("Forward to: " + driver.getTitle());

        driver.navigate().refresh();
        System.out.println("Refreshed: " + driver.getTitle());

        driver.quit();
    }
}