package praktikumSelenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

public class SeleniumMethod {

    @Test
    public void browserMethod(){
        WebDriver driver = WebDriverManager.chromedriver().create();

        driver.get("https://www.saucedemo.com/");

        String title = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();

        System.out.println("tittle pada WEB ini adalah " + title);
        System.out.println("current URL pada WEB ini adalah " + currentUrl);

    }
}