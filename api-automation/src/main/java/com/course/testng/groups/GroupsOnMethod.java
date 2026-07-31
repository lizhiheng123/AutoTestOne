package com.course.testng.groups;
import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

/**
 * GroupsOnMethod类展示了在TestNG中使用组（groups）来组织和执行测试方法
 * 该类定义了服务端组和客户端组，并演示了如何在这些组执行前后执行特定方法
 */
public class GroupsOnMethod {
    /**
     * 属于"server"组的测试方法1
     * 当执行server组时，此方法会被执行
     */
    @Test(groups = "server")
    public void test1() {
        System.out.println("这个是服务端组的测试方法1111");
    }

    /**
     * 属于"server"组的测试方法2
     * 当执行server组时，此方法会被执行
     */
    @Test(groups = "server")
    public void test2() {
        System.out.println("这个是服务端组的测试方法2222");
    }


    /**
     * 属于"client"组的测试方法3
     * 当执行client组时，此方法会被执行
     */
    @Test(groups = "client")
    public void test3() {
        System.out.println("这个是客户端组的测试方法3333");
    }

    /**
     * 属于"client"组的测试方法4
     * 当执行client组时，此方法会被执行
     */
    @Test(groups = "client")
    public void test4() {
        System.out.println("这个是客户端组的测试方法4444");
    }
    /**
     * 在"server"组执行之前运行的方法
     * 使用@BeforeGroups注解指定
     */
    @BeforeGroups("server")
    public void beforeGroupsOnserver()  {
        System.out.println("这是服务端组之前的执行方法");
    }
    /**
     * 在"server"组执行之后运行的方法
     * 使用@AfterGroups注解指定
     */
    @AfterGroups("server")
    public void afterGroupsOnserver() {
        System.out.println("这是服务端组之后的执行方法!!!!");
    }
}