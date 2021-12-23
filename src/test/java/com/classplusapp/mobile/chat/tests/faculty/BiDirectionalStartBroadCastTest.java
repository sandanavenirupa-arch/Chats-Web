package com.classplusapp.mobile.chat.tests.faculty;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.FacultyLoginPage;
import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.login.TutorLoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentToTutorConversationPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.mobile.chat.tests.tutor.BiDirectionalTutorToStudentConversationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import com.cllassplusapp.mobile.chat.pages.faculty.Faculty1ToFaculty2ConversationPage;
import com.cllassplusapp.mobile.chat.pages.faculty.Faculty2ToFaculty1ConversationPage;
import com.cllassplusapp.mobile.chat.pages.faculty.StartBroadCastPage;

public class BiDirectionalStartBroadCastTest extends BaseMobileAutomationTest {

		private Faculty1ToFaculty2ConversationPage faculty1ToFaculty2ConversationPage = null;
	
		private StartBroadCastPage startBroadCastPage = null;
		
		private FacultyLoginPage  faculty1LoginPage= null;
		
		private FacultyLoginPage  faculty2LoginPage= null;

		public static final Logger logger = Logger.getLogger(BiDirectionalTutorToStudentConversationTest.class.getName());

		@BeforeClass 
		@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
		public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2)
				throws Exception {
			logger.info("Starting of initClass method in ChatsLoginTest");

			MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
					platformVersion1);
			

			MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
					platformVersion2);

			this.initMobileDriver(mobileConfigurationVO1);
			
			this.initMobileDriver(mobileConfigurationVO2);

			this.faculty1LoginPage = new FacultyLoginPage(this.getMobileDriver(udid1));

			this.faculty2LoginPage = new FacultyLoginPage(this.getMobileDriver(udid2));
		
			this.faculty1ToFaculty2ConversationPage = new Faculty1ToFaculty2ConversationPage(this.getMobileDriver(udid1));

			this.startBroadCastPage = new StartBroadCastPage(this.getMobileDriver(udid1));


			logger.info("Ending of initClass method in ChatsLoginTest");
		}

		@Parameters({ "deviceName1", "udid1" })
		//@Test(priority = 1, description = "Click on None Of The Above Popup at Tutor Page")
		public void noneOfTheAboveopupTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of noneOfTheAbovePopup method");

			faculty1LoginPage.clickOnNoneOfTheAbove();

			logger.info("Ending of noneOfTheAbovePopup method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
//		@Test(priority = 2, description = "Click on None Of The Above Popup")
		public void noneOfTheAbovePopupStudentrEnd(String deviceName2, String udid2) {
			logger.info("Starting of noneOfTheAbovePopup method");

			faculty2LoginPage.clickOnNoneOfTheAbove();

			logger.info("Ending of noneOfTheAbovePopup method");
		}

		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 1, description = "Click On clickOnInformationIcon  at Tutor Page")
		public void clickOnInformationIconTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of  method clickOnInformationIcon");

			faculty1LoginPage.clickOnInformationIcon();
			
			logger.info("Ending of clickOnInformationIcon method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 2, description = "Click On clickOnInformationIcon at StudentPage")
		public void clickOnInformationIconStudentEnd(String deviceName2, String udid2) {
			logger.info("Starting of  method clickOnInformationIcon");

			faculty2LoginPage.clickOnInformationIcon();
			
			logger.info("Ending of clickOnInformationIcon method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 3, description = "Click On clickOnChangeEvironment at Tutor Page")
		public void clickOnChangeEnvironmentTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

			faculty1LoginPage.clickOnChangeEnvironment();
			//this.noneOfTheAboveopupTutorEnd(deviceName1, udid1);
			
			logger.info("Ending of clickOnChangeEnvironment method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 4, description = "Click On clickOnChangeEvironment at Student Page")
		public void clickOnChangeEnvironmentStudentEnd(String deviceName2, String udid2) {
			logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

			faculty2LoginPage.clickOnChangeEnvironment();
			//this.noneOfTheAbovePopupStudentrEnd(deviceName2, udid2);
			
			logger.info("Ending of clickOnChangeEnvironment method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 5, description = "Set Mobile number atTutor Page")
		public void loginWithMobileNumberTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of login method");

			faculty1LoginPage.setMobileNumber(testDataProp.getProperty("login.chats.faculty.mobile.number"));

			String actualTitle = "Verify your mobile number";
			Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

			logger.info("Ending of login method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 6, description = "Set Mobile number at Student Page")
		public void loginWithMobileNumberStudentEnd(String deviceName2, String udid2) {
			logger.info("Starting of login method");

			faculty2LoginPage.setMobileNumber(testDataProp.getProperty("login.chats.faculty1.mobile.number"));

			String actualTitle = "Verify your mobile number";
			Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

			logger.info("Ending of login method");
		}

		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 7, description = "Verify your Mobile Number at Tutor Page")
		public void verifyOTPTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of verifyOTP method");

			faculty1LoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"));

			String actualTitle = "CLASSPLUS";
			Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

			logger.info("Ending of verifyOTP method");
		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 8, description = "Verify your Mobile Number at Student Page")
		public void verifyOTPStudentEnd(String deviceName2, String udid2) {
			logger.info("Starting of verifyOTP method");

			faculty2LoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

			String actualTitle = "CLASSPLUS";
			Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

			logger.info("Ending of verifyOTP method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 9, description = "Click on Chats at Tutor Page ")
		public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
			logger.info("Starting of clickOnChats method");

			startBroadCastPage.clickOnChatsIcon();

			logger.info("Ending of clickOnChats method");

		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 10, description = "Click On MoreOptionsIcon at Tutor Page")
		public void clickOnMoreOptionsIcon(String deviceName1, String udid1) {
			logger.info("Starting of clickOnMoreOptionsIcon method");

			startBroadCastPage.clickOnMoreOptionsIcon();

			logger.info("Ending of clickOnMoreOptionsIcon method");

		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 11, description = "startBroadCast")
		public void clickOnStartBroadCast(String deviceName1, String udid1) {
			logger.info("Starting of clickOnStartBroadCast method");

			startBroadCastPage.clickOnStartBroadCast();

			logger.info("Ending of clickOnStartBroadCast method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 12, description = "clickOnSelectRecipients")
		public void clickOnSelectRecipients(String deviceName1, String udid1) {
			logger.info("Starting of clickOnSelectRecipients method");

			startBroadCastPage.clickOnSelectRecipients();

			logger.info("Ending of clickOnSelectRecipients method");
		}
			
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 13, description = "ApplyButton")
		public void clickOnAddRecipients(String deviceName1, String udid1) {
			logger.info("Starting of clickOnAddRecipients method");

			startBroadCastPage.clickOnAddRecipients();

			logger.info("Ending of clickOnAddRecipients method");
		}

		@Parameters({ "deviceName1", "udid1" })
		//@Test(priority = 14, description ="AttachFile")
		public void clickOnAttachFile(String deviceName1, String udid1) {
			logger.info("Starting of clickOnAttachFile method");

			startBroadCastPage.clickOnAttachFile();

			logger.info("Ending of clickOnAttachFile method");
		}
		
		@Parameters({ "deviceName1", "udid1" })
		@Test(priority = 14, description ="setSendTextMessage")
		public void setTextMessage(String deviceName1, String udid1) {
			logger.info("Starting of setSendTextMessage method");

			startBroadCastPage.setTextMessage(testDataProp.getProperty("sending.broadcast.message"));

			logger.info("Ending of setSendTextMessage method");
		}
		
		/*
		 * @Parameters({ "deviceName2", "udid2" })
		 * 
		 * @Test(priority = 15, description = "Click on Chats at Faculty Page ") public
		 * void clickOnChatsIcon(String deviceName2, String udid2) {
		 * logger.info("Starting of clickOnChatsIcon method");
		 * 
		 * faculty1ToFaculty2ConversationPage.clickOnChatsIcon();
		 * 
		 * logger.info("Ending of clickOnChatsIcon method");
		 * 
		 * }
		 * 
		 * @Parameters({ "deviceName2", "udid2" })
		 * 
		 * @Test(priority = 16, description =
		 * "Click on clickOnSpecificFaculty Message Card") public void
		 * clickOnSpecificFacultyMessageCard(String deviceName2, String udid2) {
		 * logger.info("Starting of clickOnSpecificFacultyMessageCard method");
		 * 
		 * faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		 * 
		 * logger.info("Ending of clickOnSpecificFacultyMessageCard method");
		 * 
		 * }
		 */
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 15, description = "Click on Chats at Student page Page ")
		public void clickOnChatsFacultyEnd(String deviceNam2, String udid2) {
			logger.info("Starting of clickOnChats method");

			faculty1ToFaculty2ConversationPage.clickOnChatsIcon();

			logger.info("Ending of clickOnChats method");

		}
		
		@Parameters({ "deviceName2", "udid2" })
		@Test(priority = 16, description = "Click on Tutor Message Card")
		public void clickOnSpecificFacultyMessageCard(String deviceName2, String udid2) {
			logger.info("Starting of clickOnSpecificTutorMessageCard method");

			faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();

			logger.info("Ending of clickOnSpecificTutorMessageCard method");

		}

}
