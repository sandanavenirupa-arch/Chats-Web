package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.login.TutorLoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentToTutorConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.StartBroadCastPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

public class BiDirectionalStartBroadCastTest extends BaseMobileAutomationTest {
		
	public static final Logger logger = Logger.getLogger(BiDirectionalTutorToStudentConversationTest.class.getName());

		private StudentToTutorConversationPage studentToTutorConversationPage = null;
		private StartBroadCastPage startBroadCastPage = null;
		private TutorLoginPage tutorLoginPage = null;
		private StudentLoginPage studentLoginPage = null;

		@BeforeClass 
		@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
		public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2)throws Exception {
			logger.info("Starting of initClass method in ChatsLoginTest");

			MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,platformVersion1);
			MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,platformVersion2);

			this.initMobileDriver(mobileConfigurationVO1);
			this.initMobileDriver(mobileConfigurationVO2);

			this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid1));
			this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid2));
			this.studentToTutorConversationPage = new StudentToTutorConversationPage(this.getMobileDriver(udid2));
			this.startBroadCastPage = new StartBroadCastPage(this.getMobileDriver(udid1));
			
			logger.info("Ending of initClass method in ChatsLoginTest");
		}

		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 1, description = "Click On InformationIcon  at Tutor Page")
		public void clickOnInformationIconTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of  method clickOnInformationIcon");

			tutorLoginPage.clickOnInformationIcon();
			
			logger.info("Ending of clickOnInformationIcon method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 2, description = "Click On InformationIcon at Student Page")
		public void clickOnInformationIconStudentEnd(String deviceName2, String udid2) {
			logger.info("Starting of  method clickOnInformationIcon");

			studentLoginPage.clickOnInformationIcon();
			
			logger.info("Ending of clickOnInformationIcon method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 3, description = "Click On ChangeEvironment at Tutor Page")
		public void clickOnChangeEnvironmentTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

			tutorLoginPage.clickOnChangeEnvironment();
			
			logger.info("Ending of clickOnChangeEnvironment method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 4, description = "Click On ChangeEvironment at Student Page")
		public void clickOnChangeEnvironmentStudentEnd(String deviceName2, String udid2) {
			logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

			studentLoginPage.clickOnChangeEnvironment();
			
			logger.info("Ending of clickOnChangeEnvironment method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 5, description = "Set Mobile number atTutor Page")
		public void loginWithMobileNumberTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of login method");

			tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"));

			String actualTitle = "Verify your mobile number";
			Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

			logger.info("Ending of login method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 6, description = "Set Mobile number at Student Page")
		public void loginWithMobileNumberStudentEnd(String deviceName2, String udid2) {
			logger.info("Starting of login method");

			studentLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student.mobile.number"));

			String actualTitle = "Verify your mobile number";
			Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

			logger.info("Ending of login method");
		}

		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 7, description = "Verify your Mobile Number at Tutor Page")
		public void verifyOTPTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of verifyOTP method");

			tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"));

			String actualTitle = "CLASSPLUS";
			Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

			logger.info("Ending of verifyOTP method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 8, description = "Verify your Mobile Number at Student Page")
		public void verifyOTPStudentEnd(String deviceName2, String udid2) {
			logger.info("Starting of verifyOTP method");

			studentLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

			String actualTitle = "CLASSPLUS";
			Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

			logger.info("Ending of verifyOTP method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 9, description = "close popup at Tutor Page")
		public void clickOnCloseTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of clickOnClose method");

			tutorLoginPage.clickOnClose();

			logger.info("Ending of clickOnClose method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 10, description = "Click on Chats at Tutor Page ")
		public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of clickOnChats method");

			startBroadCastPage.clickOnChatsIcon();

			logger.info("Ending of clickOnChats method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 11, description = "Click On MoreOptionsIcon at Tutor Page")
		public void clickOnMoreOptionsIcon(String deviceName1, String udid1) {
			logger.info("Starting of clickOnMoreOptionsIcon method");

			startBroadCastPage.clickOnMoreOptionsIcon();

			logger.info("Ending of clickOnMoreOptionsIcon method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 12, description = "Click on StartBroadCast option at Tutor page")
		public void clickOnStartBroadCast(String deviceName1, String udid1) {
			logger.info("Starting of clickOnStartBroadCast method");

			startBroadCastPage.clickOnStartBroadCast();

			logger.info("Ending of clickOnStartBroadCast method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 13, description = "Click on FiltersIcon at Tutor page")
		public void clickOnFiltersIcon(String deviceName1, String udid1) {
			logger.info("Starting of clickOnFiltersIcon method");

			startBroadCastPage.clickOnFiltersIcon();

			logger.info("Ending of clickOnFiltersIcon method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 14, description = "Click On SelectRecipients at Tutor page")
		public void clickOnSelectRecipients(String deviceName1, String udid1) {
			logger.info("Starting of clickOnSelectRecipients method");

			startBroadCastPage.clickOnSelectRecipients();

			logger.info("Ending of clickOnSelectRecipients method");
		}
			
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 15, description = "Click on ApplyButton in Select Recepient page")
		public void clickOnAddRecipients(String deviceName1, String udid1) {
			logger.info("Starting of clickOnApplyButton method");

			startBroadCastPage.clickOnAddRecipients();

			logger.info("Ending of clickOnApplyButton method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 16, description ="Sending BroadCastmessage")
		public void setTextMessage(String deviceName1, String udid1) {
			logger.info("Starting of setSendTextMessage method");

			startBroadCastPage.setTextMessage(testDataProp.getProperty("sending.broadcast.message"));

			logger.info("Ending of setSendTextMessage method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 17, description = "Sending  Broadcast Document with text")
		public void clicksendBroadcastDocument(String deviceName2, String udid2) {
			logger.info("Starting of clicksendBroadcastDocument method");

			startBroadCastPage.clickOnMoreOptionsIcon();
			startBroadCastPage.clickOnStartBroadCast();
			startBroadCastPage.clickOnFiltersIcon();
			startBroadCastPage.clickOnSelectRecipients();
			startBroadCastPage.clickOnAddRecipients();
			startBroadCastPage.clickOnAttachDocumentFile();

			logger.info("Ending of clicksendBroadcastDocument method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 18, description = "Sending  Broadcast Image with text")
		public void clicksendBroadcastImage(String deviceName2, String udid2) {
			logger.info("Starting of clicksendBroadcastImage method");

			startBroadCastPage.clickOnMoreOptionsIcon();
			startBroadCastPage.clickOnStartBroadCast();
			startBroadCastPage.clickOnFiltersIcon();
			startBroadCastPage.clickOnSelectRecipients();
			startBroadCastPage.clickOnAddRecipients();
			startBroadCastPage.clickOnAttachImageFile();
			
			logger.info("Ending of clicksendBroadcastImage method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 19, description = "Sending  Broadcast Audio with text")
		public void clicksendBroadcastAudioFile(String deviceName2, String udid2) {
			logger.info("Starting of clicksendBroadcastAudioFile method");

			startBroadCastPage.clickOnMoreOptionsIcon();
			startBroadCastPage.clickOnStartBroadCast();
			startBroadCastPage.clickOnFiltersIcon();
			startBroadCastPage.clickOnSelectRecipients();
			startBroadCastPage.clickOnAddRecipients();
			startBroadCastPage.clickOnAudioRecordButton();

			logger.info("Ending of clicksendBroadcastAudioFile method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 20, description = "Click on Chats at Student Page ")
		public void clickOnChatsStudentEnd(String deviceNam2, String udid2) {
			logger.info("Starting of clickOnChats method");

			studentToTutorConversationPage.clickOnChatsIcon();

			logger.info("Ending of clickOnChats method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 21, description = "Click on Tutor Message Card to view the sent messages by Student")
		public void clickOnSpecificTutorMessageCard(String deviceName2, String udid2) {
			logger.info("Starting of clickOnSpecificTutorMessageCard method");

			studentToTutorConversationPage.clickOnSpecificTutorMessageCard();

			logger.info("Ending of clickOnSpecificTutorMessageCard method");
		}
}

