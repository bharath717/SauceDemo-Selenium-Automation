package com.sdet.practice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginTest {
    public static void main(String[] args) {
        // 1. Setup Chrome with options to prevent crashes
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        
        WebDriver driver = new ChromeDriver(options);

        try {
            // 2. Go to the website
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // 3. Login steps
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // 4. Verification
            Thread.sleep(2000); // Small pause to let page load
            if (driver.getCurrentUrl().contains("inventory.html")) {
                System.out.println("✅ SUCCESS: Logged in to SauceDemo!");
            } else {
                System.out.println("❌ FAILED: Login did not work.");
            }

        } catch (Exception e) {
            System.out.println("⚠️ ERROR OCCURRED: " + e.getMessage());
        } finally {
            try { Thread.sleep(3000); } catch (Exception e) {}
            driver.quit();
        }
    }
}
