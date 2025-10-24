package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Main {
    public static void main(String[] args) throws InterruptedException {
       // WebDriverManager.edgedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Open Flipkart
        driver.get("https://www.flipkart.com/");
        Thread.sleep(2000);

        // Close the login popup if visible
        try {
            WebElement flipkartCloseBtn = driver.findElement(By.className("_30XB5F"));
            flipkartCloseBtn.click();
        } catch (Exception e) {
            System.out.println("Login popup not found or already closed.");
        }

        // Search for "iMac"
        WebElement searchBar = driver.findElement(By.name("q"));
        searchBar.sendKeys("iMac");

        WebElement searchButton = driver.findElement(By.className("_2iLD__"));
        searchButton.click();

        // Wait for search results to load
        Thread.sleep(3000);

        // Click on the first iMac product link (adjust text if needed)
        try {
            WebElement productLink = driver.findElement(By.xpath("//div[contains(text(),'iMac')]"));
            productLink.click();
        } catch (Exception e) {
            System.out.println("iMac product not found.");
        }

    }
}

