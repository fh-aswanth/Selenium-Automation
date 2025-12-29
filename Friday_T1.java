import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Friday_T1 {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        Actions action=null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try{
            //TASK 1
            driver.manage().window().maximize();
            driver.get("https://demoqa.com/");
            WebElement ElementPage=driver.findElement(By.xpath("//div[@class='card-body']"));
            ElementPage.click();
            WebElement dynamic=driver.findElement(By.xpath("//li[@class='btn btn-light ']/span[text()='Dynamic Properties']"));
            dynamic.click();
            WebElement clickable =driver.findElement(By.xpath("//button[@id='enableAfter']"));
            wait.until(ExpectedConditions.elementToBeClickable(clickable));
            WebElement visible=driver.findElement(By.xpath("//button[@id='visibleAfter']"));
            visible.click();
            //TASK 2
            driver.manage().window().maximize();
            driver.get("https://demoqa.com/");
            WebElement AlertsPage=driver.findElement(By.xpath("//div[@class='card-body']/h5[text()='Alerts, Frame & Windows']"));
            AlertsPage.click();
            WebElement Alerts=driver.findElement(By.xpath("//li[@class='btn btn-light ']/span[text()='Alerts']"));
            Alerts.click();
            driver.findElement(By.xpath("//button[@id='timerAlertButton']")).click();
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert=driver.switchTo().alert();
            System.out.println("alert:"+alert.getText());
            alert.accept();
            //TASK 3
            WebElement prompt=driver.findElement(By.xpath("//button[@id='promtButton']"));
            prompt.click();
            alert.sendKeys("This is a prompt text");
            alert.accept();
            //TASK 4
            driver.manage().window().maximize();
            driver.get("https://demoqa.com/");
            WebElement Widgets=driver.findElement(By.xpath("//div[@class='card-body']/h5[text()='Widgets']"));
            Widgets.click();
            WebElement Accordian=driver.findElement(By.xpath("//li[@id='item-0']/span[text()='Accordian']"));
            Accordian.click();
            driver.findElement(By.id("section1Heading")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("section1Content")
            ));
            System.out.println("Section 1 is opened");
            driver.findElement(By.id("section2Heading")).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.id("section1Content")
            ));
            System.out.println("Section 1 collapsed when Section 2 opened");
            //TASK 5
            WebElement Autocomplete=driver.findElement(By.xpath("//li[@id='item-1']/span[text()='Auto Complete']"));
            Autocomplete.click();
            WebElement Search=driver.findElement(By.xpath("//input[@id='autoCompleteMultipleInput']"));
            Search.click();
            Search.sendKeys("Purp");
            Search.sendKeys(Keys.ENTER);
        }
        catch(Exception e){
            System.out.println("Error: "+e);
        }
        finally{
            driver.quit();
        }
    }
}
