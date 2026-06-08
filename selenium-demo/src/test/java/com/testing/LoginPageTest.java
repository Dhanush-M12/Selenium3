package com.testing;

import java.nio.channels.SelectionKey;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.base.Equivalence;
import com.page.LoginPage;

public class LoginPageTest {

    WebDriver driver;
    LoginPage login;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/sujas/Downloads/student-portal-testing-project/student-portal-testing-project/index.html");
        login = new LoginPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
    @Test
    public void Title(){
        String value=login.getTitleValue();
        Assert.assertEquals(value,"Student Portal Login");

    }
    @Test 
    public void userplaceholder(){
        String placeholder=driver.findElement(By.id("username")).getAttribute("placeholder");
        Assert.assertEquals(placeholder,"Enter username");
    }

    @Test 
    public void passplaceholder(){
        String placeholder=driver.findElement(By.id("password")).getAttribute("placeholder");
        Assert.assertEquals(placeholder,"Enter password");
    }


    @Test
    public void enterusername(){
        login.clickLogin();

        String value = login.getMessage();
        Assert.assertEquals(value, "Username is required");
    }

    @Test
    public void enterPassword1(){
        login.enterusername("student");
        login.clickLogin();

        String value = login.getMessage();
        Assert.assertEquals(value, "Password is required");
    }

     @Test
    public void invalidusername(){
        login.enterusername("student@123");
        login.enterPassword("student@123");
        login.clickLogin();

        String value = login.getMessage();
        Assert.assertEquals(value, "Invalid username");
    }
    @Test
    public void invalidpassword(){
        login.enterusername("student");
        login.enterPassword("wrongpassword");
        login.clickLogin();

        String value = login.getMessage();
        Assert.assertEquals(value, "Invalid password");
    }
    @Test
    public void Sucess(){
        login.enterusername("student");
        login.enterPassword("Student@123");
        login.clickLogin();
        String value = login.getTitleValue();
        Assert.assertEquals(value, "Student Dashboard");
    }


}
