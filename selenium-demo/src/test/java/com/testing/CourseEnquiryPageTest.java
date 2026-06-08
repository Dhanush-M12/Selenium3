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
import com.page.CourseEnquiryPage;
import com.page.FeedbackPage;

public class CourseEnquiryPageTest {
     WebDriver driver;
     CourseEnquiryPage courseenquiry;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/sujas/Downloads/student-portal-testing-project/student-portal-testing-project/course-enquiry.html");
        courseenquiry = new CourseEnquiryPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    @Test 
    public void Title(){
        String value = courseenquiry.getTitleValue();
        Assert.assertEquals(value,"Course Enquiry Form");
    }

    @Test
    public void nameplaceholder(){
        String placeholder = driver.findElement(By.id("studentName")).getAttribute("placeholder");
        Assert.assertEquals(placeholder, "Enter student name");
    }

    @Test
    public void emailplaceholder(){
        String placeholder = driver.findElement(By.id("email")).getAttribute("placeholder");
        Assert.assertEquals(placeholder, "Enter email");
    }

    @Test
    public void mobileplaceholder(){
        String placeholder = driver.findElement(By.id("mobile")).getAttribute("placeholder");
        Assert.assertEquals(placeholder, "Enter mobile number");
    }

     @Test
    public void entername(){
        courseenquiry.clickButton();

        String value = courseenquiry.getMessage();
        Assert.assertEquals(value, "Student name is required");
    }

    @Test
    public void enteremail(){
        courseenquiry.entername("Student");
        courseenquiry.clickButton();

        String value = courseenquiry.getMessage();
        Assert.assertEquals(value, "Email is required");
    }

     @Test
    public void invalidemail(){
        courseenquiry.entername("Student");
        courseenquiry.enteremail("abcde123");
        courseenquiry.clickButton();

        String value = courseenquiry.getMessage();
        Assert.assertEquals(value, "Invalid email format");
    }

     @Test
    public void invalidmobile(){
        courseenquiry.entername("Student");
        courseenquiry.enteremail("abc@123");
        courseenquiry.enternumber("1234567");
        courseenquiry.clickButton();

        String value = courseenquiry.getMessage();
        Assert.assertEquals(value, "Mobile number should be exactly 10 digits");
    }

    @Test
    public void selectcourse(){
        courseenquiry.entername("Student");
        courseenquiry.enteremail("abc@123");
        courseenquiry.enternumber("1234567899");
        courseenquiry.clickButton();

        String value = courseenquiry.getMessage();
        Assert.assertEquals(value, "Course is required");
    }

    @Test
    public void learningmode(){
        courseenquiry.entername("Student");
        courseenquiry.enteremail("abc@123");
        courseenquiry.enternumber("1234567899");
        courseenquiry.selectcourse("Java Full Stack");
        courseenquiry.clickButton();

        String value = courseenquiry.getMessage();
        Assert.assertEquals(value, "Learning mode is required");
    }

    @Test
    public void mode(){
        courseenquiry.entername("Student");
        courseenquiry.enteremail("abc@123");
        courseenquiry.enternumber("1234567899");
        courseenquiry.selectcourse("Java Full Stack");
        courseenquiry.clickmode();
        courseenquiry.clickButton();

        String value = courseenquiry.getMessage();
        Assert.assertEquals(value, "Course enquiry submitted successfully");
    }



}