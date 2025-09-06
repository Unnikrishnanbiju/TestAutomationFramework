package testcase;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;

public class MyFirstTest {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
    }
}
