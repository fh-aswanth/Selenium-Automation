import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Basics {
    static WebDriver driver=null;
    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver();
        try {
            driver.get("https://in.bookmyshow.com/");
            driver.manage().window().maximize();


            WebElement Region = driver.findElement(By.xpath("//p[text()='Chennai']"));
            Region.click();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='sc-dv5ht7-0 hexaHF']")));
            List<WebElement> MoviesList = driver.findElements(By.xpath("//div[@class='sc-dv5ht7-0 hexaHF']"));
            for (int i = 0; i < 5; i++) {
                System.out.println("MoviesList:" + MoviesList.get(i).getText());
            }
            System.out.println("Homepage Elements:" + MoviesList.size());
            List<WebElement> Categories=driver.findElements(By.xpath("//a[@class='sc-1or3vea-20 fsiaZi']"));
            WebElement Streams=Categories.get(1);
            WebElement Events=Categories.get(2);
            WebElement Plays=Categories.get(3);
            Streams.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='sc-dv5ht7-0 hexaHF']")));
            List<WebElement> StreamsList=driver.findElements(By.xpath("//div[@class='sc-133848s-2 sc-1t5vwh0-1 ccqrhI dnWEBR']"));
            System.out.println("StreamsList:" + StreamsList.size());
            Events.click();
             wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Workshops']")));
            List<WebElement> EventsList=driver.findElements(By.xpath("//div[@class='sc-133848s-3 bbHlLd']"));
            System.out.println("EventsList:" + EventsList.size());
            Plays.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Theatre']")));
            List<WebElement> PlaysList=driver.findElements(By.xpath("//a[@class='sc-133848s-11 sc-1ljcxl3-1 ctsexn uPavs']"));

            List<WebElement> PlaysName=driver.findElements(By.xpath("//div[@class='sc-7o7nez-0 elfplV']"));
            for(int i=0;i<5;i++){
                System.out.println("PlaysName:" + PlaysName.get(i).getText());
            }
            System.out.println("PlaysName:" + PlaysList.size());
            WebElement Playsearch=driver.findElement(By.xpath("//div[@class='sc-1or3vea-13 kbbBtJ']"));
            Search("PlaySearchTest",Playsearch);
        } catch (Exception e) {
            System.out.println(e);
        }
        finally {
            driver.quit();
        }

    }
    private static void Search(String Key, WebElement element){
        element.click();
        WebElement Searcharea=driver.findElement(By.xpath("//input[@type='text']"));
        Searcharea.sendKeys(Key);

    }
}
