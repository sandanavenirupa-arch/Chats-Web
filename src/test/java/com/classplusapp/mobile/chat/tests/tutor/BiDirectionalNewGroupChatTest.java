package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentInTutorCreatedNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.tutor.NewGroupChatPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats")
@Feature("New group chat")
public class BiDirectionalNewGroupChatTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(BiDirectionalNewGroupChatTest.class.getName());
	
	private LoginPage tutorLoginPage,studentLoginPage = null;
	private NewGroupChatPage newGroupChatPage = null;
	private StudentInTutorCreatedNewGroupChatPage studentInNewGroupChatPage = null;

	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2)throws Exception {
		logger.info("Starting of initClass method in NewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,platformVersion2);
		
		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);
	
		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.studentLoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.newGroupChatPage = new NewGroupChatPage(this.getMobileDriver(udid1));
		this.studentInNewGroupChatPage =new StudentInTutorCreatedNewGroupChatPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}
	
	@Test(priority = 1, description = "Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Change Environment in CLP-Staging.")
	@Story(" Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		tutorLoginPage.clickOnInformationIcon();

		// Assertion for 1-clp.staging Page Title
		String lblClpStaging = tutorLoginPage.assertChangeEnvironment();
		Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));

		studentLoginPage.clickOnInformationIcon();

		// Assertion for 1-clp.staging Page Title
		String lblClpStaging1 = tutorLoginPage.assertChangeEnvironment();
		Assert.assertEquals(lblClpStaging1, expectedAssertionsProp.getProperty("1-clp.staging"));

		tutorLoginPage.clickOnChangeEnvironment();

		// Assertion for LoginOrSignUp Page Title
		String lblLoginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
		Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

		studentLoginPage.clickOnChangeEnvironment();

		// Assertion for LoginOrSignUp Page Title
		String lblLoginOrSignUp1 = tutorLoginPage.assertLoginOrSignUp();
		Assert.assertEquals(lblLoginOrSignUp1, expectedAssertionsProp.getProperty("login.or.signup"));

		logger.info("Ending of testChangeEnvironment method");
	}
	
	
	@Parameters({ "tutorNumber","studentNumber"})
	@Test(priority = 2, description = "Set Mobile Number in Login or SignUp.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Set Mobile Number in Login or SignUp.") 
	@Story(" Set Mobile Number in Login or SignUp.")
	public void testLoginWithValidNumber(String tutorNumber,String studentNumber) {
		logger.info("Starting of testLoginWithValidNumber method");

		tutorLoginPage.setMobileNumber(tutorNumber);
		
		//Assertion for Verify Your Mobile Number Page Title
		String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
		Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
		
		studentLoginPage.setMobileNumber(studentNumber);
		
		//Assertion for Verify Your Mobile Number Page Title
		String lblverifyNumber1 = tutorLoginPage.assertVerifyYourMobileNumber();
		Assert.assertEquals(lblverifyNumber1, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));


		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({"otp"})
	@Test(priority = 3, description = "Verify OTP.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify OTP.") 
	@Story(" Verify OTP.")
	public void testVerifyOTP(String otp) {
		logger.info("Starting of testOTPVerify method");

		tutorLoginPage.verifyYourMobileNumberPage(otp);

		//Assertion for CongratesInfo PopUp  Page Info
		String lblCongratesInfoPopUp = tutorLoginPage.assertCongratesPopup();
		Assert.assertEquals(lblCongratesInfoPopUp, expectedAssertionsProp.getProperty("congratesInfo.popup"));
		
		tutorLoginPage.clickOnCloseButton();
		
		//Assertion for btnClose in PopUp Page Info
		String btnClose1=tutorLoginPage.assertCloseButton();
		Assert.assertEquals(btnClose1,expectedAssertionsProp.getProperty("homePage.title"));
		
		studentLoginPage.verifyYourMobileNumberPage(otp);
		
		//Assertion for btnClose in PopUp Page Info
		String btnClose=tutorLoginPage.assertCloseButton();
		Assert.assertEquals(btnClose,expectedAssertionsProp.getProperty("homePage.title"));
				
		logger.info("Ending of testOTPVerify method");
	}
	
	@Test(priority = 4, description = "Verify Chats in Home Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.") 
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testChatsBottomNavigationIcon method");
		
		newGroupChatPage.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
		String lblChats=newGroupChatPage.assertChatsButton();
		Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		studentInNewGroupChatPage.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
		String lblChats1=studentInNewGroupChatPage.assertChatsButton();
		Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		logger.info("Ending of testChatsBottomNavigationIcon method");
	}
	
	@Test(priority = 5, description = "Verify New Group Chat in More Options")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify New Group Chat in More Options.") 
	@Story(" Verify New Group Chat.")
	public void testNewGroupChat() {
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnMoreOptionsIcon();
		newGroupChatPage.clickOnNewGroupChat();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 6, description = "Verify AddParticipants to a New Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify AddParticipants to a New Group Chat.") 
	@Story(" Verify AddParticipants.")
	public void testAddParticipants() {
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnFiltersIcon();
		newGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty("search.studentName"));
		newGroupChatPage.clickOnNextButton();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 7, description = "Verify Creation of New Group Chat by Tutor")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Creation of New Group Chat by Tutor.") 
	@Story(" Verify Crete New Group Chat.")
	public void testCreateNewGroupChat() {
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty("enter.group.name.by.tutor"));
		//Assertion for label Chats in Home Page

		newGroupChatPage.clickOnCreateGroup();
		
		logger.info("Ending of testNewGroupChat method");
	}
		
	@Test(priority = 8, description = "Verify Report Conversation in New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify ReportConversation in NewGroupChat Page.") 
	@Story(" Verify Report Conversation.")
	public void testReportConversation() {
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnReportConversation();
		
		logger.info("Ending of testNewGroupChat method");
	}
		
	@Test(priority = 9, description = "Verify Tutor can able to send messages in New Group Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to send messages in New Group Chat Page.") 
	@Story(" Verify Send Message By Tutor.")
	public void testSendMessageByTutor() {
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Tutor"));
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
		//assertion for received messages
	@Test(priority = 10, description = "Verify Student can able to send messages in New Group Chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student can able to send messages in New Group Chat Page.") 
	@Story(" Verify Send Message By Student.")
	public void testSendMessageByStudent(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student"));
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 11, description = "Verify Tutor can able to send Document in New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Tutor can able to send Document in New Group Chat Page.") 
	@Story(" Verify Attach DocumentFile By Tutor.")
	public void testAttachDocumentFileByTutor(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnAttachDocumentFile();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 12, description = "Verify Student can able to send Document in New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Document in New Group Chat Page.") 
	@Story(" Verify AttachDocument File By Student.")
	public void testAttachDocumentFileByStudent(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnAttachDocumentFile();
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 13, description = "Verify Tutor can able to send Image in New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Image in New Group Chat Page.") 
	@Story(" Verify AttachImage File By Tutor.")
	public void testAttachImageFileByTutor(){
		logger.info("Starting of testNewGroupChat method");
	
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnAttachImageFile();
		newGroupChatPage.clickOnBackIcon();

		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 14, description = "Verify Student can able to send Image File in New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Image File in New Group Chat Page.") 
	@Story(" Verify Attach ImageFile By Student.")
	public void testAttachImageFileByStudent(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnAttachImageFile();
		studentInNewGroupChatPage.clickOnBackIcon();

		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 15, description = "Verify Tutor can able to send Document File in New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to send Document File in New Group Chat Page") 
	@Story(" Verify Attach AudioFile By Tutor.")
	public void testAttachAudioFileByTutor(){
		logger.info("Starting of testNewGroupChat method");
	
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnAudioRecordButton();
		newGroupChatPage.clickOnBackIcon();

		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 16, description = "Verify Student can able to send Audio File in New Group Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to send Audio File in New Group Chat Pagee.") 
	@Story(" Verify Attach AudioFile By Student.")
	public void testAttachAudioFileByStudent(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnAudioRecordButton();
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 17, description = "Verify Tutor can able to Mute Conversation for a NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute Conversation for a NewGroupChat.") 
	@Story(" Verify MuteConversation At TutorEnd.")
	public void testMuteConversationAtTutorEnd(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnMuteOrUnmuteConversation();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 18, description = "Validating the Mute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message in a group.") 
	@Story(" Verify Validate Mute Conversation.")
	public void testValidateMuteConversation(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 19, description = "Verify Tutor can able to UnMute Conversation for a NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to UnMute Conversation for a NewGroupChat.") 
	@Story(" Verify UnMute Conversation At Tutor End.")
	public void testUnMuteConversationAtTutorEnd(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnMuteOrUnmuteConversation();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 20, description = "Validating the UnMute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in a group.") 
	@Story(" Verify Validate UnMuteConversation.")
	public void testValidateUnMuteConversation(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 21, description = "Verify Tutor can able to TurnOffReplies to NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOffReplies to NewGroupChat.") 
	@Story(" Verify TurnOffReplies.")
	public void testTurnOffReplies(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnTurnOffOnReplies();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 22, description = "Validating the TurnOffReplies by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the TurnOffReplies by sending message in a group.") 
	@Story(" Verify Validate TurnOffReplies.")
	public void testValidateTurnOffReplies(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 23, description = "Verify Tutor can able to TurnOnReplies to NewGroupChat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies to NewGroupChat.") 
	@Story(" Verify TurnOnReplies.")
	public void testTurnOnReplies(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnTurnOffOnReplies();
		newGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 24, description = "Validating the TurnOffReplies by sending message in a group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:  Validating the TurnOffReplies by sending message in a group..") 
	@Story(" Verify Validate TurnOnReplies.")
	public void testValidateTurnOnReplies(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}

	@Test(priority = 25, description = "Verify Tutor can able to view Group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to view Group Information.") 
	@Story(" Verify Group Information.")
	public void testGroupInformation(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnNewGroupChatCreatedByTutor();
		newGroupChatPage.clickOnGroupInformation();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 26, description = "Verify Tutor can able to edit the group name")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to edit the group name.") 
	@Story(" Verify Edit GroupName.")
	public void testEditGroupName(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnEditGroupName(testDataProp.getProperty("edit.groupName.with.newGroupName"));
		
		logger.info("Ending of testNewGroupChat method");
	}

	@Test(priority = 27, description = "Verify Tutor can able to search a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to search a participant in group Information.") 
	@Story(" Verify Search Participant in Group Information.")
	public void testSearchParticipantInGroupInformation(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty("search.For.Participant"));
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 28, description = "Verify Tutor can able to TurnOffReplies for a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to TurnOffReplies for a participant in group Information.") 
	@Story(" Verify Individual TurnOffReplies Participant.")
	public void testIndividualTurnOffRepliesParticipant(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnIndividualTurnOffOnReplies();
		
		logger.info("Ending of testNewGroupChat method");
	}

	@Test(priority = 29, description = "Validating  Individual TurnOffReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating  Individual TurnOffReplies by sending messages in Group Chat.") 
	@Story(" Validate Individual TurnOffReplies Participant.")
	public void testValidateIndividualTurnOffRepliesParticipant(){
		logger.info("Starting of testNewGroupChat method");
		
		studentInNewGroupChatPage.clickOnNewGroupChatNameCreatedByTutor();
		studentInNewGroupChatPage.clickOnBackIcon();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 30, description = "Verify Tutor can able to TurnOnReplies for a participant in group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to TurnOnReplies for a participant in group Information.") 
	@Story(" Verify Individual TurnOnReplies Participant.")
	public void testIndividualTurnOnRepliesParticipant(){
		logger.info("Starting of testNewGroupChat method");
		
		newGroupChatPage.clickOnIndividualTurnOffOnReplies();
		newGroupChatPage.clickOnBackIconInGroup();
		
		logger.info("Ending of testNewGroupChat method");
	}

	@Test(priority = 31, description = "Validating  Individual TurnOnReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating  Individual TurnOnReplies by sending messages in Group Chat.") 
	@Story(" Validate Individual TurnOnReplies Participant.")
	public void testValidateIndividualTurnOnRepliesParticipant(){
		logger.info("Starting of testNewGroupChat method");
	
		studentInNewGroupChatPage.clickOnNewGroupChatNameCreatedByTutor();
		studentInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 32, description = "Verify Tutor can able to Cleat conversation in NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Cleat conversation in NewGroupChat\".") 
	@Story(" Verify Clear Conversation.")
	public void testClearConversation(){
		logger.info("Starting of testNewGroupChat method");
	
		newGroupChatPage.clickOnClearConversation();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 33, description = "Verify Tutor can able to Delete conversation in New Group Chat\"")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Tutor can able to Delete conversation in New Group Chat\".") 
	@Story(" Verify Delete Group.")
	public void testDeleteGroup(){
		logger.info("Starting of testNewGroupChat method");
	
		newGroupChatPage.clickOnDeleteGroup();
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 34, description = "Verify Student can able to accept for deleting the conversation in New Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student can able to accept for deleting the conversation in New Group Chat.") 
	@Story(" Verify Delete Conversation At Student End.")
	public void testDeleteConversationAtStudentEnd(){
		logger.info("Starting of testNewGroupChat method");
	
		studentInNewGroupChatPage.clickOnDeleteConversationStudentEnd();

		logger.info("Ending of testNewGroupChat method");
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
