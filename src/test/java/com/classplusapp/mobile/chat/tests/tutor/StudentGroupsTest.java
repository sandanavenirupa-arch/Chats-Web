package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.student.StudentConversationPage;
import com.classplusapp.mobile.chat.pages.tutor.StudentGroupsPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats Student Groups Test ")
@Feature("Student Groups")
public class StudentGroupsTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(StudentGroupsTest.class.getName());

	private LoginPage tutorLoginPage, studentLoginPage = null;
	private StudentGroupsPage studentsGroupPage = null;
	private StudentConversationPage studentToTutorConversationPage = null;

	@BeforeClass
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2","platformVersion2" })
	public void initStudentGroupsClass(String deviceName1, String udid1, String platformName1, String platformVersion1,String deviceName2, String udid2, String platformName2, String platformVersion2) throws Exception {
		logger.info("Starting of initStudentGroupsClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO1 = new MobileConfigurationVO(deviceName1, udid1, platformName1,	platformVersion1);
		MobileConfigurationVO mobileConfigurationVO2 = new MobileConfigurationVO(deviceName2, udid2, platformName2,	platformVersion2);

		this.initMobileDriver(mobileConfigurationVO1);
		this.initMobileDriver(mobileConfigurationVO2);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.studentLoginPage = new LoginPage(this.getMobileDriver(udid2));
		this.studentToTutorConversationPage = new StudentConversationPage(this.getMobileDriver(udid2));
		this.studentsGroupPage = new StudentGroupsPage(this.getMobileDriver(udid1));

		logger.info("Ending of initStudentGroupsClass method in ChatsLoginTest");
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
		
		studentsGroupPage.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
		String lblChats=studentsGroupPage.assertChatsButton();
		Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		studentToTutorConversationPage.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
		String lblChats1=studentsGroupPage.assertChatsButton();
		Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		logger.info("Ending of testChatsBottomNavigationIcon method");
	}
	
	@Test(priority = 5, description = "Verify StudentGroups as a link in Chats Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentGroups as a link in Chats Page.") 
	@Story("Verify StudentGroups .")
	public void testStudentGroups() {
		logger.info("Starting of testStudentGroups method");
		
		studentsGroupPage.clickOnStudentGroups();
		
		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));		
		
		logger.info("Ending of testStudentGroups method");
	}

	@Test(priority = 6, description = "Verify Search for Student Created Group in StudentGroups Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search for Student Created Group in StudentGroups Page.") 
	@Story("Verify Search for Student Created Group.")
	public void testSearchStudentGroup() {
		logger.info("Starting of testSearchStudentGroup method");
		
		studentsGroupPage.clickOnSearchForStudentGroup(testDataProp.getProperty("search.for.groupName"));
		
		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
		
		studentsGroupPage.clickOnStudentGroup();
		
		//Assertion for label Chats in Home Page
		String lblInfo=studentsGroupPage.assertInfoLabel();
		Assert.assertEquals(lblInfo,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));		
		
		logger.info("Ending of testSearchStudentGroup method");
	}

	@Test(priority = 7, description = "Verify Tutor can able to Mute a Student Created Group Conversation in StudentGroups Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute a Student Created Group Conversation in StudentGroups Page.") 
	@Story(" Verify Mute Conversation.")
	public void testMuteConversation() {
		logger.info("Starting of testMuteConversation method");
		
		studentsGroupPage.clickOnMuteOrUnmuteConversation();
		studentsGroupPage.clickOnBackIcon();

		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
		
		
		logger.info("Ending of testChatsBottomNavigationIcon method");
	}

	@Test(priority = 8, description = "Verify Sending Messages in a Student created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Sending Messages in a Student created Group.") 
	@Story(" Validating Mute Conversation.")
	public void testValidatingMuteConversation() {
		logger.info("Starting of testValidatingMuteConversation method");
		
		studentToTutorConversationPage.clickOnStudentGroup();
		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
		studentToTutorConversationPage.clickOnBackIcon();
		
		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));			
	}
	
	@Test(priority = 9, description = "Verify Tutor can able to UnMute a Student Created Group Conversation in StudentGroups Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor can able to UnMute a Student Created Group Conversation in StudentGroups Page.") 
	@Story("Verify UnMute Conversation.")
	public void testUnMuteConversation() {
		logger.info("Starting of testUnMuteConversation method");
		
		studentsGroupPage.clickOnStudentGroup();
		studentsGroupPage.clickOnMuteOrUnmuteConversation();
		studentsGroupPage.clickOnBackIcon();
		
		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
				
		logger.info("Ending of testUnMuteConversation method");
	}
	
	@Test(priority = 10, description = "Verify Sending Messages in a Student created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Sending Messages in a Student created Group.") 
	@Story("Validating UnMute Conversation.")
	public void testValidatingUnMuteConversation() {
		logger.info("Starting of testValidatingUnMuteConversation method");
		
		studentToTutorConversationPage.clickOnStudentGroup();
		studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
		studentToTutorConversationPage.clickOnBackIcon();

		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
		
		logger.info("Ending of testValidatingUnMuteConversation method");
	}
	
	@Test(priority = 11, description = "Verify Tutor can able to Clear Conversation in Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Clear Conversation in Student Created Group.") 
	@Story(" Verify Clear Conversation.")
	public void testClearConversation() {
		logger.info("Starting of testClearConversation method");
		
		studentsGroupPage.clickOnStudentGroup();
		studentsGroupPage.clickOnClearConversation();
		
		//Assertion for label Chats in Home Page
		String lblInfo=studentsGroupPage.assertInfoLabel();
		Assert.assertEquals(lblInfo,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));		
				
		logger.info("Ending of testClearConversation method");
	}
	
	@Test(priority = 12, description = "Verify Tutor can able to View Group Information in Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to View Group Information in Student Created Group.") 
	@Story(" Verify GroupInformation.")
	public void testGroupInformation() {
		logger.info("Starting of testGroupInformation method");
		
		studentsGroupPage.clickOnGroupInformation();
		
		//Assertion for label Chats in Home Page
		String lblInfo=studentsGroupPage.assertInfoLabel();
		Assert.assertEquals(lblInfo,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));		
							
		logger.info("Ending of testGroupInformation method");
	}

	@Test(priority = 13, description = "Verify Tutor can able to Report Conversation in Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Report Conversation in Student Created Group.") 
	@Story(" Verify ReportConversation.")
	public void testReportConversation() {
		logger.info("Starting of testReportConversation method");
		
		studentsGroupPage.clickOnReportConversation();
		
		//Assertion for label Chats in Home Page
		String lblInfo=studentsGroupPage.assertInfoLabel();
		Assert.assertEquals(lblInfo,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));							
		
		logger.info("Ending of testReportConversation method");
	}
	
	@Test(priority = 14, description = "Verify Tutor can able to NavigateUp from Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to NavigateUp from Student Created Group.") 
	@Story(" Verify NavigateUp.")
	public void testNavigateUp() {
		logger.info("Starting of testNavigateUp method");
		
		studentsGroupPage.clickOnCancelButton();
		studentsGroupPage.clickOnBackIcon();		
		
		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
		
		logger.info("Ending of testNavigateUp method");
	}
	
	@Test(priority = 15, description = "Verify Tutor can able to LeaveGroup from Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to LeaveGroup from Student Created Group.") 
	@Story(" Verify LeaveGroup.")
	public void testLeaveGroup() {
		logger.info("Starting of testLeaveGroup method");
		
		studentsGroupPage.clickOnCloseBtn();
		studentsGroupPage.clickOnSearchForStudentGroup(testDataProp.getProperty("search.for.leaveGroupName.groupName"));
		studentsGroupPage.clickOnStudentGroupForLeaveGroup();
		studentsGroupPage.clickOnLeaveGroup();				

		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
		
		logger.info("Ending of testLeaveGroup method");
	}
	
	@Test(priority = 16, description = "Verify Tutor can able to Delete Student Created Group ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Delete Student Created Group.") 
	@Story(" Verify DeleteGroup.")
	public void testDeleteGroup() {
		logger.info("Starting of testDeleteGroup method");
	
		studentsGroupPage.clickOnCloseBtn();
		studentsGroupPage.clickOnSearchForStudentGroup(testDataProp.getProperty("search.for.groupName"));
		studentsGroupPage.clickOnStudentGroup();
		studentsGroupPage.clickOnDeleteGroup();
		studentsGroupPage.clickOnCloseBtn();

		//Assertion for label Chats in Home Page
		String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
		Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
		
		logger.info("Ending of testDeleteGroup method");
	}

	@Parameters({"udid1","udid2"})
	@AfterClass
	public void quitDriver(String udid1, String udid2) {
		logger.info("Starting of quitDriver method");
		try {
			quitMobileDriver(udid1);
			quitMobileDriver(udid2);

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Starting of quitDriver method");
	}
}
