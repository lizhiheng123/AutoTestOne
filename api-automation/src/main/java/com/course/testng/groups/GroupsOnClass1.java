package com.course.testng.groups;

import org.testng.annotations.Test;

@Test(groups = "stu")
public class GroupsOnClass1 {

    public void stu1(){
        System.out.println("这是GroupsOnClass1中的stu1方法运行");
    }
    public void stu2(){
        System.out.println("这是GroupsOnClass1中的stu2方法运行");

    }
}
