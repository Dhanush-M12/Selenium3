package com.page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FeedbackPage {
    WebDriver driver;

    By nameBox = By.id("studentName");
    By ratingBox = By.id("rating");
    By commentBox = By.id("comments");
    By submitButton = By.id("submitBtn");
    By clickButton =By.id("confirm");
    By messageBox = By.id("message");

    public FeedbackPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterName(String studentName){
        driver.findElement(nameBox).sendKeys(studentName);
    }

    public void selectRating(String value){
        WebElement we = driver.findElement(ratingBox);
        Select option = new Select(we);
        option.selectByValue(value);
    }

    public void enterComments(String comments){
        driver.findElement(commentBox).sendKeys(comments);
    }

    public void clickSubmit(){
        driver.findElement(submitButton).click();
    }
    
    public void clickTick(){
        driver.findElement(clickButton).click();
    }

    public String getMessage(){
        return driver.findElement(messageBox).getText();
    }

    public String getTitleValue(){
        return driver.getTitle();
    }

}