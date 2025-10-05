import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class Datepicker {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "/Selenium/chromedriver-win64/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/datepicker");

        Thread.sleep(1000);
        WebElement picker = driver.findElement(By.id("datepicker"));
        picker.sendKeys("02/05/2025");

        picker.sendKeys(Keys.RETURN);


        Thread.sleep(5000);


        driver.quit();
    }
}