package com.classplusapp.mobile.chat.tests.faculty;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.FacultyLoginPage;
import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.login.TutorLoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentInNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.student.StudentInTutorCreatedNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.student.StudentNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.NewGroupChatPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import com.cllassplusapp.mobile.chat.pages.faculty.FacultyNewGroupChatPage;

public class BiDirectionalNewGroupChatTest extends BaseMobileAutomationTest {
	
	private FacultyLoginPage  faculty1LoginPage= null;
	
	private FacultyLoginPage  faculty2LoginPage= null;
	
	private FacultyNewGroupChatPage facultyNewGroupChatPage = null;
	
	private FacultyNewGroupChatPage facultyInNewGroupChatPage = null;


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
	
		this.faculty1LoginPage = new FacultyLoginPage(this.getMobileDriver(udid1));
		
		this.faculty2LoginPage = new FacultyLoginPage(this.getMobileDriver(udid2));
		
		this.facultyNewGroupChatPage = new FacultyNewGroupChatPage(this.getMobileDriver(udid1));
		
		this.facultyInNewGroupChatPage =new FacultyNewGroupChatPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 1, description = "Click on None Of The Above Popup at Tutor Page")
	public void noneOfTheAboveopupTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of noneOfTheAbovePopup method");

		faculty1LoginPage.clickOnNoneOfTheAbove();

		logger.info("Ending of noneOfTheAbovePopup method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
//	@Test(priority = 2, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopupStudentrEnd(String deviceName2, String udid2) {
		logger.info("Starting of noneOfTheAbovePopup method");

		faculty2LoginPage.clickOnNoneOfTheAbove();

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon  at Tutor Page")
	public void clickOnInformationIconTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnInformationIcon");

		faculty1LoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 3, description = "Click On clickOnInformationIcon at StudentPage")
	public void clickOnInformationIconStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnInformationIcon");

		faculty2LoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 4, description = "Click On clickOnChangeEvironment at Tutor Page")
	public void clickOnChangeEnvironmentTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		faculty1LoginPage.clickOnChangeEnvironment();
		this.noneOfTheAboveopupTutorEnd(deviceName1, udid1);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 5, description = "Click On clickOnChangeEvironment at Student Page")
	public void clickOnChangeEnvironmentStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		faculty2LoginPage.clickOnChangeEnvironment();
		//this.noneOfTheAbovePopupStudentrEnd(deviceName2, udid2);
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 6, description = "Set Mobile number atTutor Page")
	public void loginWithMobileNumberTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of login method");

		faculty1LoginPage.setMobileNumber(testDataProp.getProperty("login.chats.faculty.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 7, description = "Set Mobile number at Student Page")
	public void loginWithMobileNumberStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of login method");

		faculty2LoginPage.setMobileNumber(testDataProp.getProperty("login.chats.faculty1.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 8, description = "Verify your Mobile Number at Tutor Page")
	public void verifyOTPTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of verifyOTP method");

		faculty1LoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.faculty.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 9, description = "Verify your Mobile Number at Student Page")
	public void verifyOTPStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of verifyOTP method");

		faculty2LoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.faculty.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 11, description = "Click on Chats at Tutor Page ")
	public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnChats method");

		facultyNewGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 12, description = "Click On MoreOptionsIcon at Tutor Page")
	public void clickOnMoreOptionsIcon(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		facultyNewGroupChatPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 13, description = "Click on NewGroupChat in tutor Page")
	public void clickOnNewGroupChat(String deviceName1, String udid1) {

		logger.info("Starting of clickOnNewGroupChat method");

		facultyNewGroupChatPage.clickOnNewGroupChat();

		logger.info("Ending of clickOnNewGroupChat method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 15, description = "Add Participants in a Group")
	public void clickOnAddParticipant(String deviceName1, String udid1) {

		logger.info("Starting of clickOnAddParticipant method");

		facultyNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty("search.facultyName.for.newGroupChat.faculty1"),testDataProp.getProperty("search.facultyName.for.newGroupChat.faculty2"));

		logger.info("Ending of clickOnAddParticipant method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 16, description = "click on Next Button")
	public void clickOnNextButton(String deviceName1, String udid1) {

		logger.info("Starting of clickOnNextButton method");

		facultyNewGroupChatPage.clickOnNextButton();

		logger.info("Ending of clickOnNextButton method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Enter Group Name")
	public void clickOnEnterGroupName(String deviceName1, String udid1) {

		logger.info("Starting of clickOnEnterGroupName method");

		facultyNewGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty("enter.group.name.by.faculty"));

		logger.info("Ending of clickOnEnterGroupName method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 18, description = "Group Created by Tutor")
	public void clickOnCreateGroup(String deviceName1, String udid1) {

		logger.info("Starting of clickOnCreateGroup method");

		facultyNewGroupChatPage.clickOnCreateGroup();

		logger.info("Ending of clickOnCreateGroup method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 19, description = "ReportConversation in a Group  by Tutor")
	public void clickOnReportConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnReportConversation method");

		facultyNewGroupChatPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 20, description = "Send Text Message in a Group by Tutor")
	public void clickOnSendTextMessageInGroupTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSendTextMessage method");

		facultyNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Faculty"));
		facultyNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 21, description = "Click on Chats at Student Page")
	public void clickOnChatsStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnChats method");

		facultyInNewGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 22, description = "Click on NewGroupChat created by Tutor")
	public void clickOnNewGroupChatCreatedByTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 23, description = "Send Text Message in a Group by Student")
	public void clickOnSendTextMessageInGroup(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSendTextMessage method");

		facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.facultyt"));
		facultyInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 24, description = "Tutor tries to Attach Document File to Specific Student")
	public void clickOnAttachDocumentFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnAttachDocumentFile();
		facultyNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 25, description = "Student tries to Attach Document File to Specific Tutor")
	public void clickOnAttachDocumentFileToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnAttachDocumentFile();
		facultyInNewGroupChatPage.clickOnBackIcon();


		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 26, description = "Tutor tries to Attach Image File to Specific Student")
	public void clickOnAttachImageFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnAttachImageFile();
		facultyNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");

	}
 

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 27, description = "Student tries to Attach Image File to Specific Tutor")
	public void clickOnAttachImageFileToTutor(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnAttachImageFile();
		facultyInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 28, description = "Tutor tries to Attach Audio File to Specific Student")
	public void clickOnAudioRecordButtonToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAudioRecordButton method");

		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnAudioRecordButton();
		facultyNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnAudioRecordButton method");

	}
	

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 29, description = "Student tries to Attach Audio File to Specific Tutor")
	public void clickOnAudioRecordButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAudioRecordButton method");
	
		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnAudioRecordButton();
		facultyInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAudioRecordButton method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 30, description = "Tutor tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudentPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnCancelButton method");
		
		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnCancelButton();
		facultyNewGroupChatPage.clickOnBackIcon();
		

		logger.info("Ending of clickOnCancelButton method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 31, description = "Student tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnCancelButton method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnCancelButton();
		facultyInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnCancelButton method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 32, description = "Tutor tries to MuteConversation in Group Participants")
	public void clickOnMuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnMuteOrUnmuteConversation();
		facultyNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 33, description = "Click on NewGroupChat Group Message Card to send message while mute conversation by Student")
	public void clickOnSpecificTutorMessageCard1(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		facultyInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 34, description = "Tutor tries to UnmuteConversation in Group Participants")
	public void clickOnUnmuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method"); 

		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnMuteOrUnmuteConversation();
		facultyNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 35, description = "Click on NewGroupChat Group Message Card to send message while Unmute conversation by Student")
	public void clickOnSpecificTutorMessageCard2(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		facultyInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 36, description = "Tutor tries to TurnOffReplies in Group Participants")
	public void clickOnTurnOffReplies(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
		
		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnTurnOffOnReplies();
		facultyNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 37, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned off ")
	public void clickOnSpecificTutorMessageCard3(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 38, description = "Tutor tries to TurnOnReplies in Group Participants")
	public void clickOnTurnOnReplies(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOnReplies method");

		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnTurnOffOnReplies();
		facultyNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOnReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 39, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard4(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		facultyInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 40, description = "Click On GroupInformation by Tutor")
	public void clickOnGroupInformation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnGroupInformation method");

		facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyNewGroupChatPage.clickOnGroupInformation();
		
		logger.info("Ending of clickOnGroupInformation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 41, description = "Tutor tries to Edit Group Name with new ones")
	public void clickOnEditGroupName(String deviceName1, String udid1) {
		logger.info("Starting of clickOnGroupInformation method");

		facultyNewGroupChatPage.clickOnEditGroupName(testDataProp.getProperty("edit.groupName.with.newGroupName.faculty"));
		
		logger.info("Ending of clickOnGroupInformation method");

	}

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 42, description = "Search Participant For TurnOffReplies")
	public void clickOnSearchParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSearchParticipant method");

		facultyNewGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty("search.For.Participant"));
		
		logger.info("Ending of clickOnSearchParticipant method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 43, description = "Tutor tries to TurnOffReplies In Group information")
	public void clickOnTurnOffRepliesParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		facultyNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 44, description = "Click on NewGroupChat Group Message  Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard5(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 45, description = "Tutor tries to TurnOnReplies In Group information")
	public void clickOnTurnOnRepliesParticipant(String deviceName1, String udid1) {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		facultyNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
		facultyNewGroupChatPage.clickOnBackIconInGroup();
		
		logger.info("Ending of clickOnTurnOffReplies method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 46, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard6(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
		facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 47, description = "ClearConversation in a Group  by Tutor")
	public void clickOnClearConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClearConversation method");

		facultyNewGroupChatPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 48, description = "Tutor tries to DeleteGroup")
	public void clickOnDeleteGroup(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDeleteGroup method");

		facultyNewGroupChatPage.clickOnDeleteGroup();

		logger.info("Ending of clickOnDeleteGroup method");
		
	}
		

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 49, description = "Student tries to confirm by clicking ok button to DeleteGroup")
	public void clickOnDeleteConversationStudentEnd(String deviceName2, String udid2){
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		facultyInNewGroupChatPage.clickOnDeleteConversation();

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