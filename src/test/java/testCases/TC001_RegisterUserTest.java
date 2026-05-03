package testCases;

import Pages.HomePage;
import Pages.RegisterPage;
import Pages.RegisterSuccessPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC001_RegisterUserTest {

    WebDriver driver;

    @BeforeMethod
    public void openPage(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.guru99.com/test/newtours/index.php");
    }

    @Test
    public void TC001(){

        HomePage homePage = new HomePage(driver);
        homePage.selectRegisterMenu();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.setFirstName("Gayana");
        registerPage.setLastName("Kasun");
        registerPage.setEmail("gayana@gmail.com");
        registerPage.selectCountry();
        registerPage.setUserName("Gayana");
        registerPage.setPassword("gayana1234");
        registerPage.setConfirmPassword("gayana1234");
        registerPage.submit();


        RegisterSuccessPage registerSuccessPage = new RegisterSuccessPage(driver);
        String actualText = registerSuccessPage.registerSuccessText();
        Assert.assertTrue(actualText.contains("Dear"), "Registration Attempt failed");


    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
}
