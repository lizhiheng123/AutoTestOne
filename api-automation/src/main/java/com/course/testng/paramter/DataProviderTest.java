package com.course.testng.paramter;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.lang.reflect.Method;

/**
 * DataProvider测试类
 * 演示了TestNG中DataProvider的使用方法，包括基本DataProvider和基于方法名的DataProvider
 */
public class DataProviderTest {
    /**
     * 使用名为"data"的DataProvider提供测试数据
     * @param name 姓名
     * @param age 年龄
     */
    @Test(dataProvider = "data")
    public void dataProviderTest(String name, int age) {
        System.out.println("name = " + name + ", age = " + age);
    }

    /**
     * 名为"data"的DataProvider
     * 提供一组测试数据，包含姓名和年龄
     * @return 二维对象数组，每个元素代表一组测试数据
     */
    @DataProvider(name = "data")
    public Object[][] data() {
        Object[][] data = {
                {"zhangsan", 10},
                {"lisi", 20},
                {"wangwu", 30}
        };
        return data;
    }

    /**
     * 使用名为"methordData"的DataProvider提供测试数据
     * 根据方法名获取不同的测试数据
     * @param name 姓名
     * @param age 年龄
     */
    @Test(dataProvider = "methordData")
    public void test1(String name, int age) {
        System.out.println("【test1】name = " + name + ", age = " + age);
    }

    /**
     * 使用名为"methordData"的DataProvider提供测试数据
     * 根据方法名获取不同的测试数据
     * @param name 姓名
     * @param age 年龄
     */
    @Test(dataProvider = "methordData")
    public void test2(String name, int age) {
        System.out.println("【test2】name = " + name + ", age = " + age);
    }

    /**
     * 名为"methordData"的DataProvider
     * 根据测试方法名提供不同的测试数据
     * @param method 当前正在执行的测试方法对象
     * @return 二维对象数组，根据方法名返回不同的测试数据
     */
    @DataProvider(name = "methordData")
    public Object[][] methodDataTest(Method method) {
        Object[][] result = null;
        // 根据方法名返回不同的测试数据
        if (method.getName().equals("test1")) {
            result = new Object[][]{{"zhangsan", 10}, {"lisi", 20}};
        } else if (method.getName().equals("test2")) {
            result = new Object[][]{{"wangwu", 30}, {"zhaoliu", 40}};
        }
        return result;
    }
}