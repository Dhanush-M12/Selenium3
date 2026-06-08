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
import com.page.FeeCalculatorPage;

public class FeeCalculatorPageTest{
    WebDriver driver;
    FeeCalculatorPage feecalculator;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/sujas/Downloads/student-portal-testing-project/student-portal-testing-project/fee-calculator.html");
        feecalculator = new FeeCalculatorPage(driver);
    }

    @AfterMethod
    public void closebrowser(){
        driver.quit();
    }

    @Test 
    public void Title(){
        String value = feecalculator.getTitleValue();
        Assert.assertEquals(value,"Course Fee Calculator");
    }

    @Test
    public void dicsountplaceholder(){
        String placeholder = driver.findElement(By.id("discount")).getAttribute("placeholder");
        Assert.assertEquals(placeholder, "Enter discount percentage");
    }

    @Test 
    public void Withoutcourse(){
        feecalculator.clickCalculate();

        String value=feecalculator.getMessage();
        Assert.assertEquals(value, "Course is required");
    }

    @Test
    public void enterdiscount(){
        feecalculator.coursename("30000");
        feecalculator.clickCalculate();

        String value = feecalculator.getMessage();
        Assert.assertEquals(value, "Discount is required");

    }
    @Test 
    public void invaliddiscount(){
        feecalculator.coursename("30000");
        feecalculator.discountPercentage("abc");
        feecalculator.clickCalculate();

        String value = feecalculator.getMessage();
        Assert.assertEquals(value, "Discount should be a number");
    }

    @Test
    public void DiscountNegative() {
    feecalculator.coursename("30000");
    feecalculator.discountPercentage("-10");
    feecalculator.clickCalculate();

    String value = feecalculator.getMessage();
    Assert.assertEquals(value,"Discount should be between 0 and 50");
    }

     @Test
    public void Discountgreater() {
    feecalculator.coursename("30000");
    feecalculator.discountPercentage("60");
    feecalculator.clickCalculate();

    String value = feecalculator.getMessage();
    Assert.assertEquals(value,"Discount should be between 0 and 50");
    }
    
    @Test
    public void feecal(){
        feecalculator.coursename("30000");
        feecalculator.discountPercentage("10");
        feecalculator.clickCalculate();

        String value = feecalculator.finalresult();
        Assert.assertEquals(value,"Final Fee: Rs.27000");
    }

    @Test
    public void feecal1(){
        feecalculator.coursename("25000");
        feecalculator.discountPercentage("20");
        feecalculator.clickCalculate();

        String value = feecalculator.finalresult();
        Assert.assertEquals(value,"Final Fee: Rs.20000");
    }

}