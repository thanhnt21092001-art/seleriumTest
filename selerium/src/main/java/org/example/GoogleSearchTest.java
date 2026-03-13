package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchTest {
    public void search() {

        // setup chromedriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        try {

            // mở google
            driver.get("https://www.google.com");

            // tìm ô search
            WebElement searchBox = driver.findElement(By.name("q"));

            // nhập từ khóa
            searchBox.sendKeys("Selenium Java");

            searchBox.submit();

            Thread.sleep(3000);

            // in tiêu đề
            System.out.println("Page title: " + driver.getTitle());

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();

        }

    }
}
