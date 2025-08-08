import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.LocalTime;

public class OrderFlowTest {
    public static void main(String[] args) {
        // Only run test between 6PM - 7PM
        LocalTime now = LocalTime.now();
        LocalTime start = LocalTime.of(18, 0);
        LocalTime end = LocalTime.of(19, 0);

        if (now.isBefore(start) || now.isAfter(end)) {
            System.out.println("Test can only run between 6 PM and 7 PM.");
            return;
        }

        // Set path to chromedriver
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        WebDriver driver = new ChromeDriver();
        try {
            // 1. Search for a product
            driver.get("https://your-ecommerce-site.com");
            WebElement searchBox = driver.findElement(By.id("search-box"));
            searchBox.sendKeys("Laptop");
            driver.findElement(By.id("search-button")).click();

            // 2. Add product to cart
            driver.findElement(By.cssSelector(".add-to-cart")).click();

            // 3. Go to cart and check price > 500
            driver.findElement(By.id("cart-link")).click();
            String priceText = driver.findElement(By.className("cart-total")).getText();
            double amount = Double.parseDouble(priceText.replaceAll("[^\\d.]", ""));
            if (amount <= 500) {
                System.out.println("Test failed: Amount is less than Rs 500.");
                return;
            }

            // 4. Proceed to payment
            driver.findElement(By.id("checkout-button")).click();
            driver.findElement(By.id("payment-method")).click(); // select payment
            driver.findElement(By.id("pay-now")).click();

            // 5. Confirm order
            WebElement confirmation = driver.findElement(By.id("order-confirmation"));
            if (confirmation.isDisplayed()) {
                System.out.println("Order confirmed!");
            } else {
                System.out.println("Order confirmation failed.");
            }
        } finally {
            driver.quit();
        }
    }
}