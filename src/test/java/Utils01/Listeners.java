package Utils01;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

import Base02.ProjectSpecificationMethods;

public class Listeners extends ProjectSpecificationMethods implements ITestListener {

	@Override
	public void onTestSuccess(ITestResult result) {

		test.log(Status.PASS, "Test Passed");

//      Optional		
//		String path=null;
//		try {
//			path = screenShot(result.getMethod().getMethodName());
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		test.addScreenCaptureFromPath(path, result.getMethod().getMethodName());

	}

	@Override
	public void onTestFailure(ITestResult result) {

		// test.log(Status.FAIL,"Test Failed");
		test.fail(result.getThrowable());

		String path = null;
		try {
			path = screenShot(result.getMethod().getMethodName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(path, result.getMethod().getMethodName());

	}

}
