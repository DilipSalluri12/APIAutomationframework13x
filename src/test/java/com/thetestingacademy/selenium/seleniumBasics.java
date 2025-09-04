package com.thetestingacademy.selenium;

import io.qameta.allure.Description;
import io.qameta.allure.Link;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumBasics {

    @Description("TC#1-Verify the particular url user can able to login")
    @Link("https://awesomeqa.com/practice.html")
    @Test
    public  void test_verify_awesome(){
    WebDriver driver = new ChromeDriver();
    driver.get("https://awesomeqa.com/practice.html");
        Assert.assertEquals(driver.getTitle(),"");
        Assert.assertEquals(driver.getCurrentUrl(),"https://awesomeqa.com/practice.html");
        System.out.println(driver.getPageSource());

        if(driver.getPageSource().contains("Button")){
            System.out.println("Test Passed");
            Assert.assertTrue(true);
        }else{
            System.out.println("Test Case Failed");
            Assert.fail();
        }

// Maximize
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Dilip");
        driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Salluri");
        driver.findElement(By.xpath("//input[@id='sex-0']")).click();
        driver.findElement(By.xpath("//input[@id='exp-3']")).click();
        driver.findElement(By.xpath("//input[@id='profession-1']")).click();


    }

}
