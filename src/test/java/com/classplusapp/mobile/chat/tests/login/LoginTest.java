package com.classplusapp.mobile.chat.tests.login;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.vo.MobileConfigurationVO;

public class LoginTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(LoginTest.class.getName());
	LoginPage tutorLoginPage = null;

	@BeforeClass
	@Parameters({ "deviceName2", "udid2", "platformName2", "platformVersion2" })
	public void initClass(String deviceName2, String udid2, String platformName2, String platformVersion2) throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName2, udid2, platformName2,platformVersion2);
		this.initMobileDriver(mobileConfigurationVO);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Test(priority = 1, description = "Click On Information Icon in Login Page")
	public void testInformationIcon() {
		logger.info("Starting of  method testInformationIcon");

		tutorLoginPage.clickOnImgInfo();

		//String clpStaging = tutorLoginPage.assertChangeEnvironment();
		//Assert.assertEquals(clpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));

		logger.info("Ending of testInformationIcon method");
	}

	@Test(priority = 2, description = "Click On ChangeEvironment in clpStaging Page")
	public void testChangeEnvironment() {
		logger.info("Starting of  method testChangeEvironment");

		tutorLoginPage.clickOnChangeEnvironmentButton();

		//String lblloginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
		//Assert.assertEquals(lblloginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

		logger.info("Ending of testChangeEvironment method");
	}

	@Test(priority = 3, description = "Set Mobile Number in Login or SignUp Page")
	public void testLoginWithValidNumber() {
		logger.info("Starting of testLoginWithValidNumber method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"));

		//String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
	//	Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));

		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Test(priority = 4, description = "verifying OTP in Verify your Mobile Number Page")
	public void testOTPVerify() {
		logger.info("Starting of testOTPVerify method");

		tutorLoginPage.setOTP(testDataProp.getProperty("login.tutor.otp"));

		//String lblCongratesPopUp = tutorLoginPage.assertCongratesPopup();
	//	Assert.assertEquals(lblCongratesPopUp, expectedAssertionsProp.getProperty("congrates.popup"));

		logger.info("Ending of testOTPVerify method");
	}

	@Test(priority = 5, description = "closeBtn in Congrates popup")
	public void testCloseButton() {
		logger.info("Starting of testCloseButton method");

		tutorLoginPage.clickOnCloseButton();
		
		//String btnClose=tutorLoginPage.assertCloseButton();
	//	Assert.assertEquals(btnClose,expectedAssertionsProp.getProperty("congrates.popup.closebtn"));
		   
		logger.info("Ending of testCloseButton method");
	}
	
	@Parameters({"udid"})
	@AfterClass
	public void quitDriver(String udid) {
		try {
			quitMobileDriver(udid);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
