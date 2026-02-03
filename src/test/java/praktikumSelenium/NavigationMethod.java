package praktikumSelenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

public class NavigationMethod {
    @Test
    public void navigationMethod() throws InterruptedException {
        //inisialisasi webdriver
        WebDriver driver = WebDriverManager.chromedriver().create();

        //navigation method .navigate()
        driver.navigate().to("https://www.saucedemo.com");
        driver.navigate().refresh();
        driver.navigate().to("https://jayjay.co/");
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().forward();
        Thread.sleep(2000);

        String title = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Title di halaman ini adalah " + title);
        System.out.println("URL nya adalah " + currentUrl);
    }
}
