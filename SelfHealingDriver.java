package ai;

import org.openqa.selenium.*;

public class SelfHealingDriver {

    WebDriver driver;

    public SelfHealingDriver(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement findElement(By primary, By fallback) {
        try {
            return driver.findElement(primary);
        } catch (Exception e) {
            System.out.println("Primary locator failed. Using fallback locator.");
            return driver.findElement(fallback);
        }
    }
}
