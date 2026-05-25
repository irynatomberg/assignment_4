import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class FillStudentForm {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
            driver.manage().window().maximize();

            driver.findElement(By.id("name")).sendKeys("Ivan");
            driver.findElement(By.id("email")).sendKeys("ivan@example.com");
            driver.findElement(By.id("mobile")).sendKeys("1234567890");
            driver.findElement(By.id("subjects")).sendKeys("Maths");

            ((JavascriptExecutor) driver).executeScript(
                    "document.getElementById('dob').value='2000-01-15';");

            driver.findElement(By.tagName("textarea")).sendKeys("123 Main Street, Tartu");

            driver.findElement(By.id("gender")).click();
            driver.findElement(By.id("hobbies")).click();

            new Select(driver.findElement(By.id("state"))).selectByValue("NCR");
            new Select(driver.findElement(By.id("city"))).selectByValue("Agra");

            driver.findElement(By.cssSelector("input[type='submit']")).click();

            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}