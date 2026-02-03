package praktikumSelenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

public class FluentWaitTest {
    // Fluent Wait : Cara menunggu yang lebih "bawel" (bisa diatur mau ngecek tiap berapa detik sekali).
    @Test
    public void loginTestKetiga(){
        WebDriver driver = WebDriverManager.chromedriver().create();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //FLuent Wait
        FluentWait<WebDriver> wait = new FluentWait<>(driver);//membuat sebuah fungsi tunggu yang bekerja khusus untuk driver
        // maksimum duration timeout
        wait.withTimeout(Duration.ofSeconds(10)); // Maksimal nunggu 10 detik
        wait.pollingEvery(Duration.ofMillis(200)); // cek setiap 200 milisecond
        wait.ignoring(NoSuchElementException.class); // abaikan jika elemen belum muncul dan lanjut menunggu
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"item_0_title_link\"]/div")));

        Assertions.assertEquals("Sauce Labs Bike Light", driver.findElement(By.xpath("//*[@id=\"item_0_title_link\"]/div")).getText());

    }
}
