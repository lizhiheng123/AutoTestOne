package com.course.testng.paramter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamterTest {

    @Parameters({"name", "age"})
    @Test
    public void paramterTest1(String name, int age) {
        System.out.println("name = " + name + ", age = " + age);
    }

}
