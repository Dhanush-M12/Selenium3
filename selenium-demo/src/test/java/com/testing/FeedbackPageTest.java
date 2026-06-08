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
import com.page.FeedbackPage;

public class FeedbackPageTest{
     WebDriver driver;
    FeedbackPage feedback;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/sujas/Downloads/student-portal-testing-project/student-portal-testing-project/feedback.html");
        feedback = new FeedbackPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
    
    @Test
    public void Title(){
        String value=feedback.getTitleValue();
        Assert.assertEquals(value,"Student Feedback");
    }

    @Test 
    public void studentplaceholder(){
        String placeholder=driver.findElement(By.id("studentName")).getAttribute("placeholder");
        Assert.assertEquals(placeholder,"Enter student name");
    }

     @Test 
    public void commentsplaceholder(){
        String placeholder=driver.findElement(By.id("comments")).getAttribute("placeholder");
        Assert.assertEquals(placeholder,"Enter your comments");
    }

    @Test
    public void name(){
        feedback.clickSubmit();  
        String value = feedback.getMessage();
        Assert.assertEquals(value,"Student name is required");
    }

    @Test
    public void rating(){
        feedback.enterName("student");
        feedback.clickSubmit();  
        String value = feedback.getMessage();
        Assert.assertEquals(value,"Rating is required");
    }

   
   @Test
    public void commentslength(){
        feedback.enterName("student");
        feedback.selectRating("Good");
        feedback.clickSubmit();  
        String value = feedback.getMessage();
        Assert.assertEquals(value,"Comments should be minimum 10 characters");
    } 

    @Test
    public void confirm(){
        feedback.enterName("student");
        feedback.selectRating("Good");
        feedback.enterComments("abcdefdgdfsghfhs");
        feedback.clickSubmit();  
        String value = feedback.getMessage();
        Assert.assertEquals(value,"Please confirm your feedback");
    }

    @Test
    public void succesfull(){
        feedback.enterName("student");
        feedback.selectRating("Good");
        feedback.enterComments("abcdefdgdfsghfhs");
        feedback.clickTick();
        feedback.clickSubmit();  
        String value = feedback.getMessage();
        Assert.assertEquals(value,"Feedback submitted successfully");
    }



}