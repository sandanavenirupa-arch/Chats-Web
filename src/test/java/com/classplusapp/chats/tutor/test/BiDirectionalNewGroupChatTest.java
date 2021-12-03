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
import com.classplusapp.chats.login.test.BaseMobileAutomationTest.SCREEN_ID;

import com.classplusapp.chats.student.pages.StudentInTutorCreatedNewGroupChatPage;
import com.classplusapp.chats.tutor.pages.NewGroupChatPage;
import com.classplusapp.vo.MobileConfigurationVO;

public class BiDirectionalNewGroupChatTest extends BaseMobileAutomationTest {
	
	private TutorLoginPage tutorLoginPage = null;
	
	private StudentLoginPage studentLoginPage = null;
	
	private NewGroupChatPage newGroupChatPage = null;
	
	private StudentInTutorCreatedNewGroupChatPage studentInNewGroupChatPage = null;

	public static final Logger logger = Logger.getLogger(BiDirectionalNewGroupChatTest.class.getName());

	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2)
			throws Exception {

		logger.info("Starting of initClass method in NewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,
				platformVersion1);
		

		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,
				platformVersion2);
		
		this.initMobileDriver(mobileConfigurationVO1);
		
		this.initMobileDriver(mobileConfigurationVO2);
	
		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid1));
		
		this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid2));
		
		this.newGroupChatPage = new NewGroupChatPage(this.getMobileDriver(udid1));
		
		this.studentInNewGroupChatPage =new StudentInTutorCreatedNewGroupChatPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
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

		newGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 12, description = "Click On MoreOptionsIcon at Tutor Page")
	public void clickOnMoreOptionsIcon(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		newGroupChatPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 13, description = "Click on NewGroupChat in tutor Page")
	public void clickOnNewGroupChat(String deviceName1, String udid1) {

		logger.info("Starting of clickOnNewGroupChat method");

		newGroupChatPage.clickOnNewGroupChat();

		logger.info("Ending of clickOnNewGroupChat method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 14, description = "Click On FiltersIcon to add in Group at Tutor Page")
	public void clickOnFiltersIcon(String deviceName1, String udid1) {
		logger.info("Starting of clickOnFiltersIcon method");

		newGroupChatPage.clickOnFiltersIcon();

		logger.info("Ending of clickOnFiltersIcon method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 15, description = "Add Participants in a Group")
	public void clickOnAddParticipant(String deviceName1, String udid1) {

		logger.info("Starting of clickOnAddParticipant method");

		newGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty("search.studentName"));

		logger.info("Ending of clickOnAddParticipant method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 16, description = "click on Next Button")
	public void clickOnNextButton(String deviceName1, String udid1) {

		logger.info("Starting of clickOnNextButton method");

		newGroupChatPage.clickOnNextButton();

		logger.info("Ending of clickOnNextButton method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Enter Group Name")
	public void clickOnEnterGroupName(String deviceName1, String udid1) {

		logger.info("Starting of clickOnEnterGroupName method");

		newGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty("enter.group.name.by.tutor"));

		logger.info("Ending of clickOnEnterGroupName method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 18, description = "Group Created by Tutor")
	public void clickOnCreateGroup(String deviceName1, String udid1) {

		logger.info("Starting of clickOnCreateGroup method");

		newGroupChatPage.clickOnCreateGroup();

		logger.info("Ending of clickOnCreateGroup method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 19, description = "ReportConversation in a Group  by Tutor")
	public void clickOnReportConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnReportConversation method");

		newGroupChatPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 20, description = "Send Text Message in a Group by Tutor")
	public void clickOnSendTextMessageInGroupTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSendTextMessage method");

		newGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Tutor"));
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 21, description = "Click on Chats at Student Page")
	public void clickOnChatsStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnChats method");

		studentInNewGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 22, description = "Click on NewGroupChat created by Tutor")
	public void clickOnNewGroupChatCreatedByTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 23, description = "Send Text Message in a Group by Student")
	public void clickOnSendTextMessageInGroup(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSendTextMessage method");

		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student"));
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 24, description = "Tutor tries to Attach Document File to Specific Student")
	public void clickOnAttachDocumentFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnAttachDocumentFile();
		newGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 25, description = "Student tries to Attach Document File to Specific Tutor")
	public void clickOnAttachDocumentFileToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnAttachDocumentFile();
		studentInNewGroupChatPage.clickOnBackIcon();


		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 26, description = "Tutor tries to Attach Image File to Specific Student")
	public void clickOnAttachImageFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnAttachImageFile();
		newGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");

	}
 

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 27, description = "Student tries to Attach Image File to Specific Tutor")
	public void clickOnAttachImageFileToTutor(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnAttachImageFile();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 28, description = "Tutor tries to Attach Audio File to Specific Student")
	public void clickOnAudioRecordButtonToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAudioRecordButton method");

		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnAudioRecordButton();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnAudioRecordButton method");

	}
	

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 29, description = "Student tries to Attach Audio File to Specific Tutor")
	public void clickOnAudioRecordButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAudioRecordButton method");
	
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnAudioRecordButton();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAudioRecordButton method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 30, description = "Tutor tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudentPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnCancelButton method");
		
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnCancelButton();
		newGroupChatPage.clickOnBackIcon();
		

		logger.info("Ending of clickOnCancelButton method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 31, description = "Student tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnCancelButton method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnCancelButton();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnCancelButton method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 32, description = "Tutor tries to MuteConversation in Group Participants")
	public void clickOnMuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnMuteOrUnmuteConversation();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 33, description = "Click on NewGroupChat Group Message Card to send message while mute conversation by Student")
	public void clickOnSpecificTutorMessageCard1(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 34, description = "Tutor tries to UnmuteConversation in Group Participants")
	public void clickOnUnmuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method"); 

		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnMuteOrUnmuteConversation();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 35, description = "Click on NewGroupChat Group Message Card to send message while Unmute conversation by Student")
	public void clickOnSpecificTutorMessageCard2(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 36, description = "Tutor tries to TurnOffReplies in Group Participants")
	public void clickOnTurnOffReplies(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
		
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnTurnOffOnReplies();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 37, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned off ")
	public void clickOnSpecificTutorMessageCard3(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 38, description = "Tutor tries to TurnOnReplies in Group Participants")
	public void clickOnTurnOnReplies(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOnReplies method");

		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnTurnOffOnReplies();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOnReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 39, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard4(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 40, description = "Click On GroupInformation by Tutor")
	public void clickOnGroupInformation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnGroupInformation method");

		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnGroupInformation();
		
		logger.info("Ending of clickOnGroupInformation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 41, description = "Tutor tries to Edit Group Name with new ones")
	public void clickOnEditGroupName(String deviceName1, String udid1) {
		logger.info("Starting of clickOnGroupInformation method");

		newGroupChatPage.clickOnEditGroupName(testDataProp.getProperty("edit.groupName.with.newGroupName"));
		
		logger.info("Ending of clickOnGroupInformation method");

	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 42, description = "Search Participant For TurnOffReplies")
	public void clickOnSearchParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSearchParticipant method");

		newGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty("search.For.Participant"));
		
		logger.info("Ending of clickOnSearchParticipant method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 43, description = "Tutor tries to TurnOffReplies In Group information")
	public void clickOnTurnOffRepliesParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		newGroupChatPage.clickOnIndividualTurnOffOnReplies();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 44, description = "Click on NewGroupChat Group Message  Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard5(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatNameCreatedByTutor();
		//studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOff.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 45, description = "Tutor tries to TurnOnReplies In Group information")
	public void clickOnTurnOnRepliesParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		newGroupChatPage.clickOnIndividualTurnOffOnReplies();
		newGroupChatPage.clickOnBackIconInGroup();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 46, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard6(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatNameCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 47, description = "ClearConversation in a Group  by Tutor")
	public void clickOnClearConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClearConversation method");

		newGroupChatPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 48, description = "Tutor tries to DeleteGroup")
	public void clickOnDeleteGroup(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDeleteGroup method");

		newGroupChatPage.clickOnDeleteGroup();

		logger.info("Ending of clickOnDeleteGroup method");
		
	}
		

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 49, description = "Student tries to confirm by clicking ok button to DeleteGroup")
	public void clickOnDeleteConversationStudentEnd(String deviceName2, String udid2){
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		studentInNewGroupChatPage.clickOnDeleteConversationStudentEnd();

		logger.info("Ending of clickOnDeleteConversation method");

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

/*	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 31, description = "clickOnRemoveParticipant")
	public void clickOnRemoveParticipant(String deviceName2, String udid2) {
		logger.info("Starting of clickOnRemoveParticipant method");

		newGroupChatPage.clickOnRemoveParticipant();
		newGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnRemoveParticipant method");

	}	
	
	*/
}
