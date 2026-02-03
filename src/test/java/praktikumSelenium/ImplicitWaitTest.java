package praktikumSelenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class ImplicitWaitTest {
    @Test
    public void loginTest(){
        WebDriver driver = WebDriverManager.chromedriver().create();

        // INI Implicit Wait cukup sekali di awal
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
        // impilicit wait digunakan untuk menunggu berapa lama sampai element ditemukan
        // jika elemen sudah muncul di menit awal , maka tidak akan berjalan sebagaimana yg di atur di awal

        //navigasi URL
        driver.get("https://www.saucedemo.com/");

        //pakai cssselector untuk element username>>tambah action method sendKeys untuk input value username
        driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");

        //pakai xpath untuk element password>>tambah action method sendKeys untuk input value password
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");

        //pakai id untuk element login button>>tambah action click untuk klik
        driver.findElement(By.id("login-button")).click();

        Assertions.assertEquals("Sauce Labs Bike Light", driver.findElement(By.xpath("//*[@id=\"item_0_title_link\"]/div")).getText());
    }
}
