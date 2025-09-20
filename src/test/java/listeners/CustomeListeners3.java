package listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;

public class CustomeListeners3 implements ISuiteListener {

	@Override
	public void onStart(ISuite suite) {
		// when <suite> tag starts
		System.out.println("onStart :   before Suite starts ");

	}

	@Override
	public void onFinish(ISuite suite) {
		// when <suite> tag completes
		System.out.println("onFinish :   after Suite completes ");

	}

}
