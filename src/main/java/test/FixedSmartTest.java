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

/**
 * @author: Navdeep
 * Date: 2025-10-11
 * Time: 6:21 a.m.
 */

public class FixedSmartTest {
    private static final String apiKey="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";
    private static final String model="gpt-3.5-turbo";
    static WebDriver driver;
    public static void main(String[] args) throws IOException, InterruptedException {
        testWithFixedLocatorParser();
    }


    public static void testWithFixedLocatorParser() throws IOException {
        System.setProperty("webdriver.chrome.driver", chromePath());
        driver = new ChromeDriver();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(5000, TimeUnit.MILLISECONDS);
        driver.get("https://www.saucedemo.com/");
        Login.clickLogin(driver);
        driver.quit();
    }
    public static String chromePath() throws IOException {
        InputStream input = new FileInputStream("src/main/resources/CommonProperties.properties");
        Properties prop = new Properties();
        prop.load(input);
        return prop.getProperty("chrome.driver.path");
    }
}

