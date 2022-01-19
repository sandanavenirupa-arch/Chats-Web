package com.classplusapp.mobile.chat.tests.tutor.negative.scenarios;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.negative.scenarios.ChatsPage;
import com.classplusapp.mobile.chat.pages.tutor.TutorConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.login.TutorLoginTest;
import com.classplusapp.vo.MobileConfigurationVO;

public class ChatsTest extends BaseMobileAutomationTest {
		public static final Logger logger = Logger.getLogger(ChatsTest.class.getName());
	
		LoginPage tutorLoginPage = null;
		ChatsPage ChatsPage = null;
		
		@BeforeClass
		@Parameters({ "deviceName2", "udid2", "platformName2", "platformVersion2" })
		public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1)throws Exception {
			logger.info("Starting of initClass method in ChatsLoginTest");

			MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,	platformVersion1);
			this.initMobileDriver(mobileConfigurationVO);

			this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
			this.ChatsPage = new ChatsPage(this.getMobileDriver(udid1));

			logger.info("Ending of initClass method in ChatsLoginTest");
		}
		
		 @Test(priority = 1, description = "Click On clickOnInformationIcon Number")
		  public void clickOnInformationIcon() {
		  logger.info("Starting of  method clickOnInformationIcon");
		  
		  tutorLoginPage.clickOnInformationIcon();
		  
		  logger.info("Ending of clickOnInformationIcon method");
		 }
		  
		@Test(priority = 2, description = "Click On clickOnChangeEvironment Number")
		public void clickOnChangeEnvironment() {
			logger.info("Starting of  method clickOnChangeEnvironment");

			tutorLoginPage.clickOnChangeEnvironment();
		
			logger.info("Ending of clickOnChangeEnvironment method");
		}

		@Test(priority = 3, description = "Set Mobile number")
		public void loginWithMobileNumber() {
			logger.info("Starting of login method");

			tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"));

			logger.info("Ending of login method");
		}

		@Test(priority = 4, description = "Verify your Mobile Number Page")
		public void verifyOTP() {
			logger.info("Starting of verifyOTP method");

			tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"));

			logger.info("Ending of verifyOTP method");
		}

		@Test(priority = 5, description = "close popup")
		public void clickOnClose() {
			logger.info("Starting of clickOnClose method");

			tutorLoginPage.clickOnCloseButton();

			logger.info("Ending of clickOnClose method");
		}

		@Test(priority = 6, description = "clickonChats")
		public void clickOnChats() {
			logger.info("Starting of clickOnChats method");

			ChatsPage.clickOnChatsIcon();

			logger.info("Ending of clickOnChats method");
		}
		
		@Parameters({ "deviceName", "udid" })
		@Test(priority = 7, description = "searchElement With BlankSpace")
		public void searchElementWithBlankSpace(String deviceName, String udid) {
			logger.info("Starting of searchElementWithBlankSpace method");

			ChatsPage.searchElementWithBlankSpace();
			
			//Assertion for searchElementWithBlankSpace 
		//	String lblElementWithBlankSpace = ChatsPage.assertSearchElementWithBlankSpace();
		//	Assert.assertEquals(lblElementWithBlankSpace, expectedAssertionsProp.getProperty("1-clp.staging"));
			
			logger.info("Ending of searchElementWithBlankSpace method");
		}
		
		@Parameters({ "deviceName", "udid" })
		@Test(priority = 8, description = "searchElement with InvalidText")
		public void searchElementWithInvalidText(String deviceName, String udid) {
			logger.info("Starting of searchElementWithInvalidText method");

			ChatsPage.searchElementWithInvalidText();

			logger.info("Ending of searchElementWithInvalidText method");
		}
		
		@Parameters({ "deviceName", "udid" })
		@Test(priority = 9, description = "searchElement with InvalidNumber")
		public void searchElementWithInvalidNumber(String deviceName, String udid) {
			logger.info("Starting of clickOnMoreOptionsIcon method");

			ChatsPage.searchElementWithInvalidNumber();

			logger.info("Ending of clickOnMoreOptionsIcon method");
		}
		
		@Test(priority = 7, description = "searchElement with emojis")
		public void searchElementWithEmojis() {
			logger.info("Starting of searchElementWithEmojis method");

			ChatsPage.searchElementWithEmoji();

			logger.info("Ending of searchElementWithEmojis method");
		}
		
		
	/*	@Parameters({ "deviceName", "udid" })
		@Test(priority = 11, description = "messageBox With BlankSpaces")
		public void messageBoxWithBlankSpaces(String deviceName, String udid) {
			logger.info("Starting of messageBoxWithBlankSpaces method");

			negativeScenarioPage.messageBoxWithBlankSpaces();

			logger.info("Ending of messageBoxWithBlankSpaces method");
		}
		
		@Parameters({ "deviceName", "udid" })
		@Test(priority = 12, description = "attachFile WithOut Document")
		public void attachFileWithOutDocument(String deviceName, String udid) {
			logger.info("Starting of attachFileWithOutDocument method");

			negativeScenarioPage.attachFileWithOutDocument();

			logger.info("Ending of attachFileWithOutDocument method");
		}
		
		@Parameters({ "deviceName", "udid" })
		@Test(priority = 13, description = "attachFile WithOut Image")
		public void attachFileWithOutImage(String deviceName, String udid) {
			logger.info("Starting of attachFileWithOutImage method");

			negativeScenarioPage.attachFileWithOutImage();

			logger.info("Ending of attachFileWithOutImage method");
		}
		
		@Parameters({ "deviceName", "udid" })
		@Test(priority = 14, description = "attachFile WithOut audio")
		public void attachFileWithOutAudio(String deviceName, String udid) {
			logger.info("Starting of attachFileWithOutAudio method");

			negativeScenarioPage.attachFileWithOutAudio();

			logger.info("Ending of attachFileWithOutAudio method");
		}
		
		@Parameters({ "deviceName", "udid" })
		@Test(priority = 15, description = "verifying textLengthOfMessageBox")
		public void textLengthOfMessageBox(String deviceName, String udid) {
			logger.info("Starting of textLengthOfMessageBox method");

			negativeScenarioPage.textLengthOfMessageBox();

			logger.info("Ending of textLengthOfMessageBox method");
		}
		
		@Parameters({ "deviceName", "udid" })
		@Test(priority = 16, description = "verifying textLengthOfMessageBox")
		public void messageBoxWithOutInternetConnectivity(String deviceName, String udid) {
			logger.info("Starting of messageBoxWithOutInternetConnectivity method");

			negativeScenarioPage.messageBoxWithOutInternetConnectivity();

			logger.info("Ending of messageBoxWithOutInternetConnectivity method");
		}
		*/
}
