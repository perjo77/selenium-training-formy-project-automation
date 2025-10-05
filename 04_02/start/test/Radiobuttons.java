import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class Radiobuttons {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "/Selenium/chromedriver-win64/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/radiobutton");

        Thread.sleep(500);
        WebElement radio1 = driver.findElement(By.id("radio-button-1"));
        radio1.click();
        Thread.sleep(500);

        WebElement radio2 = driver.findElement(By.cssSelector("input[value='option2']"));
        radio2.click();
        Thread.sleep(500);

        WebElement radio3 = driver.findElement(By.xpath("/html/body/div/div[3]/label"));
        radio3.click();
        Thread.sleep(500);


        driver.get("https://formy-project.herokuapp.com/checkbox");
        Thread.sleep(500);

        WebElement check1 = driver.findElement(By.id("checkbox-1"));
        check1.click();
        Thread.sleep(500);

        WebElement check2 = driver.findElement(By.id("checkbox-2"));
        check2.click();
        Thread.sleep(500);

        WebElement check3 = driver.findElement(By.id("checkbox-3"));
        check3.click();
        Thread.sleep(500);


        driver.quit();
    }
}
