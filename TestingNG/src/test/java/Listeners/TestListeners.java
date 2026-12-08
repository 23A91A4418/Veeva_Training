package Listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListeners implements ITestListener {

    public void onTestStart(ITestResult result){

        System.out.println("Test Started:"+result.getName());
    }
    public void onTestSuccess(ITestResult result){

        System.out.println("Test Passes"+result.getName());
    }
    public void onTestFailure(ITestResult result){
        System.out.println("Test Failed"+result.getName());
    }
    public void onTestSkipped(ITestResult result){
        System.out.println("Test Skipped"+result.getName());
    }
}
