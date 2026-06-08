package com.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    By usernameBox = By.id("username");
    By passwordBox = By.id("password");
    By loginButton = By.id("loginBtn");
    By messageBox = By.id("message");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterusername(String username){
        driver.findElement(usernameBox).sendKeys(username);
    }

    public void enterPassword(String password){
        driver.findElement(passwordBox).sendKeys(password);
    }

    public void clickLogin(){
        driver.findElement(loginButton).click();
    }

    public String getMessage(){
        return driver.findElement(messageBox).getText();
    }

    public String getTitleValue(){
        return driver.getTitle();
    }
}

