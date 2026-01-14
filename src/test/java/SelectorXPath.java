import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class SelectorXPath {
    WebDriver driver = new ChromeDriver();

    @Test
    public void PhoneBookTest(){
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://telranedu.web.app/");
        WebElement btnAbout = driver.findElement
                (By.xpath("//a[@href = '/about']"));
        btnAbout.click();
//        SelectorCss.pause();
        pause(3);
        WebElement btnLogin = driver.findElement(By.xpath("//*[text() = 'LOGIN']"));
        btnLogin.click();
        WebElement fieldEmail = driver.findElement
                (By.xpath("//input[@placeholder='Email']"));
        int i = new Random().nextInt(1000);
        fieldEmail.sendKeys("bokchoy"+i+"@gmail.com");
        WebElement fieldPassword = driver.findElement
                (By.xpath("//*[@name = 'password']"));
        fieldPassword.sendKeys("Pa123456!");
        WebElement btnRegistration = driver.findElement
                (By.xpath("//*[@name='registration']"));
        btnRegistration.click();
        WebElement btnSignOut = driver.findElement
                (By.xpath("//button[text() = 'Sign Out']"));
        btnSignOut.click();

        List<WebElement>buttons = driver.findElements(By.xpath
                ("//button"));
        System.out.println(buttons);
        System.out.println(buttons.get(1).getText());

    }

    @Test
    public void iLcarroXpathTest(){
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://ilcarro.web.app/search");
        WebElement btnLogIn = driver.findElement
                (By.xpath("//*[text() = 'Log in']"));
        btnLogIn.click();
        WebElement fieldEmail = driver.findElement
                (By.xpath("//input[@id='email']"));
        fieldEmail.sendKeys("bokchoy@gmail.com");
        WebElement fieldPassword = driver.findElement
                (By.xpath("//*[@id = 'password']"));
        fieldPassword.sendKeys("c@b6aGe!");
        WebElement btnYalla = driver.findElement
                (By.xpath("//button[@type='submit']"));
        btnYalla.click();
        WebElement btnOk = driver.findElement(By.xpath("//button[@type='button']"));
        btnOk.click();
        WebElement btnLogout = driver.findElement
                (By.xpath("//a[contains(text(), 'Logout')]"));
        btnLogout.click();


    }

    public  void pause(int time){
        try {
            Thread.sleep(time*1000L);
        } catch (InterruptedException e) {}
    }
}
