package com.classplusapp.mobile.chat.tests.student;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.StudentLoginPage;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentInNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.student.StudentNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.NewGroupChatPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest.SCREEN_ID;
import com.classplusapp.vo.MobileConfigurationVO;

public class BiDirectionalNewGroupChatTest  extends BaseMobileAutomationTest {
	
	public static final Logger logger = Logger.getLogger(BiDirectionalNewGroupChatTest.class.getName());

	private StudentLoginPage studentLoginPage = null;
	private StudentLoginPage student1LoginPage = null;
	private StudentNewGroupChatPage studentNewGroupChatPage = null;
	private StudentInNewGroupChatPage studentInNewGroupChatPage = null;
	
	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2)throws Exception {
		logger.info("Starting of initClass method in NewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,platformVersion2);
		
		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);
		
		this.studentLoginPage = new StudentLoginPage(this.getMobileDriver(udid1));
		this.student1LoginPage = new StudentLoginPage(this.getMobileDriver(udid2));
		this.studentNewGroupChatPage = new StudentNewGroupChatPage(this.getMobileDriver(udid1));
		this.studentInNewGroupChatPage =new StudentInNewGroupChatPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}

	@Test(priority = 1, description = "Click On clickOnInformationIcon  at Student1 Page")
	public void clickOnInformationIconStudent1End() {
		logger.info("Starting of  method clickOnInformationIcon");

		studentLoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}

	@Test(priority = 2, description = "Click On clickOnInformationIcon at Student2 page")
	public void clickOnInformationIconStudent2End() {
		logger.info("Starting of  method clickOnInformationIcon");

		student1LoginPage.clickOnInformationIcon();
		
		logger.info("Ending of clickOnInformationIcon method");
	}
	
	@Test(priority = 3, description = "Click On clickOnChangeEvironment at Student1 Page")
	public void clickOnChangeEnvironmentStudent1End() {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		studentLoginPage.clickOnChangeEnvironment();
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Test(priority = 4, description = "Click On clickOnChangeEvironment at Student2 Page")
	public void clickOnChangeEnvironmentStudent2End() {
		logger.info("Starting of  method clickOnChanTutorEndgeEnvironment");

		student1LoginPage.clickOnChangeEnvironment();
		
		logger.info("Ending of clickOnChangeEnvironment method");
	}
	
	@Test(priority = 5, description = "Set Mobile number to Student1 Page")
	public void loginWithMobileNumberStudent1End() {
		logger.info("Starting of login method");

		studentLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student1.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}
	
	@Test(priority = 6, description = "Set Mobile number at Student2 Page")
	public void loginWithMobileNumberStudent2End() {
		logger.info("Starting of login method");

		student1LoginPage.setMobileNumber(testDataProp.getProperty("login.chats.student2.mobile.number"));

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Test(priority = 7, description = "Verify your Mobile Number at Student1 Page")
	public void verifyOTPStudent1End() {
		logger.info("Starting of verifyOTP method");

		studentLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Test(priority = 8, description = "Verify your Mobile Number at Student2 Page")
	public void verifyOTPStudent2End() {
		logger.info("Starting of verifyOTP method");

		student1LoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.student.otp"));

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}
	
	@Test(priority = 9, description = "Click on Chats at Student1 Page ")
	public void clickOnChatsStudent1End() {
		logger.info("Starting of clickOnChats method");

		studentNewGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Test(priority = 10, description = "Click On MoreOptionsIcon at Student1 Page")
	public void clickOnMoreOptionsIcon() {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		studentNewGroupChatPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}

	@Test(priority = 11, description = "Click on NewGroupChat in Student1 Page")
	public void clickOnNewGroupChat() {
		logger.info("Starting of clickOnNewGroupChat method");

		studentNewGroupChatPage.clickOnNewGroupChat();

		logger.info("Ending of clickOnNewGroupChat method");
	}
	
	@Test(priority = 12, description = "Add Participants in a Group")
	public void clickOnAddParticipant() {
		logger.info("Starting of clickOnAddParticipant method");

		studentNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty("search.studentName.for.newGroupChat.student1"),testDataProp.getProperty("search.studentName.for.newGroupChat.student2"));
		
		logger.info("Ending of clickOnAddParticipant method");
	}

	@Test(priority = 13, description = "click on Next Button")
	public void clickOnNextButton() {
		logger.info("Starting of clickOnNextButton method");

		studentNewGroupChatPage.clickOnNextButton();

		logger.info("Ending of clickOnNextButton method");
	}
	
	@Test(priority = 14, description = "Enter Group Name")
	public void clickOnEnterGroupName() {
		logger.info("Starting of clickOnEnterGroupName method");

		studentNewGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty("enter.group.name.for.studentCreatedNewGroupChat"));

		logger.info("Ending of clickOnEnterGroupName method");
	}

	@Test(priority = 15, description = "Group Created by Student")
	public void clickOnCreateGroup() {
		logger.info("Starting of clickOnCreateGroup method");

		studentNewGroupChatPage.clickOnCreateGroup();

		logger.info("Ending of clickOnCreateGroup method");
	}
	
	@Test(priority = 16, description = "ReportConversation in a Group  by Student1")
	public void clickOnReportConversation() {
		logger.info("Starting of clickOnReportConversation method");

		studentNewGroupChatPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Send Text Message in a Group by Student1")
	public void clickOnSendTextMessageInGroup1() {
		logger.info("Starting of clickOnSendTextMessage method");

		studentNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student1"));
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	@Test(priority = 18, description = "Click on Chats at Student Page")
	public void clickOnChatsStudent2End() {
		logger.info("Starting of clickOnChats method");

		studentInNewGroupChatPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Test(priority = 19, description = "Click on NewGroupChat created by Tutor")
	public void clickOnNewGroupChatCreatedByStudent() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Test(priority = 20, description = "Send Text Message in a Group by Student")
	public void clickOnSendTextMessageInGroup() {
		logger.info("Starting of clickOnSendTextMessage method");

		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student2"));
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	@Test(priority = 21, description = "Tutor tries to Attach Document File to Specific Student")
	public void clickOnAttachDocumentFileToStudent2() {
		logger.info("Starting of clickOnAttachDocumentFile method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnAttachDocumentFile();
		studentNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	@Test(priority = 22, description = "Student1 tries to Attach Document File to Specific Tutor")
	public void clickOnAttachDocumentFileToStudent1() {
		logger.info("Starting of clickOnAttachDocumentFile method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnAttachDocumentFile();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}
	
	@Test(priority = 23, description = "Student2 tries to Attach Image File to Specific Student")
	public void clickOnAttachImageFileToStudent2() {
		logger.info("Starting of clickOnAttachImageFile method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnAttachImageFile();
		studentNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");
	}
 
	@Test(priority = 24, description = "Student tries to Attach Image File to Specific Tutor")
	public void clickOnAttachImageFileToStudent1() {
		logger.info("Starting of clickOnAttachImageFile method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnAttachImageFile();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");
	}

	@Test(priority = 25, description = "Tutor tries to Attach Audio File to Specific Student")
	public void clickOnAudioRecordButtonToStudent2() {
		logger.info("Starting of clickOnAudioRecordButton method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnAudioRecordButton();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	@Test(priority = 26, description = "Student tries to Attach Audio File to Specific Tutor")
	public void clickOnAudioRecordButtonToStudent1() {
		logger.info("Starting of clickOnAudioRecordButton method");
	
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnAudioRecordButton();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 27, description = "Tutor tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudent1Page(String deviceName1, String udid1) {
		logger.info("Starting of clickOnCancelButton method");
		
		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnCancelButton();
		studentNewGroupChatPage.clickOnBackIcon();
	
		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Test(priority = 28, description = "Student tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudentPage2() {
		logger.info("Starting of clickOnCancelButton method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnCancelButton();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	@Test(priority = 29, description = "Student tries to MuteConversation in Group Participants")
	public void clickOnMuteConversation() {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnMuteOrUnmuteConversation();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}

	@Test(priority = 30, description = "Click on NewGroupChat Group Message Card to send message while mute conversation by Student")
	public void clickOnSpecificStudent2MessageCard1() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 31, description = "Student1 tries to UnmuteConversation in Group Participants")
	public void clickOnUnmuteConversation() {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method"); 

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnMuteOrUnmuteConversation();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}

	@Test(priority = 32, description = "Click on NewGroupChat Group Message Card to send message while Unmute conversation by Student")
	public void clickOnSpecificStudent2MessageCard2() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}

	@Test(priority = 33, description = "Student tries to TurnOffReplies in Group Participants")
	public void clickOnTurnOffReplies() {
		logger.info("Starting of clickOnTurnOffReplies method");
		
		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnTurnOffOnReplies();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOffReplies method");
	}
	
	@Test(priority = 34, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned off ")
	public void clickOnSpecificStudent2rMessageCard3() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	
	@Test(priority = 35, description = "Tutor tries to TurnOnReplies in Group Participants")
	public void clickOnTurnOnReplies() {
		logger.info("Starting of clickOnTurnOnReplies method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnTurnOffOnReplies();
		studentNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnTurnOnReplies method");
	}
	

	@Test(priority = 36, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard4() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}	

	@Test(priority = 37, description = "Click On GroupInformation by Tutor")
	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		studentNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentNewGroupChatPage.clickOnGroupInformation();
		
		logger.info("Ending of clickOnGroupInformation method");
	}

	@Test(priority = 38, description = "Tutor tries to Edit Group Name with new ones")
	public void clickOnEditGroupName() {
		logger.info("Starting of clickOnGroupInformation method");

		studentNewGroupChatPage.clickOnEditGroupName(testDataProp.getProperty("edit.groupName.with.newGroupName.studentEnd"));
		
		logger.info("Ending of clickOnGroupInformation method");
	}

	@Test(priority = 39, description = "Search Participant For TurnOffReplies")
	public void clickOnSearchParticipant() {
		logger.info("Starting of clickOnSearchParticipant method");

		studentNewGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty("search.studentName.for.newGroupChat.student1"));
		
		logger.info("Ending of clickOnSearchParticipant method");
	}
	
	@Test(priority = 40, description = "Tutor tries to TurnOffReplies In Group information")
	public void clickOnTurnOffRepliesParticipant() {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		studentNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
		
		logger.info("Ending of clickOnTurnOffReplies method");
	}
	
	@Test(priority = 41, description = "Click on NewGroupChat Group Message  Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard5() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}	
	
	@Test(priority = 42, description = "Tutor tries to TurnOnReplies In Group information")
	public void clickOnTurnOnRepliesParticipant() {
		logger.info("Starting of clickOnTurnOffReplies method");
	
		studentNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
		studentNewGroupChatPage.clickOnBackIconInGroup();
		
		logger.info("Ending of clickOnTurnOffReplies method");
	}

	@Test(priority = 43, description = "Click on NewGroupChat Group Message Card to chech whether replies are turned on")
	public void clickOnSpecificTutorMessageCard6() {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByStudent();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}	
	
	@Test(priority = 44, description = "ClearConversation in a Group  by Tutor")
	public void clickOnClearConversation() {
		logger.info("Starting of clickOnClearConversation method");

		studentNewGroupChatPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");
	}
	
	@Test(priority = 45, description = "Tutor tries to DeleteGroup")
	public void clickOnDeleteGroup() {
		logger.info("Starting of clickOnDeleteGroup method");

		studentNewGroupChatPage.clickOnDeleteGroup();

		logger.info("Ending of clickOnDeleteGroup method");
	}

	@Test(priority = 46, description = "Student tries to confirm by clicking ok button to DeleteGroup")
	public void clickOnDeleteConversationStudentEnd(){
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		studentInNewGroupChatPage.clickOnDeleteConversation();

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
