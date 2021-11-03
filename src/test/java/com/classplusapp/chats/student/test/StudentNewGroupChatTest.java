package com.classplusapp.chats.student.test;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chats.login.pages.BaseAutomationPage;
import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.pages.VisualComparisionPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.chats.student.pages.StudentNewGroupChatPage;
import com.classplusapp.chats.tutor.pages.NewGroupChatPage;
import com.classplusapp.chats.tutor.test.NewGroupChatTest;
import com.classplusapp.vo.MobileConfigurationVO;

public class StudentNewGroupChatTest extends BaseMobileAutomationTest{

	private TutorLoginPage chatsLoginPage = null;

	private VisualComparisionPage visualComparisionPage = null;
	
	private StudentNewGroupChatPage studentNewGroupChatPage = null;

	public static final Logger logger = Logger.getLogger(NewGroupChatTest.class.getName());

	@BeforeClass
	@Parameters({ "deviceName", "udid", "platformName", "platformVersion" })
	public void initClass(String deviceName, String udid, String platformName, String platformVersion)
			throws Exception {

		logger.info("Starting of initClass method in NewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName, udid, platformName,
				platformVersion);

		this.initMobileDriver(mobileConfigurationVO);
	
		this.chatsLoginPage = new TutorLoginPage(this.getMobileDriver(udid));

		this.visualComparisionPage = new VisualComparisionPage(this.getMobileDriver(udid));
		
		this.studentNewGroupChatPage = new StudentNewGroupChatPage(this.getMobileDriver(udid));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 1, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopup(String deviceName, String udid) {

		logger.info("Starting of noneOfTheAbovePopup method");

		chatsLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon Number")
	public void clickOnInformationIcon(String deviceName, String udid) {
		logger.info("Starting of  method clickOnInformationIcon");

		chatsLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 3, description = "Click On clickOnChangeEvironment Number")
	public void clickOnChangeEnvironment(String deviceName, String udid) {
		logger.info("Starting of  method clickOnChangeEnvironment");

		chatsLoginPage.clickOnChangeEnvironment();
		this.noneOfTheAbovePopup(deviceName, udid);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 4, description = "Set Mobile number")
	public void loginWithMobileNumber(String deviceName, String udid) {

		logger.info("Starting of login method");

		chatsLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 5, description = "Verify your Mobile Number Page")
	public void verifyOTP(String deviceName, String udid) {

		logger.info("Starting of verifyOTP method");

		chatsLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 6, description = "Click on Chats")
	public void clickOnChats(String deviceName, String udid) {

		logger.info("Starting of clickOnChats method");

		studentNewGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 7, description = "Click On MoreOptionsIcon")
	public void clickOnMoreOptionsIcon(String deviceName, String udid) {

		logger.info("Starting of clickOnMoreOptionsIcon method");

		studentNewGroupChatPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 8, description = "New roup chat")
	public void clickOnNewGroupChat(String deviceName, String udid) {

		logger.info("Starting of clickOnNewGroupChat method");

		studentNewGroupChatPage.clickOnNewGroupChat();

		logger.info("Ending of clickOnNewGroupChat method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 9, description = "Add Participants")
	public void clickOnAddParticipant(String deviceName, String udid) {

		logger.info("Starting of clickOnAddParticipant method");

		studentNewGroupChatPage.clickOnAddParticipantCheckBox();

		logger.info("Ending of clickOnAddParticipant method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 10, description = "Add Participants")
	public void clickOnNextButton(String deviceName, String udid) {

		logger.info("Starting of clickOnNextButton method");

		studentNewGroupChatPage.clickOnNextButton();

		logger.info("Ending of clickOnNextButton method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 11, description = "Enter Group Name")
	public void clickOnEnterGroupName(String deviceName, String udid) {

		logger.info("Starting of clickOnEnterGroupName method");

		studentNewGroupChatPage.clickOnEnterGroupName();

		logger.info("Ending of clickOnEnterGroupName method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 12, description = "Enter Group Name")
	public void clickOnCreateGroup(String deviceName, String udid) {

		logger.info("Starting of clickOnCreateGroup method");

		studentNewGroupChatPage.clickOnCreateGroup();

		logger.info("Ending of clickOnCreateGroup method");

	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 13, description = "TurnOff Or TurnOn Replies")
	public void clickOnTurnOffOrOnReplies(String deviceName, String udid) {

		logger.info("Starting of clickOnTurnOffOrOnReplies method");

		studentNewGroupChatPage.clickOnTurnOffOrOnReplies();

		logger.info("Ending of clickOnTurnOffOrOnReplies method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 14, description = "MuteOrUnmuteConversation")
	public void clickOnMuteOrUnmuteConversation(String deviceName, String udid) {

		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentNewGroupChatPage.clickOnMuteOrUnmuteConversation();

		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 15, description = "ClearConversation")
	public void clickOnClearConversation(String deviceName, String udid) {

		logger.info("Starting of clickOnClearConversation method");

		studentNewGroupChatPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 16, description = "GroupInformation")
	public void clickOnGroupInformation(String deviceName, String udid) {

		logger.info("Starting of clickOnGroupInformation method");

		studentNewGroupChatPage.clickOnGroupInformation();

		logger.info("Ending of clickOnGroupInformation method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 17, description = "ReportConversation")
	public void clickOnReportConversation(String deviceName, String udid) {

		logger.info("Starting of clickOnReportConversation method");

		studentNewGroupChatPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 18, description = "DeleteGroup")
	public void clickOnDeleteGroup(String deviceName, String udid) {

		logger.info("Starting of clickOnDeleteGroup method");

		studentNewGroupChatPage.clickOnDeleteGroup();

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
