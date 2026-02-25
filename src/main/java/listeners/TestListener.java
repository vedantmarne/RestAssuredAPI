package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.LoggerUtils;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        LoggerUtils.info("STARTED: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LoggerUtils.info("PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LoggerUtils.error("FAILED: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        LoggerUtils.info("Execution Started");
    }

    @Override
    public void onFinish(ITestContext context) {
        LoggerUtils.info("Execution Finished");
    }
}
