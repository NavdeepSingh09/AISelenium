package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.Login;
import prompts.AITestEnhancer;
import prompts.SmartElementLocator;


import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import static pages.Login.completeLogin;

/**
 * @author: Navdeep
 * Date: 2025-10-11
 * Time: 6:21 a.m.
 */

public class FixedSmartTest {
    static WebDriver driver;
    public static void main(String[] args) throws IOException, InterruptedException {
        testWithFixedLocatorParser();
    }


    public static void testWithFixedLocatorParser() throws IOException {
        System.setProperty("webdriver.chrome.driver", chromePath());
        driver = new ChromeDriver();
        //WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(5000, TimeUnit.MILLISECONDS);
        driver.get("https://www.saucedemo.com/");
        completeLogin(driver);
        driver.quit();
    }
    public static String chromePath() throws IOException {
        InputStream input = new FileInputStream("src/main/resources/CommonProperties.properties");
        Properties prop = new Properties();
        prop.load(input);
        return prop.getProperty("chrome.driver.path");
    }
}

