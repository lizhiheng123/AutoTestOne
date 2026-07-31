package com.course.testng;

import org.testng.annotations.Test;

public class DependTesst {
    /**
     * 测试方法1，会抛出运行时异常
     * 该方法被test2依赖，由于抛出异常，test2将不会执行
     */
    @Test
    public void test1() {
        System.out.println("test1 run "); // 输出test1运行信息
        throw new RuntimeException(); // 抛出运行时异常
    }
    /**
     * 测试方法2，依赖于test1方法
     * 由于test1方法抛出异常，此方法将不会执行
     * dependsOnMethods属性指定了该方法依赖于test1方法
     */
    @Test(dependsOnMethods = "test1")
    public void test2() {
        System.out.println("test2 run "); // 输出test2运行信息
    }

}