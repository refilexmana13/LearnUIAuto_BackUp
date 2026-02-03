package praktikumSelenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Selenium {

    @Test
    public void helloRefi(){
        //inisialisasi driver browser
        WebDriver driver = WebDriverManager.chromedriver().create();

        //navigasi URL
        driver.get("https://jayjay.co/");

        //get element atribute
        String text = driver.findElement(By.className("section-title")).getText();

        // Assertion atau Pengecekan
        Assertions.assertEquals("Manfaat belajar dengan JayJay", text);
    }
}
