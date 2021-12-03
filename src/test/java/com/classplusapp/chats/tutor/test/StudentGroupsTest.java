package com.classplusapp.chats.tutor.test;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chats.login.pages.StudentLoginPage;
import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.pages.VisualComparisionPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest;
import com.classplusapp.chats.login.test.StudentLoginTest;
import com.classplusapp.chats.student.pages.StudentToTutorConversationPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.chats.tutor.pages.StudentGroupsPage;
import com.classplusapp.vo.MobileConfigurationVO;

public class StudentGroupsTest extends BaseMobileAutomationTest
{

	private TutorLoginPage tutorLoginPage = null;

	private StudentLoginPage studentLoginPage = null;

	private StudentGroupsPage studentsGroupPage = null;
	
	private StudentToTutorConversationPage studentToTutorConversationPage = null;
 
	private VisualComparisionPage visualComparisionPage = null;

	public static final Logger logger = Logger.getLogger(StudentGroupsTest.class.getName());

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

		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid1));
		
		this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid2));
		
		this.studentToTutorConversationPage = new StudentToTutorConversationPage(this.getMobileDriver(udid2));
		
		this.studentsGroupPage = new StudentGroupsPage(this.getMobileDriver(udid1));
	
		logger.info("Ending of initClass method in ChatsLoginTest");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 1, description = "Click on None Of The Above Popup at Tutor Page")
	public void noneOfTheAboveopupTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of noneOfTheAbovePopup method");

		tutorLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName1);

		logger.info("Ending of noneOfTheAbovePopup method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
//	@Test(priority = 2, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopupStudentrEnd(String deviceName2, String udid2) {
		logger.info("Starting of noneOfTheAbovePopup method");

		studentLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName2);

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon  at Tutor Page")
	public void clickOnInformationIconTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnInformationIcon");

		tutorLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 3, description = "Click On clickOnInformationIcon at StudentPage")
	public void clickOnInformationIconStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnInformationIcon");

		studentLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 4, description = "Click On clickOnChangeEvironment at Tutor Page")
	public void clickOnChangeEnvironmentTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		this.noneOfTheAboveopupTutorEnd(deviceName1, udid1);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 5, description = "Click On clickOnChangeEvironment at Student Page")
	public void clickOnChangeEnvironmentStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		studentLoginPage.clickOnChangeEnvironment();
		//this.noneOfTheAbovePopupStudentrEnd(deviceName2, udid2);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 6, description = "Set Mobile number atTutor Page")
	public void loginWithMobileNumberTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName1);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 7, description = "Set Mobile number at Student Page")
	public void loginWithMobileNumberStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of login method");

		studentLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName2);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 8, description = "Verify your Mobile Number at Tutor Page")
	public void verifyOTPTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName1);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 9, description = "Verify your Mobile Number at Student Page")
	public void verifyOTPStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of verifyOTP method");

		studentLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName2);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 10, description = "close popup at Tutor Page")
	public void clickOnCloseTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnClose();

		logger.info("Ending of clickOnClose method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 11, description = "Click on Chats at Tutor Page ")
	public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnChats method");

		studentsGroupPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 12, description = "Click on Chats at Tutor Page ")
	public void clickOnChatsStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnChats method");

		studentToTutorConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 13, description = "Click on StudentGroups")
	public void clickOnStudentGroups(String deviceName1, String udid1) {
		logger.info("Starting of clickOnStudentGroups method");

		studentsGroupPage.clickOnStudentGroups();

		logger.info("Ending of clickOnStudentGroups method");

	}
	
	@Parameters({ "deviceName1", "udid1"})
	@Test(priority = 14, description = "Search For a StudentGroup")
	public void clickOnSearchForStudentGroup(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSearchForStudent method");

		studentsGroupPage.clickOnSearchForStudentGroup();

		logger.info("Ending of clickOnSearchForStudent method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 15, description = "Tutor tries to MuteConversation for Specific Student")
	public void clickOnMuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentsGroupPage.clickOnStudentGroup();
		studentsGroupPage.clickOnMuteOrUnmuteConversation();
		studentsGroupPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 16, description = "Click on Student Message Card to send message while mute conversation")
	public void clickOnSpecificTutorMessageCard1(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentToTutorConversationPage.clickOnStudentGroup();
		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Tutor tries to UnmuteConversation for Specific Student")
	public void clickOnUnmuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentsGroupPage.clickOnStudentGroup();
		studentsGroupPage.clickOnMuteOrUnmuteConversation();
		studentsGroupPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 18, description = "Click on Student Message Card to send message while Unmute conversation")
	public void clickOnSpecificTutorMessageCard2(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentToTutorConversationPage.clickOnStudentGroup();
		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentToTutorConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 19, description = "clickOnClearConversation")
	public void clickOnClearConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClearConversation method");

		studentsGroupPage.clickOnStudentGroup();
		studentsGroupPage.clickOnClearConversation();
	
		
		logger.info("Ending of clickOnClearConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 20, description = "clickOnGroupInformation")
	public void clickOnGroupInformation(String deviceName, String udid) {
		logger.info("Starting of clickOnGroupInformation method");

		studentsGroupPage.clickOnGroupInformation();

		logger.info("Ending of clickOnGroupInformation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 21, description = "clickOnReportConversation")
	public void clickOnReportConversation(String deviceName, String udid) {
		logger.info("Starting of clickOnReportConversation method");

		studentsGroupPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 22, description = "clickOnReportConversation")
	public void clickOnCancelButton(String deviceName, String udid) {
		logger.info("Starting of clickOnCancelButton method");

		studentsGroupPage.clickOnCancelButton();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 23, description = "clickOnLeaveGroup")
	public void clickOnLeaveGroup(String deviceName1, String udid1) {
		logger.info("Starting of clickOnLeaveGroup method");

		studentsGroupPage.clickOnLeaveGroup();
		
		logger.info("Ending of clickOnLeaveGroup method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
//	@Test(priority = 14, description = "clickOnDeleteGroup")
	public void clickOnDeleteGroup(String deviceName, String udid) {
		logger.info("Starting of clickOnDeleteGroup method");

		studentsGroupPage.clickOnDeleteGroup();

		logger.info("Ending of clickOnDeleteGroup method");

	}
	
	
	
	@AfterClass
	@Parameters({ "deviceName", "udid" })
	public void quitDriver(String deviceName, String udid) {
		try {
			quitMobileDriver(udid);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

}
