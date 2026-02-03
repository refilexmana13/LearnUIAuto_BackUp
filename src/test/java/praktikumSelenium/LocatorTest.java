package praktikumSelenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LocatorTest {
    @Test
    public void locatorTest() throws InterruptedException {
        // inisialisasi driver browser
        WebDriver driver = WebDriverManager.chromedriver().create();

        //navigasi URL
        driver.get("https://www.saucedemo.com/");

        //pakai cssselector untuk element username>>tambah action method sendKeys untuk input value username
        driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");

        //pakai xpath untuk element password>>tambah action method sendKeys untuk input value password
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");

        //pakai id untuk element login button>>tambah action click untuk klik
        driver.findElement(By.id("login-button")).click();

        //tambah thread untuk durasi halaman setelah klik login
        Thread.sleep(3000);
    }
}
