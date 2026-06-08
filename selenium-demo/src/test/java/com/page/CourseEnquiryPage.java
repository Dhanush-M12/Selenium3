package com.page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CourseEnquiryPage {
    WebDriver driver;

    By studentnameBox = By.id("studentName");
    By emailBox = By.id("email");
    By mobileBox = By.id("mobile");
    By courseBox = By.id("course");
    By submitButton = By.id("submitBtn");
    By messageBox = By.id("message");
    By modeBox = By.id("online");
    By pagetitle = By.id("pageTitle");

    public CourseEnquiryPage(WebDriver driver){
        this.driver = driver;
    }

    public void entername(String studentName){
        driver.findElement(studentnameBox).sendKeys(studentName);
    }

    public void enteremail(String email){
        driver.findElement(emailBox).sendKeys(email);
    }

    public void enternumber(String mobile){
        driver.findElement(mobileBox).sendKeys(mobile);
    }

    public void selectcourse(String value){
        WebElement we = driver.findElement(courseBox);
        Select option = new Select(we);
        option.selectByValue(value);
    }

    public void clickmode(){
        driver.findElement(modeBox).click();
    }

    public void clickButton(){
        driver.findElement(submitButton).click();
    }

    public String getMessage(){
        return driver.findElement(messageBox).getText();
    }

    public String getTitleValue(){
        return driver.findElement(pagetitle).getText();
    }

}
