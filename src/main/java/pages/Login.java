/**
 * @author: Navdeep
 * Date: 2025-10-15
 * Time: 10:47 p.m.
 */
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import wrapper.SmartWebElement;

import java.io.IOException;

public class Login {
    static SmartWebElement smartWebElement = new SmartWebElement();
    public static void clickLogin(WebDriver driver) throws IOException {
        WebElement loginButton = smartWebElement.smartWebElement(driver, By.xpath("Login"), "login button");
//        WebElement loginButton = smartLocator.findElementSmart("login button");
        loginButton.click();
    }

}
