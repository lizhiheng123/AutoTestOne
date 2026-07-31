package com.course.testng.suite;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class SuiteConfig {
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("LoginTest beforeSuite 运行了");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("LoginTest afterSuite 运行了");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("LoginTest beforeTest 运行了");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("LoginTest afterTest 运行了");
    }
}