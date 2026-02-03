package praktikumSelenium;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/*untuk menentukan beberapa kondisi yang kita butuhkan dalam
proses menunggu sebuah element, misal : menunggu sebuah
element Clickable.
 */
public class ExplicitWaitTest {
    @Test
    public void LoginTestDua(){
        WebDriver driver = WebDriverManager.chromedriver().create();

        driver.get("https://www.saucedemo.com/");
        // inisialisasi objek wait maksimum tunggu 10 detik
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

        // Explicit Wait to be presence
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input#user-name")));
        driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");

        // Explicit Wait to be presence
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"password\"]")));
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");

        // Explicit Wait to be presence
        wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
        driver.findElement(By.id("login-button")).click();

        //Assertion atau pengecekan bahwa ada text yang memiliki text "Sauce Labs Bike Light"
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"item_0_title_link\"]/div")));
        Assertions.assertEquals("Sauce Labs Bike Light", driver.findElement(By.xpath("//*[@id=\"item_0_title_link\"]/div")).getText());
    }
}
