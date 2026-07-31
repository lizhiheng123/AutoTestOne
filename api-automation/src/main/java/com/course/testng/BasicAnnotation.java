package com.course.testng; // 包声明，表明该类属于com.course.testng包
import org.testng.annotations.*; // 导入TestNG注解相关的类
/**
 * BasicAnnotation类是一个演示TestNG基本注解的示例类
 * 该类包含了TestNG中常用的生命周期注解，展示了测试方法的执行顺序
 */
public class BasicAnnotation {

    @Test // 添加@Test注解，标记此方法为测试用例
    public void test1() {
        System.out.println("这是测试用例1");
    }

    @Test // 添加@Test注解，标记此方法为测试用例
    public void test2() {
        System.out.println("这是测试用例2");
    }

    @BeforeMethod // 在每个测试方法执行前自动调用的方法
    public void beforeMethod() { // 在测试用例执行前执行
        System.out.println("这个是在测试之前执行");
    }

    @AfterMethod // 在每个测试方法执行后自动调用的方法
    public void afterMethod() { // 在测试用例执行后执行
        System.out.println("这个是在测试方法之后执行的");
    }

    @BeforeClass // 在测试类的第一个测试方法调用前执行的方法
    public void beforeClass() { // 在测试类执行前执行
        System.out.println("这个是在测试类之前执行的");

    }

    @AfterClass // 在测试类的所有测试方法调用后执行的方法
    public void afterClass() { // 在测试类执行后执行
        System.out.println("这个是在测试类之后执行的");

    }

    @BeforeSuite // 在测试套件中的所有测试运行之前执行的方法
    public void beforeSuite() { // 在测试套件执行前执行
        System.out.println("这个是在测试套件之前执行的");
    }

    @AfterSuite // 在测试套件中的所有测试运行之后执行的方法
    public void afterSuite() { // 在测试套件执行后执行
        System.out.println("这个是在测试套件之后执行的");
    }
}