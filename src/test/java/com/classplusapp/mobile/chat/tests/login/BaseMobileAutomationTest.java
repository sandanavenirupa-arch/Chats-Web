package com.classplusapp.mobile.chat.tests.login;

import java.io.FileReader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import org.apache.log4j.Logger;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeSuite;

import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.vo.MobileConfigurationVO;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class BaseMobileAutomationTest {
	private static final Logger logger = Logger.getLogger(BaseMobileAutomationTest.class.getName());

	protected static Map<String, AppiumDriver<MobileElement>> driversMap = new HashMap<String, AppiumDriver<MobileElement>>();

	protected static Properties testDataProp = null;
	protected static Properties expectedAssertionsProp = null;
	private LoginPage tutorLoginPage = null;
	
	AppiumDriver<MobileElement> driver = null;

	public enum SCREEN_ID {
		LOGIN_PAGE, NONE_OF_THE_ABOVE,INFORMATION_ICON, CLASSPLUS_LOGIN, VERIFY_MOBILE_NUMBER, BATCHES_PAGE, OVERVIEW_PAGE,
		BATCH_TIMINGS_PAGE, ATTENDANCE_TAB, PROFILE_VIEW_PAGE, UPLOAD_PHOTO, MENU_BAR, SETTINGS_PAGE, SIGNOUT_POPUP
	}

	@BeforeSuite
	public void initApplication() {
		logger.debug("Inside init Application");

		if (testDataProp == null) {
			FileReader testDataReader = null;
			FileReader assertionsReader = null;

			try {
				testDataReader = new FileReader("src/main/resources/testdata.properties");
				assertionsReader = new FileReader("src/main/resources/expectedassertions.properties");

				testDataProp = new Properties();
				testDataProp.load(testDataReader);

				expectedAssertionsProp = new Properties();
				expectedAssertionsProp.load(assertionsReader);

			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {

					testDataReader.close();
					assertionsReader.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}

	}

	protected synchronized void initMobileDriver(MobileConfigurationVO mobileConfigurationVO) throws MalformedURLException {

		logger.info("Starting of method initMobileDriver");

		AppiumDriver<MobileElement> driver = null;

		DesiredCapabilities cap = new DesiredCapabilities();

		cap.setCapability("deviceName", mobileConfigurationVO.getDeviceName());
		cap.setCapability("udid", mobileConfigurationVO.getUdId());
		cap.setCapability("platformName", mobileConfigurationVO.getPlatformName());
		cap.setCapability("platformVersion", mobileConfigurationVO.getPlatformVersion());

		// cap.setCapability("appPackage", "co.classplus.app");
		// cap.setCapability("appActivity",
		// "co.classplus.app.ui.common.splash.KSplashActivity");

		cap.setCapability("appPackage", "co.classplus.app.test");
		cap.setCapability("appActivity", "co.classplus.app.ui.common.splash.KSplashActivity");

		driver = new AppiumDriver<MobileElement>(new URL("http://127.0.0.1:4723/wd/hub"),cap);

		driversMap.put(mobileConfigurationVO.getUdId(), driver);

		logger.info("Ending of method initMobileDriver");
	}

	protected synchronized AppiumDriver<MobileElement> getMobileDriver(String driverKey) throws Exception {
		logger.info("Starting of method getMobileDriver");

		AppiumDriver<MobileElement> driver = null;
		driver = (AppiumDriver<MobileElement>) driversMap.get(driverKey);

		// Use existing driver
		if (driver == null) {
			logger.error("Driver not initialized, Please call initDriver Method. Before calling getDriver ");
			throw new Exception("Drivier not initialized");
		}

		// Otherwise create new driver
		logger.info("Ending of method getMobileDriver");
		return driver;
	}
	
	public void appLogin(String strMobileNumber, String strOTPy,String driverKey) {
		logger.info("Starting of appLogin method");
		
		try {
			this.getMobileDriver(driverKey);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		tutorLoginPage.loginToClassplusUsingMobileNumber(strMobileNumber, strOTPy);

		logger.info("Ending of appLogin method");
	}

	protected synchronized void quitMobileDriver(String driverKey) {
		logger.info("Starting of method quitDriver in GrowthBaseMobileAutomationTest ");

		AppiumDriver<MobileElement> driver = null;

		driver = (AppiumDriver<MobileElement>) driversMap.get(driverKey);
		try {
			if (driver != null) {
				driver.quit();
				driver = null;

			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
			driver = null;
		}
		logger.info("Ending of method quitDriver in GrowthBaseMobileAutomationTest");
	}
}
