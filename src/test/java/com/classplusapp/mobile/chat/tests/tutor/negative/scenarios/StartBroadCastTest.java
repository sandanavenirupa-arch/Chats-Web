package com.classplusapp.mobile.chat.tests.tutor.negative.scenarios;

import org.apache.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.tutor.StartBroadCastPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class StartBroadCastTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(StartBroadCastTest.class.getName());

	private StartBroadCastPage startBroadCastPage = null;
	private LoginPage tutorLoginPage = null;

	@BeforeClass 
	@Parameters({ "deviceName", "udid", "platformName", "platformVersion"})
	public void initClass(String deviceName, String udid, String platformName, String platformVersion)throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName, udid, platformName,platformVersion);
		this.initMobileDriver(mobileConfigurationVO1);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid));
		this.startBroadCastPage = new StartBroadCastPage(this.getMobileDriver(udid));
		
		logger.info("Ending of initClass method in ChatsLoginTest");
	}
	
	@Test(priority = 1, description = "Click On InformationIcon  at Tutor Page")
	public void clickOnInformationIconTutorEnd() {
		logger.info("Starting of  method clickOnInformationIcon");

		tutorLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Test(priority = 2, description = "Click On ChangeEvironment at Tutor Page")
	public void clickOnChangeEnvironmentTutorEnd() {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Test(priority = 3, description = "Set Mobile number atTutor Page")
	public void loginWithMobileNumberTutorEnd() {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"));

		logger.info("Ending of login method");
	}

	@Test(priority = 4, description = "Verify your Mobile Number at Tutor Page")
	public void verifyOTPTutorEnd() {
		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"));

		logger.info("Ending of verifyOTP method");
	}

	@Test(priority = 5, description = "close popup at Tutor Page")
	public void clickOnCloseTutorEnd() {
		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnCloseButton();

		logger.info("Ending of clickOnClose method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 6, description = "Click on Chats at Tutor Page ")
	public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnChats method");

		startBroadCastPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Test(priority = 7, description = "Click On MoreOptionsIcon at Tutor Page")
	public void clickOnMoreOptionsIcon() {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		startBroadCastPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}
	
	@Test(priority = 8, description = "Click on StartBroadCast option at Tutor page")
	public void clickOnStartBroadCast() {
		logger.info("Starting of clickOnStartBroadCast method");

		startBroadCastPage.clickOnStartBroadCast();

		logger.info("Ending of clickOnStartBroadCast method");
	}
	
	@Test(priority = 6)
	public void testSearchElementInSelectRecipients() {
		logger.info("Starting of testOnSelectBatches method");

		//searchQuery with Empty space
		startBroadCastPage.clickOnSearchElementInSelectRecepients(testDataProp.getProperty("searchQuery.with.emptyBlackSpace"));
		startBroadCastPage.clickOnNextButton();
		//Assertion for Select Recepient
		
		
		//searchQuery with Invalid Text
		startBroadCastPage.clickOnClearQuery();
		startBroadCastPage.clickOnSearchElementInSelectRecepients(testDataProp.getProperty("searchQuery.with.invalidText"));
		//Assertion for Invalid Query
		
		
		//searchQuery with emojis
		startBroadCastPage.clickOnClearQuery();
		startBroadCastPage.clickOnSearchElementInSelectRecepients(testDataProp.getProperty("searchQuery.with.emojis"));
		//Assert for Invalid emojis
		
		logger.info("Ending of testOnSelectBatches method");
	}
	
	@Test(priority = 7)
	public void testStartBroadCastChatBox() {
		logger.info("Starting of testAttachDocumentFile method");

		//make announcement with empty blank space
		startBroadCastPage.clickOnClearQuery();
		startBroadCastPage.clickOnSelectRecipients();
		startBroadCastPage.setTextMessage(testDataProp.getProperty("chatBox.with.emptyBlanckSpace"));
		//Assert as message cannot be empty
		
		logger.info("Ending of testAttachDocumentFile method");
	}
	
	@AfterClass
	public void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method");
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Ending of quitDriver method");
	}
}