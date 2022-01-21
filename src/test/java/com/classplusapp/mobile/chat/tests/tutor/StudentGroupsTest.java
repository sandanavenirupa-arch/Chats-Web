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

	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging.")
	@Story("Verify Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		try {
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
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Change Environment : " + e.getMessage());
			logger.error("Error occured while testing Change Environment ",e);
		}
		logger.info("Ending of testChangeEnvironment method");
	}
	
	
	@Parameters({ "tutorNumber","studentNumber"})
	@Test(priority = 2, description = "Verify Login With Valid Number in Login or SignUp.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Login With Valid Number in Login or SignUp.") 
	@Story("  Verify Login With Valid Number in Login or SignUp.")
	public void testLoginWithValidNumber(String tutorNumber,String studentNumber) {
		logger.info("Starting of testLoginWithValidNumber method");


		try {
			tutorLoginPage.setMobileNumber(tutorNumber);
			
			//Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
			
			studentLoginPage.setMobileNumber(studentNumber);
			
			//Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber1 = tutorLoginPage.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber1, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Login With ValidNumber : " + e.getMessage());
			logger.error("Error occured while testing Login With Valid Number",e);
		}

		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({"otp"})
	@Test(priority = 3, description = "Verify OTP.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify OTP.") 
	@Story(" Verify OTP.")
	public void testVerifyOTP(String otp) {
		logger.info("Starting of testOTPVerify method");

		try {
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
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Verify OTP : " + e.getMessage());
			logger.error("Error occured while testing  Verify OTP ",e);
		}
				
		logger.info("Ending of testOTPVerify method");
	}
	
	@Test(priority = 4, description = "Verify Chats in Home Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Chats in Home Page.") 
	@Story(" Verify Chats in Home Page.")
	public void testBottomNavigationChats() {
		logger.info("Starting of testChatsBottomNavigationIcon method");

		try {
			studentsGroupPage.clickOnChatsIcon();
			
			//Assertion for label Chats in Home Page
			String lblChats=studentsGroupPage.assertChatsButton();
			Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
			
			studentToTutorConversationPage.clickOnChatsIcon();
			
			//Assertion for label Chats in Home Page
			String lblChats1=studentsGroupPage.assertChatsButton();
			Assert.assertEquals(lblChats1,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats",e);
		}
		
		logger.info("Ending of testChatsBottomNavigationIcon method");
	}
	
	@Test(priority = 5, description = "Verify Student Groups as a link in Chats Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Student Groups as a link in Chats Page.") 
	@Story("Verify Student Groups .")
	public void testStudentGroups() {
		logger.info("Starting of testStudentGroups method");

		try {
			studentsGroupPage.clickOnStudentGroups();
			
			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Student Groups: " + e.getMessage());
			logger.error("Error occured while testing Student Groups",e);
		}
	
		logger.info("Ending of testStudentGroups method");
	}

	@Test(priority = 6, description = "Verify Search for Student Created Group in Student Groups Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Search for Student Created Group in Student Groups Page.") 
	@Story("Verify Search for Student Created Group.")
	public void testSearchStudentGroup() {
		logger.info("Starting of testSearchStudentGroup method");

		try {
			studentsGroupPage.clickOnSearchForStudentGroup(testDataProp.getProperty("search.for.groupName"));
			
			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
			
			studentsGroupPage.clickOnStudentGroup();
			
			//Assertion for label Chats in Home Page
			String lblInfo=studentsGroupPage.assertInfoLabel();
			Assert.assertEquals(lblInfo,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Search Student Group: " + e.getMessage());
			logger.error("Error occured while testing Search Student Group",e);
		}
	
		logger.info("Ending of testSearchStudentGroup method");
	}

	@Test(priority = 7, description = "Verify Tutor can able to Mute a Student Created Group Conversation in Student Groups Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Mute a Student Created Group Conversation in Student Groups Page.") 
	@Story(" Verify Mute Conversation.")
	public void testMuteConversation() {
		logger.info("Starting of testMuteConversation method");

		try {
			studentsGroupPage.clickOnMuteOrUnmuteConversation();
			studentsGroupPage.clickOnBackIcon();

			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute Conversation : " + e.getMessage());
			logger.error("Error occured while testing Mute Conversation",e);
		}
		
		logger.info("Ending of testMuteConversation method");
	}

	@Test(priority = 8, description = "Verify Sending Messages in a Student created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Sending Messages in a Student created Group.") 
	@Story(" Validating Mute Conversation.")
	public void testValidatingMuteConversation() {
		logger.info("Starting of testValidatingMuteConversation method");

		try {
			studentToTutorConversationPage.clickOnStudentGroup();
			studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.Mute.Operation"));
			studentToTutorConversationPage.clickOnBackIcon();
			
			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));			
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats",e);
		}
		
		logger.info("ending of testValidatingMuteConversation method");
	}
	
	@Test(priority = 9, description = "Verify Tutor can able to UnMute a Student Created Group Conversation in Student Groups Page")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Tutor can able to UnMute a Student Created Group Conversation in Student Groups Page.") 
	@Story("Verify UnMute Conversation.")
	public void testUnMuteConversation() {
		logger.info("Starting of testUnMuteConversation method");

		try {
			studentsGroupPage.clickOnStudentGroup();
			studentsGroupPage.clickOnMuteOrUnmuteConversation();
			studentsGroupPage.clickOnBackIcon();
			
			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing UnMute Conversation  : " + e.getMessage());
			logger.error("Error occured while testing UnMute Conversation ",e);
		}
		
		logger.info("Ending of testUnMuteConversation method");
	}
	
	@Test(priority = 10, description = "Verify Sending Messages in a Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Sending Messages in a Student Created Group.") 
	@Story("Validating UnMute Conversation.")
	public void testValidatingUnMuteConversation() {
		logger.info("Starting of testValidatingUnMuteConversation method");

		try {
			studentToTutorConversationPage.clickOnStudentGroup();
			studentToTutorConversationPage.clickOnSendTextMessage(testDataProp.getProperty("send.Text.Message.by.Student.For.UnMute.Operation"));
			studentToTutorConversationPage.clickOnBackIcon();

			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Validating UnMute Conversation : " + e.getMessage());
			logger.error("Error occured while testing Validating UnMute Conversation",e);
		}
		
		logger.info("Ending of testValidatingUnMuteConversation method");
	}
	
	@Test(priority = 11, description = "Verify Tutor can able to Clear Conversation in Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Clear Conversation in Student Created Group.") 
	@Story(" Verify Clear Conversation.")
	public void testClearConversation() {
		logger.info("Starting of testClearConversation method");

		try {
			studentsGroupPage.clickOnStudentGroup();
			studentsGroupPage.clickOnClearConversation();
			
			//Assertion for label Chats in Home Page
			String lblInfo=studentsGroupPage.assertInfoLabel();
			Assert.assertEquals(lblInfo,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing test Group Information : " + e.getMessage());
			logger.error("Error occured while testing  test Group Information",e);
		}
			
				
		logger.info("Ending of testClearConversation method");
	}
	
	@Test(priority = 12, description = "Verify Tutor can able to View Group Information in Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to View Group Information in Student Created Group.") 
	@Story(" Verify Group Information.")
	public void testGroupInformation() {
		logger.info("Starting of testGroupInformation method");

		try {
			studentsGroupPage.clickOnGroupInformation();
			
			//Assertion for label Chats in Home Page
			String lblInfo=studentsGroupPage.assertInfoLabel();
			Assert.assertEquals(lblInfo,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));		
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Group Information : " + e.getMessage());
			logger.error("Error occured while testing roup Information",e);
		}
						
		logger.info("Ending of testGroupInformation method");
	}

	@Test(priority = 13, description = "Verify Tutor can able to Report Conversation in Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Report Conversation in Student Created Group.") 
	@Story(" Verify Repor tConversation.")
	public void testReportConversation() {
		logger.info("Starting of testReportConversation method");

		try {
			studentsGroupPage.clickOnReportConversation();
			
			//Assertion for label Chats in Home Page
			String lblInfo=studentsGroupPage.assertInfoLabel();
			Assert.assertEquals(lblInfo,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups.InfoLabel"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation : " + e.getMessage());
			logger.error("Error occured while testing Report Conversation",e);
		}
		logger.info("Ending of testReportConversation method");
	}
	
	@Test(priority = 14, description = "Verify Tutor can able to Navigate Up from Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Navigate Up from Student Created Group.") 
	@Story(" Verify Navigate Up.")
	public void testNavigateUp() {
		logger.info("Starting of testNavigateUp method");

		try {
			studentsGroupPage.clickOnCancelButton();
			studentsGroupPage.clickOnBackIcon();		
			
			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));		
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Navigate Up : " + e.getMessage());
			logger.error("Error occured while testing  Navigate Up",e);
		}
	
		logger.info("Ending of testNavigateUp method");
	}
	
	@Test(priority = 15, description = "Verify Tutor can able to Leave Group from Student Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Leave Group from Student Created Group.") 
	@Story(" Verify Leave Group.")
	public void testLeaveGroup() {
		logger.info("Starting of testLeaveGroup method");

		try {
			studentsGroupPage.clickOnCloseBtn();
			studentsGroupPage.clickOnSearchForStudentGroup(testDataProp.getProperty("search.for.leaveGroupName.groupName"));
			studentsGroupPage.clickOnStudentGroupForLeaveGroup();
			studentsGroupPage.clickOnLeaveGroup();				

			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Leave Group : " + e.getMessage());
			logger.error("Error occured while testing Leave Group",e);
		}
		
		logger.info("Ending of testLeaveGroup method");
	}
	
	@Test(priority = 16, description = "Verify Tutor can able to Delete Student Created Group ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Tutor can able to Delete Student Created Group.") 
	@Story(" Verify Delete Group.")
	public void testDeleteGroup() {
		logger.info("Starting of testDeleteGroup method");
		try {
			studentsGroupPage.clickOnCloseBtn();
			studentsGroupPage.clickOnSearchForStudentGroup(testDataProp.getProperty("search.for.groupName"));
			studentsGroupPage.clickOnStudentGroup();
			studentsGroupPage.clickOnDeleteGroup();
			studentsGroupPage.clickOnCloseBtn();

			//Assertion for label Chats in Home Page
			String studentGroupsTitle=studentsGroupPage.assertStudentGroups();
			Assert.assertEquals(studentGroupsTitle,expectedAssertionsProp.getProperty("bottomNavigation.lblChats.studentGroups"));	
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Group : " + e.getMessage());
			logger.error("Error occured while testing Delete Group",e);
		}
	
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
			logger.error("Error occured while testing quitDriver",e);
		}
		logger.info("Starting of quitDriver method");
	}
}
