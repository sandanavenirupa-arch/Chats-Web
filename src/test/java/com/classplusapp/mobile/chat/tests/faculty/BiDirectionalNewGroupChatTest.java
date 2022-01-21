package com.classplusapp.mobile.chat.tests.faculty;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.faculty.FacultyInNewGroupPage;
import com.classplusapp.mobile.chat.pages.faculty.FacultyNewGroupChatPage;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats New group chat - Faculty End")
@Feature("New group chat")
public class BiDirectionalNewGroupChatTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(BiDirectionalNewGroupChatTest.class.getName());
	
	private LoginPage  facultyLoginPage,faculty1LoginPage= null;
	private FacultyNewGroupChatPage facultyNewGroupChatPage = null;
	private FacultyInNewGroupPage facultyInNewGroupChatPage = null;

	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initNewGroupChatClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2,String udid2, String platformName2, String platformVersion2)throws Exception {
		logger.info("Starting of initClass method in NewGroupChatTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,platformVersion2);
		
		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);
	
		this.facultyLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.faculty1LoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.facultyNewGroupChatPage = new FacultyNewGroupChatPage(this.getMobileDriver(udid1));
		this.facultyInNewGroupChatPage =new FacultyInNewGroupPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in NewGroupChatTest");
	}
	
	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging.")
	@Story(" Verify Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");
		
		try {
			
			facultyLoginPage.clickOnInformationIcon();
			faculty1LoginPage.clickOnInformationIcon();
			facultyLoginPage.clickOnChangeEnvironment();
			faculty1LoginPage.clickOnChangeEnvironment();
		
		} catch (Exception e) {
			
			Assert.fail("Exception occured while testing  Change Environment : " + e.getMessage());
			logger.error("Error occured while testing Change Environment method");
		}
	
		logger.info("Ending of testChangeEnvironment method");
	}
	
	@Parameters({ "facultyNumber","faculty2Number"})
	@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Login With Valid Number in Login or SignUp.") 
	@Story(" Verify Login With Valid Number in Login or SignUp.")
	public void testLoginWithValidNumber(String facultyNumber,String faculty2Number) {
		logger.info("Starting of testLoginWithValidNumber method");

		try {
			
			facultyLoginPage.setMobileNumber(facultyNumber);
			faculty1LoginPage.setMobileNumber(faculty2Number);
			
		} catch (Exception e) {
			
			Assert.fail("Exception occured while testing  Login With ValidNumber : " + e.getMessage());
			logger.error("Error occured while testing LoginWithValidNumber method",e);
		}
		
		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({"otp"})
	@Test(priority = 3, description = "Verify OTP.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify OTP.") 
	@Story(" Verify OTP.")
	public void testVerifyOTP(String otp){
		logger.info("Starting of testOTPVerify method");

		try {
			
			facultyLoginPage.verifyYourMobileNumberPage(otp);
			faculty1LoginPage.verifyYourMobileNumberPage(otp);
	
		} catch (Exception e) {
			
			Assert.fail("Exception occured while testing Verify OTP : " + e.getMessage());
			logger.error("Error occured while testing  Verify OTP method",e);
		}
		
		logger.info("Ending of testOTPVerify method");
	}
	
	@Test(priority = 4, description = "Verify Chats in Home Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.") 
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChats(){
		logger.info("Starting of testBottomNavigationChats method");
		
		try {
			facultyNewGroupChatPage.clickOnChatsIcon();
			
			facultyInNewGroupChatPage.clickOnChatsIcon();
			
		
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats method",e);
		}
		
		logger.info("Ending of testBottomNavigationChats method");
	}
	
	@Test(priority = 5, description = "Verify New group chat in More Options")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify New group chat in More Options.") 
	@Story(" Verify New group chat.")
	public void testNewGroupChat() {
		logger.info("Starting of testNewGroupChat method");
		
		try {
			facultyNewGroupChatPage.clickOnMoreOptionsIcon();
			facultyNewGroupChatPage.clickOnNewGroupChat();
			
		} catch (Exception e) {
			logger.error("Error occured while testing NewGroupChat",e);
		}
		
		logger.info("Ending of testNewGroupChat method");
	}
	
	@Test(priority = 6, description = "Verify Add Participants to a New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Verify Add Participants to a New group chat.") 
	@Story(" Verify Add Participants.")
	public void testAddParticipants() {
		logger.info("Starting of testAddParticipants method");
		
		try {
		
			facultyNewGroupChatPage.clickOnAddParticipantCheckBox(testDataProp.getProperty("search.facultyName.for.newGroupChat.faculty1"),testDataProp.getProperty("search.facultyName.for.newGroupChat.faculty2"));
			facultyNewGroupChatPage.clickOnNextButton();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Add Participants",e);
		}
		
		logger.info("Ending of testAddParticipants method");
	}
	
	@Test(priority = 7, description = "Verify Creation of New group chat by Tutor")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Creation of New group chat by Tutor.") 
	@Story(" Verify Crete New group chat.")
	public void testCreateNewGroupChat() {
		logger.info("Starting of testCreateNewGroupChat method");
		try {
			facultyNewGroupChatPage.clickOnEnterGroupName(testDataProp.getProperty("enter.group.name.by.faculty"));
			facultyNewGroupChatPage.clickOnCreateGroup();
		} catch (Exception e) {
			logger.error("Error occured while testing Create New Group Chat",e);
		}
		
		logger.info("Ending of testCreateNewGroupChat method");
	}
		
	@Test(priority = 8, description = "Verify Report Conversation in New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Report Conversation in New group chat Page.") 
	@Story(" Verify Report Conversation.")
	public void testReportConversation() {
		logger.info("Starting of testReportConversation method");
		try {
			facultyNewGroupChatPage.clickOnReportConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing Report Conversation",e);
		}
		
		logger.info("Ending of testReportConversation method");
	}
		
	@Test(priority = 9, description = "Verify Faculty1 can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to send messages in New group chat Page.") 
	@Story(" Verify Send Message By Faculty1.")
	public void testSendMessageByFaculty1() {
		logger.info("Starting of testSendMessageByFaculty1 method");
		try {
			facultyNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Tutor"));
			//newGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Tutor",e);
		}
		
		logger.info("Ending of testSendMessageByFaculty1 method");
	}
		
	@Test(priority = 10, description = "Verify Faculty2 can able to send messages in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty2 can able to send messages in New group chat Page.") 
	@Story(" Verify Send Message By Faculty2.")
	public void testSendMessageByFaculty2(){
		logger.info("Starting of testSendMessageByFaculty2 method");
		
		try {
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.In.Group.by.Student"));
		//	studentInNewGroupChatPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Send Message By Student",e);
		}
		
		logger.info("Ending of testSendMessageByFaculty2 method");
	}

	@Test(priority = 11, description = "Verify Faculty1 can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty1 can able to send Document in Chat Page.") 
	@Story(" Verify Attach Document File By Faculty1.")
	public void testAttachDocumentFileByFaculty1(){
		logger.info("Starting of testAttachDocumentFileByTutor method");
		
		try {
			facultyNewGroupChatPage.clickOnAttachDocumentFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Document File By Tutor",e);
		}
		
		logger.info("Ending of testAttachDocumentFileByTutor method");
	}
	
	@Test(priority = 12, description = "Verify Faculty2 can able to view Document in  Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty2 can able to view Document in Chat Page.") 
	@Story(" Verify Viewing the Document File By Faculty2.")
	public void testViewDocumentFileByFaculty2(){
		logger.info("Starting of testViewDocumentFileByStudent method");
		
		try {
			facultyInNewGroupChatPage.clickOnDocumentFile();
			facultyInNewGroupChatPage.clickOnClearConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Document File By Student",e);
		}
		
		logger.info("Ending of testViewDocumentFileByStudent method");
	}
	
	@Test(priority = 13, description = "Verify Faculty2 can able to send Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty2 can able to send Document in Chat Page.") 
	@Story(" Verify Attach Document File By Faculty2.")
	public void testAttachDocumentFileByFaculty2(){
		logger.info("Starting of testAttachDocumentFileByStudent method");
		
		try {
			facultyInNewGroupChatPage.clickOnAttachDocumentFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Document File By Student",e);
		}
		
		logger.info("Ending of testAttachDocumentFileByStudent method");
	}
	
	@Test(priority = 14, description = "Verify Faculty1 can able to view Document in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty1 can able to view Document in Chat Page.") 
	@Story(" Verify Viewing the  Document File By Faculty1.")
	public void testViewDocumentFileByFaculty1(){
		logger.info("Starting of testViewDocumentFileByTutor method");
		
		try {
			facultyNewGroupChatPage.clickOnDocumentFile();
			facultyNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Document File By Tutor",e);
		}
		
		logger.info("Ending of testViewDocumentFileByTutor method");
	}
	
	@Test(priority = 15, description = "Verify Faculty1 can able to send Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to send Image in Chat Page.") 
	@Story(" Verify Attach Image File By Faculty1.")
	public void testAttachImageFileByFaculty1(){
		logger.info("Starting of testAttachImageFileByTutor method");
	
		try {
			facultyNewGroupChatPage.clickOnAttachImageFile();

		} catch (Exception e) {
			logger.error("Error occured while testing Attach Image File By Tutor ",e);
		}
		
		logger.info("Ending of testAttachImageFileByTutor method");
	}
	
	@Test(priority = 16, description = "Verify Faculty2 can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty2 can able to view Image in Chat Page.") 
	@Story(" Verify Viewing the Image File By Faculty2.")
	public void testViewImageFileByFaculty2(){
		logger.info("Starting of testViewImageFileByStudent method");
		
		try {
			facultyInNewGroupChatPage.clickOnImageFile();
			facultyInNewGroupChatPage.clickOnClearConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Image File By Student",e);
		}
		
		logger.info("Ending of testViewImageFileByStudent method");
	}
	
	@Test(priority = 17, description = "Verify Faculty2 can able to send Image File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty2 can able to send Image File in Chat Page.") 
	@Story(" Verify Attach Image File By Faculty2.")
	public void testAttachImageFileByFaculty2(){
		logger.info("Starting of testAttachImageFileByStudent method");
		
		try {
			facultyInNewGroupChatPage.clickOnAttachImageFile();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Image File By Student ",e);
		}
		
		logger.info("Ending of testAttachImageFileByStudent method");
	}
	
	@Test(priority = 18, description = "Verify Faculty1 can able to view Image in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty1 can able to view Image in Chat Page.") 
	@Story(" Verify Viewing the Image File By Faculty1.")
	public void testViewImageFileByFaculty1(){
		logger.info("Starting of testViewImageFileByTutor method");
		
		try {
			facultyNewGroupChatPage.clickOnImageFile();
			facultyNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Image File By Tutor",e);
		}
		
		logger.info("Ending of testViewImageFileByTutor method");
	}
	
	@Test(priority = 19, description = "Verify Faculty1 can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to send Audio File in Chat Page") 
	@Story(" Verify Attach Audio File By Faculty1.")
	public void testAttachAudioFileByFaculty1(){
		logger.info("Starting of testAttachAudioFileByTutor method");
	
		try {
			facultyNewGroupChatPage.clickOnAudioRecordButton();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach Audio File By Tutor",e);
		}

		logger.info("Ending of testAttachAudioFileByTutor method");
	}
	
	@Test(priority = 20, description = "Verify Faculty2 can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty2 can able to view Audio File in Chat Page.") 
	@Story(" Verify Viewing the Audio File By Faculty2.")
	public void testViewAudioFileByFaculty1(){
		logger.info("Starting of testViewAudioFileByStudent method");
		
		try {
			facultyInNewGroupChatPage.clickOnAudioFile();
			facultyInNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing View Audio File By Student ",e);
		}
		
		logger.info("Ending of testViewAudioFileByStudent method");
	}
	
	@Test(priority = 21, description = "Verify Faculty2 can able to send Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty2 can able to send Audio File in Chat Pagee.") 
	@Story(" Verify Attach Audio File By Faculty2.")
	public void testAttachAudioFileByFaculty2(){
		logger.info("Starting of testAttachAudioFileByStudent method");
		
		try {
			facultyInNewGroupChatPage.clickOnAudioRecordButton();
			facultyInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Attach AudioFile By Student",e);
		}
		
		logger.info("Ending of testAttachAudioFileByStudent method");
	}

	@Test(priority = 22, description = "Verify Faculty2 can able to view Audio File in Chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:  Verify Faculty2 can able to view Audio File in Chat Page.") 
	@Story(" Verify Viewing the Document File By Faculty2.")
	public void testViewAudioFileByFaculty2(){
		logger.info("Starting of testViewAudioFileByTutor method");
		
		try {
			facultyNewGroupChatPage.clickOnAudioFile();
			facultyNewGroupChatPage.clickOnClearConversation();
			facultyNewGroupChatPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing View Audio File By Tutor",e);
		}
		
		logger.info("Ending of testViewAudioFileByTutor method");
	}
	
	@Test(priority = 23, description = "Verify Faculty1 can able to Mute Conversation for a New group chat Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to Mute Conversation for a New group chat Page.") 
	@Story(" Verify Mute Conversation At Faculty1 End.")
	public void testMuteConversationAtTutorEnd(){
		logger.info("Starting of testMuteConversationAtTutorEnd method");
		
		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnMuteOrUnmuteConversation();
			facultyNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Mute Conversation At TutorEnd",e);
		}
		
		logger.info("Ending of testMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 24, description = "Validating the Mute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the Mute Conversation by sending message in a group.") 
	@Story(" Verify Validate Mute Conversation.")
	public void testValidateMuteConversation(){
		logger.info("Starting of testValidateMuteConversation method");
		
		try {
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
			facultyInNewGroupChatPage.clickOnBackIcon();
	
		} catch (Exception e) {
			logger.error("Error occured while testing  Validate Mute Conversation",e);
		}
	
		logger.info("Ending of testValidateMuteConversation method");
	}
	
	@Test(priority = 25, description = "Verify Faculty1 can able to UnMute Conversation for a New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to UnMute Conversation for a New group chat.") 
	@Story(" Verify UnMute Conversation At Faculty1 End.")
	public void testUnMuteConversationAtTutorEnd(){
		logger.info("Starting of testUnMuteConversationAtTutorEnd method");
		
		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnMuteOrUnmuteConversation();
			facultyNewGroupChatPage.clickOnBackIcon();
			
		} catch (Exception e) {
			logger.error("Error occured while testing UnMute Conversation At TutorEnd",e);
		}
		
		logger.info("Ending of testUnMuteConversationAtTutorEnd method");
	}
	
	@Test(priority = 26, description = "Validating the UnMute Conversation by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the UnMute Conversation by sending message in a group.") 
	@Story("Validate UnMute Conversation.")
	public void testValidateUnMuteConversation(){
		logger.info("Starting of testValidateUnMuteConversation method");
		
		try {
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
			facultyInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate UnMute Conversation",e);
		}
		
		logger.info("Ending of testValidateUnMuteConversation method");
	}
	
	@Test(priority = 27, description = "Verify1 Faculty can able to TurnOffReplies to NewGroupChat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to TurnOffReplies to NewGroupChat.") 
	@Story(" Verify TurnOffReplies.")
	public void testTurnOffReplies(){
		logger.info("Starting of testTurnOffReplies method");
		
		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnTurnOffOnReplies();
			facultyNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing TurnOffReplies",e);
		}
			
		logger.info("Ending of testTurnOffReplies method");
	}
	
	@Test(priority = 28, description = "Validating the TurnOffReplies by sending message in a group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating the TurnOffReplies by sending message in a group.") 
	@Story("Validate TurnOffReplies.")
	public void testValidateTurnOffReplies(){
		logger.info("Starting of testValidateTurnOffReplies method");
		
		try {
			facultyInNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate TurnOffReplies",e);
		}
	
		logger.info("Ending of testValidateTurnOffReplies method");
	}
	
	@Test(priority = 29, description = "Verify Faculty1 can able to TurnOnReplies to New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to TurnOnReplies to New group chat.") 
	@Story(" Verify TurnOnReplies.")
	public void testTurnOnReplies(){
		logger.info("Starting of testTurnOnReplies method");
		
		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnTurnOffOnReplies();
			facultyNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing TurnOnReplies",e);
		}
		
		logger.info("Ending of testTurnOnReplies method");
	}
	
	@Test(priority = 30, description = "Validating the TurnOffReplies by sending message in a group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:  Validating the TurnOffReplies by sending message in a group.") 
	@Story("Validate TurnOnReplies.")
	public void testValidateTurnOnReplies(){
		logger.info("Starting of testValidateTurnOnReplies method");
		
		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
			facultyNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate TurnOnReplies",e);
		}
	
		logger.info("Ending of testValidateTurnOnReplies method");
	}

	@Test(priority = 31, description = "Verify Faculty1 can able to view Group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to view Group Information.") 
	@Story(" Verify Group Information.")
	public void testGroupInformation(){
		logger.info("Starting of testGroupInformation method");
		
		try {
			facultyNewGroupChatPage.clickOnNewGroupChatCreatedByFaculty();
			facultyNewGroupChatPage.clickOnGroupInformation();	
		} catch (Exception e) {
			logger.error("Error occured while testing Group Information",e);
		}
	
		logger.info("Ending of testGroupInformation method");
	}
	
	@Test(priority = 32, description = "Verify Faculty1 can able to edit the group name")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to edit the group name.") 
	@Story(" Verify Edit GroupName.")
	public void testEditGroupName(){
		logger.info("Starting of testEditGroupName method");
		
		try {
			facultyNewGroupChatPage.clickOnEditGroupName(testDataProp.getProperty("edit.groupName.with.newGroupName"));
		} catch (Exception e) {
			logger.error("Error occured while testing Edit Group Name",e);
		}
		
		logger.info("Ending of testEditGroupName method");
	}

	@Test(priority = 33, description = "Verify Faculty1 can able to search a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to search a participant in group Information.") 
	@Story(" Verify Search Participant in Group Information.")
	public void testSearchParticipantInGroupInformation(){
		logger.info("Starting of testSearchParticipantInGroupInformation method");
		
		try {
			facultyNewGroupChatPage.clickOnSearchParticipant(testDataProp.getProperty("search.For.Participant"));
		} catch (Exception e) {
			logger.error("Error occured while testing Search Participant In Group Information",e);
		}
		
		logger.info("Ending of testSearchParticipantInGroupInformation method");
	}
	
	@Test(priority = 34, description = "Verify Faculty1 can able to TurnOffReplies for a participant in group Information")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Faculty1 can able to TurnOffReplies for a participant in group Information.") 
	@Story(" Verify Individual TurnOffReplies Participant.")
	public void testIndividualTurnOffRepliesParticipant(){
		logger.info("Starting of testIndividualTurnOffRepliesParticipant method");
		
		try {
			facultyNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
		} catch (Exception e) {
			logger.error("Error occured while testing Individual TurnOffReplies Participant",e);
		}	
		logger.info("Ending of testIndividualTurnOffRepliesParticipant method");
	}

	@Test(priority = 35, description = "Validating  Individual TurnOffReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Validating  Individual TurnOffReplies by sending messages in Group Chat.") 
	@Story(" Validate Individual TurnOffReplies Participant.")
	public void testValidateIndividualTurnOffRepliesParticipant(){
		logger.info("Starting of testValidateIndividualTurnOffRepliesParticipant method");
		
		try {
			facultyInNewGroupChatPage.clickOnEditedNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage.clickOnBackIcon();
		} catch (Exception e) {
			logger.error("Error occured while testing Validate Individual TurnOffReplies Participant",e);
		}
	
		logger.info("Ending of testValidateIndividualTurnOffRepliesParticipant method");
	}
	
	@Test(priority = 31, description = "Verify Faculty1 can able to TurnOnReplies for a participant in group Information")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to TurnOnReplies for a participant in group Information.") 
	@Story(" Verify Individual TurnOnReplies Participant.")
	public void testIndividualTurnOnRepliesParticipant(){
		logger.info("Starting of testIndividualTurnOnRepliesParticipant method");
		
		try {
			facultyNewGroupChatPage.clickOnIndividualTurnOffOnReplies();
			facultyNewGroupChatPage.clickOnBackIconInGroup();
		} catch (Exception e) {
			logger.error("Error occured while testing Individual TurnOnReplies Participant",e);
		}
		
		logger.info("Ending of testIndividualTurnOnRepliesParticipant method");
	}

	@Test(priority = 32, description = "Validating  Individual TurnOnReplies by sending messages in Group Chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Validating  Individual TurnOnReplies by sending messages in Group Chat.") 
	@Story(" Validate Individual TurnOnReplies Participant.")
	public void testValidateIndividualTurnOnRepliesParticipant(){
		logger.info("Starting of testValidateIndividualTurnOnRepliesParticipant method");
	
		try {
			facultyInNewGroupChatPage.clickOnEditedNewGroupChatCreatedByFaculty();
			facultyInNewGroupChatPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.TurnOn.Operation"));
			
		} catch (Exception e) {
			logger.error("Error occured while testing Validate Individual TurnOnReplies Participant",e);
		}
		
		logger.info("Ending of testValidateIndividualTurnOnRepliesParticipant method");
	}
	
	@Test(priority = 33, description = "Verify Faculty1 can able to Cleat conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty1 can able to Cleat conversation in New group chat") 
	@Story(" Verify Clear Conversation.")
	public void testClearConversation(){
		logger.info("Starting of testClearConversation method");
	
		try {
			facultyNewGroupChatPage.clickOnClearConversation();
		} catch (Exception e) {
			logger.error("Error occured while testing Clear Conversation",e);
		}
		
		logger.info("Ending of testClearConversation method");
	}
	
	@Test(priority = 34, description = "Verify Faculty1 can able to Delete conversation in New group chat")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Faculty1 can able to Delete conversation in New group chat") 
	@Story(" Verify Delete Group.")
	public void testDeleteGroup(){
		logger.info("Starting of testDeleteGroup method");
	
		try {
			facultyNewGroupChatPage.clickOnDeleteGroup();
		} catch (Exception e) {
			logger.error("Error occured while testing Delete Group",e);
		}
		
		logger.info("Ending of testDeleteGroup method");
	}
	
	@Test(priority = 35, description = "Verify Faculty2 can able to accept for deleting the conversation in New group chat")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Faculty2 can able to accept for deleting the conversation in New group chat.") 
	@Story(" Verify Delete Conversation At Faculty2 End.")
	public void testDeleteConversationAtStudentEnd(){
		logger.info("Starting of testDeleteConversationAtStudentEnd method");
	
		try {
			facultyInNewGroupChatPage.clickOnDeleteConversation();
			
		} catch (Exception e) {
			logger.error("Error occured while testing Delete Conversation At Student End",e);
		}
		
		logger.info("Ending of testDeleteConversationAtStudentEnd method");
	}
}