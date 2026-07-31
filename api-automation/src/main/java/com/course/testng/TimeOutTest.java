package com.course.testng;

import org.testng.annotations.Test;

public class TimeOutTest {
    // timeOut单位：毫秒，超过3000ms测试直接失败
    @Test(timeOut = 3000)
    public void testSuccess() throws InterruptedException {
        Thread.sleep(2000);
    }

    // 演示超时失败案例（睡眠4秒，上限3秒，运行报错）
    @Test(timeOut = 3000)
    public void testFail() throws InterruptedException {
        Thread.sleep(4000);
    }
}