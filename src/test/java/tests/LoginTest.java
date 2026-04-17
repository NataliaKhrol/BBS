package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class LoginTest extends BaseTest {
    @Test
    public void correctLogin() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@data-test='username']")).sendKeys("hkjhlkjhlkj");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        String errorText = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();

        assertTrue(driver.findElement(By.xpath("//h3[@data-test='error']")).isDisplayed());
        assertEquals(errorText, "Epic sadface: Username and password do not match any user in this service");
    }
}
