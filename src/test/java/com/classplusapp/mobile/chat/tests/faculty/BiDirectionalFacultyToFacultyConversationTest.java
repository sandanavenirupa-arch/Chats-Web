package com.classplusapp.mobile.chat.tests.faculty;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.FacultyLoginPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.mobile.chat.tests.tutor.BiDirectionalTutorToStudentConversationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import com.cllassplusapp.mobile.chat.pages.faculty.Faculty1ToFaculty2ConversationPage;
import com.cllassplusapp.mobile.chat.pages.faculty.Faculty2ToFaculty1ConversationPage;

public class BiDirectionalFacultyToFacultyConversationTest extends BaseMobileAutomationTest {
	
	private Faculty1ToFaculty2ConversationPage faculty1ToFaculty2ConversationPage = null;
	
	private Faculty2ToFaculty1ConversationPage faculty2ToFaculty1ConversationPage = null;
	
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

		this.faculty2ToFaculty1ConversationPage = new Faculty2ToFaculty1ConversationPage(this.getMobileDriver(udid2));

		logger.info("Ending of initClass method in ChatsLoginTest");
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
	@Test(priority = 10, description = "Click on Chats at Tutor Page ")
	public void clickOnChatsTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnChats method");

		faculty1ToFaculty2ConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 11, description = "Click On MoreOptionsIcon at Tutor Page")
	public void clickOnMoreOptionsIcon(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		faculty1ToFaculty2ConversationPage.clickOnMoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 12, description = "Start Conversation at Tutor Page")
	public void clickOnStartConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnStartConversation method");

		faculty1ToFaculty2ConversationPage.clickOnStartConversation();

		logger.info("Ending of clickOnStartConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 13, description = "Search For a Student at Tutor Page")
	public void clickOnSearchForFaculty(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSearchForStudent method");

		faculty1ToFaculty2ConversationPage.clickOnSearchForFaculty(testDataProp.getProperty("search.facultyName"));

		logger.info("Ending of clickOnSearchForStudent method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 14, description = "clickOnClearConversation")
	public void clickOnClearConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnClearConversation method");

		faculty1ToFaculty2ConversationPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 15, description = "clickOnReportConversation")
	public void clickOnReportConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnReportConversation method");

		faculty1ToFaculty2ConversationPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 16, description = "Send Text Message to Specific Student by Pro Tutor")
	public void clickOnSendTextMessageToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSendTextMessage method");

		faculty1ToFaculty2ConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor"));

		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 17, description = "Back Navigation to Chat Page ")
	public void clickOnBackIconTutorPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnBackIcon method");

		faculty1ToFaculty2ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnBackIcon method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 18, description = "Click on Chats at Student Page")
	public void clickOnChatsStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnChats method");

		faculty2ToFaculty1ConversationPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 19, description = "Click on Tutor Message Card")
	public void clickOnSpecificFacultyMessageCard(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 20, description = "Send Text Message to Tutor by Specific Student")
	public void clickOnSendTextMessageToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSendTextMessage method");

		faculty2ToFaculty1ConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.faculty"));

		logger.info("Ending of clickOnSendTextMessage method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 21, description = "Back Navigation to Chat Page ")
	public void clickOnBackIconStudentPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnBackIcon method");

		faculty1ToFaculty2ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnBackIcon method");

	}
	

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 22, description = "Tutor tries to MuteConversation for Specific Student")
	public void clickOnMuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnMuteOrUnmuteConversation();
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 23, description = "Click on Student Message Card to send message while mute conversation")
	public void clickOnSpecificTutorMessageCard1(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		faculty2ToFaculty1ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 24, description = "Tutor tries to UnmuteConversation for Specific Student")
	public void clickOnUnmuteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnMuteOrUnmuteConversation();
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 25, description = "Click on Student Message Card to send message while Unmute conversation")
	public void clickOnSpecificTutorMessageCard2(String deviceName2, String udid2) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		faculty2ToFaculty1ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 26, description = "Tutor tries to Attach Document File to Specific Student")
	public void clickOnAttachDocumentFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnAttachDocumentFile();
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 27, description = "Student tries to Attach Document File to Specific Tutor")
	public void clickOnAttachDocumentFileToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAttachDocumentFile method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnAttachDocumentFile();
		faculty2ToFaculty1ConversationPage.clickOnBackIcon();


		logger.info("Ending of clickOnAttachDocumentFile method");

	}
	
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 28, description = "Tutor tries to Attach Image File to Specific Student")
	public void clickOnAttachImageFileToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnAttachImageFile();
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");

	}
 

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 29, description = "Student tries to Attach Image File to Specific Tutor")
	public void clickOnAttachImageFileToTutor(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAttachImageFile method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnAttachImageFile();
		faculty2ToFaculty1ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAttachImageFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 30, description = "Tutor tries to Attach Audio File to Specific Student")
	public void clickOnAudioRecordButtonToStudent(String deviceName1, String udid1) {
		logger.info("Starting of clickOnAudioRecordButton method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnAudioRecordButton();
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnAudioRecordButton method");

	}
	

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 31, description = "Student tries to Attach Audio File to Specific Tutor")
	public void clickOnAudioRecordButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnAudioRecordButton method");
	
		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnAudioRecordButton();
		faculty2ToFaculty1ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnAudioRecordButton method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 32, description = "Tutor tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonAtStudentPage(String deviceName1, String udid1) {
		logger.info("Starting of clickOnCancelButton method");
		
		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnCancelButton();
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();
		

		logger.info("Ending of clickOnCancelButton method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 33, description = "Student tries to Cancel Button in Attach Icon")
	public void clickOnCancelButtonToTutor(String deviceName2, String udid2) {
		logger.info("Starting of clickOnCancelButton method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnCancelButton();
		faculty2ToFaculty1ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnCancelButton method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 34, description = "Student tries to MuteConversation for Specific Tutor")
	public void clickOnMuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnMuteOrUnmuteConversation();
		faculty2ToFaculty1ConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 35, description = "Click on Student Message Card to send message while mute conversation by Tutor")
	public void clickOnSpecificTutorMessageCard5(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.Mute.Operation"));
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 36, description = "Student tries to UnmuteConversation for Specific Tutor")
	public void clickOnUnmuteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnMuteOrUnmuteConversation();
		faculty2ToFaculty1ConversationPage.clickOnBackIcon();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 37, description = "Click on Student Message Card to send message while Unmute conversation by Tutor")
	public void clickOnSpecificTutorMessageCard6(String deviceName1, String udid1) {
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Tutor.For.UnMute.Operation"));
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 38, description = "selectMessageToCopy")
	public void selectMessageToCopy(String deviceName1, String udid1) {
		logger.info("Starting of selectMessageToCopy method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnSendTextMessage(testDataProp.getProperty("sample.text"));
		faculty1ToFaculty2ConversationPage.selectMessageToCopy();

		logger.info("Ending of selectMessageToCopy method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 39, description = "selectMessageToDelete")
	public void selectMessageToDelete(String deviceName1, String udid1) {
		logger.info("Starting of selectMessageToDelete method");

		faculty1ToFaculty2ConversationPage.selectMessageToDelete();
		faculty1ToFaculty2ConversationPage.clickOnBackIcon();

		logger.info("Ending of selectMessageToDelete method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 40, description = "clickO n ReportConversation at Student End")
	public void clickOnReportConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnReportConversation method");

		faculty2ToFaculty1ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty2ToFaculty1ConversationPage.clickOnReportConversation();

		logger.info("Ending of clickOnReportConversation method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 41, description = "click On Clea rConversation at Student End")
	public void clickOnClearConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnClearConversation method");

		faculty2ToFaculty1ConversationPage.clickOnClearConversation();

		logger.info("Ending of clickOnClearConversation method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 42, description = "Tutor tries to Delete Student Conversation")
	public void clickOnDeleteConversation(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDeleteConversation method");

		faculty1ToFaculty2ConversationPage.clickOnSpecificFacultyMessageCard();
		faculty1ToFaculty2ConversationPage.clickOnDeleteConversation();

		logger.info("Ending of clickOnDeleteConversation method");

	}
	

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 43, description = "Student tries to cofirm by clicking ok button")
	public void clickOnDeleteConversationStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDeleteConversationStudentEnd method");

		faculty2ToFaculty1ConversationPage.clickOnDeleteConversationStudentEnd();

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
	
	
	 
	/*	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 24, description = "Click on Document to view its content sent by pro tutor")
	public void clickOnDocumentFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");

		studentToTutorConversationPage.clickOnDocumentFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	

	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 25, description = "Click on Image to view its pic sent by pro tutor")
	public void clickOnImageFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");

		studentToTutorConversationPage.clickOnImageFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName2", "udid2" })
	@Test(priority = 26, description = "Click on Audio to listen its content sent by pro tutor")
	public void clickOnAudioFileStudentEnd(String deviceName2, String udid2) {
		logger.info("Starting of clickOnDocumentFile method");

		studentToTutorConversationPage.clickOnAudioFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	 
	 
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 33, description = "Click on Document to view its content sent by Student")
	public void clickOnDocumentFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");

		tutorToStudentConversationPage.clickOnDocumentFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	

	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 34, description = "Click on Image to view its pic sent by Studentt")
	public void clickOnImageFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");

		tutorToStudentConversationPage.clickOnImageFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	
	@Parameters({ "deviceName1", "udid1" })
	@Test(priority = 35, description = "Click on Audio to listen its content sent by Student")
	public void clickOnAudioFileTutorEnd(String deviceName1, String udid1) {
		logger.info("Starting of clickOnDocumentFile method");

		tutorToStudentConversationPage.clickOnAudioFile();

		logger.info("Ending of clickOnDocumentFile method");

	}
	*/
	
	


}
