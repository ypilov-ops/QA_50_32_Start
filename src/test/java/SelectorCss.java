import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class SelectorCss {
    WebDriver driver = new ChromeDriver();

    @Test
    public void phoneBookTest () {
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://telranedu.web.app/home");
        driver.navigate().to("https://telranedu.web.app/home");
        WebElement btnAbout = driver.findElement(By.cssSelector("a[href='/about']"));
        btnAbout.click();
        WebElement divRoot = driver.findElement(By.cssSelector("#root"));
//        WebElement divRoot = driver.findElement(By.id("root"));
        System.out.println(divRoot.getAttribute("class"));
        WebElement divRootClass = driver.findElement
                (By.cssSelector("div[class='container']"));
        System.out.println(divRootClass.getAttribute("id"));
        pause(3);
        driver.navigate().refresh();
        driver.navigate().to("https://telranedu.web.app/login");
        pause(3);
        driver.navigate().back();
//        driver.close();
        driver.quit();


    }

    @Test
    public void ilCarroTest () {
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://ilcarro.web.app/search");
        pause(3);
        WebElement logoHeader = driver.findElement(By.cssSelector("img[alt = 'logo']"));
        logoHeader.click();
        pause(3);
        WebElement btnSearch = driver.findElement(By.className("navigation-link"));
        btnSearch.click();
        pause(3);
//        WebElement btnLetTheCarWork = driver.findElement(By.id("1"));
        WebElement btnLetTheCarWork = driver.findElement(By.linkText("Let the car work"));
        btnLetTheCarWork.click();
        pause(3);


    }

    static void pause (int time){
        try {
            Thread.sleep(time * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
