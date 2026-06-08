package com.page;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FeeCalculatorPage {
    WebDriver driver;

    By courseBox = By.id("course");
    By discountBox = By.id("discount");
    By clickButton = By.id("calculateBtn");
    By messageBox = By.id("message");
    By pagetitle = By.id("pageTitle");
    By result =By.id("result");


    public FeeCalculatorPage(WebDriver driver){
        this.driver = driver;
    }

    public void coursename(String course){
        WebElement we = driver.findElement(courseBox);
        Select option = new Select(we);
        option.selectByValue(course);
    }

    public void discountPercentage(String discount){
        driver.findElement(discountBox).sendKeys(discount);
    }

    public void clickCalculate(){
        driver.findElement(clickButton).click();
    }

    public String getMessage(){
        return driver.findElement(messageBox).getText();
    }

   public String getTitleValue(){
        return driver.findElement(pagetitle).getText();
    }

    public String finalresult(){
        return driver.findElement(result).getText();
    }
    
}
