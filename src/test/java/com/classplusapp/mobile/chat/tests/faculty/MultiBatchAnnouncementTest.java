package com.classplusapp.mobile.chat.tests.faculty;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import com.classplusapp.mobile.chat.pages.login.FacultyLoginPage;
import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.tutor.MultiBatchAnnouncementPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("Chats Multi-Batch Announcement Test at Faculty End")
@Feature("Make Announcement")
public class MultiBatchAnnouncementTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(MultiBatchAnnouncementTest.class.getName());

	private LoginPage facultyLogin = null;
	private MultiBatchAnnouncementPage multiBatchAnnouncementPage = null;
	
	@BeforeClass
	@Parameters({ "facultyNumber","otp","deviceName1", "udid1", "platformName1", "platformVersion1" })
	public void initMultiBatchAnnouncementClass(String facultyNumber1,String otp1,String deviceName1, String udid1, String platformName1, String platformVersion1)	throws Exception {
		logger.info("Starting of initMultiBatchAnnouncementClass method in MultiBatchAnnouncementTest");

		//Initializing MobileConfiguration Page Objects
		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,	platformVersion1);
		this.initMobileDriver(mobileConfigurationVO);

		//Initializing Page Objects
		this.facultyLogin = new LoginPage(this.getMobileDriver(udid1));
		this.multiBatchAnnouncementPage = new MultiBatchAnnouncementPage(this.getMobileDriver(udid1));

		logger.info("Ending of initMultiBatchAnnouncementClass method in MultiBatchAnnouncementTest");
	}
	
	@Test(priority = 1, description = "Verify Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify Change Environment in CLP-Staging.") 
	@Story("Verify Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		try {
			facultyLogin.clickOnInformationIcon();
			
			//Assertion for 1-clp.staging Page Title
			String lblClpStaging = facultyLogin.assertChangeEnvironment();
			Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));
			
			facultyLogin.clickOnChangeEnvironment();

			//Assertion for LoginOrSignUp Page Title
			String lblLoginOrSignUp = facultyLogin.assertLoginOrSignUp();
			Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Change Environment : " + e.getMessage());
			logger.error("Error occured while testing Change Environment ",e);
		}
		
		logger.info("Ending of testChangeEnvironment method");
	}

	@Parameters({ "facultyNumber"})
	@Test(priority = 2, description = " Verify Login With Valid Number in Login or SignUp.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description:  Verify Login With Valid Number in Login or SignUp.") 
	@Story(" Verify Login With Valid Number in Login or SignUp.")
	public void testLoginWithValidNumber(String facultyNumber) {
		logger.info("Starting of testLoginWithValidNumber method");

		try {
			facultyLogin.setMobileNumber(facultyNumber);
			
			//Assertion for Verify Your Mobile Number Page Title
			String lblverifyNumber = facultyLogin.assertVerifyYourMobileNumber();
			Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Login With ValidNumber : " + e.getMessage());
			logger.error("Error occured while testing Login With Valid Number",e);
		}

		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({ "otp"})
	@Test(priority = 3, description = "Verify OTP.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Verify OTP.") 
	@Story(" Verify OTP.")
	public void testVerifyOTP(String otp) {
		logger.info("Starting of testOTPVerify method");

		try {
			facultyLogin.verifyYourMobileNumberPage(otp);

			//Assertion for label Chats in Home Page
			String lblChats=multiBatchAnnouncementPage.assertChatsButton();
			Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
			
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
		logger.info("Starting of testBottomNavigationChats method");
		
		try {
			multiBatchAnnouncementPage.clickOnChatsIcon();
			
			//Assertion for label Chats in Home Page
			String lblChats=multiBatchAnnouncementPage.assertChatsButton();
			Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
			
		} catch (Exception e) {
			Assert.fail("Exception occured while testing  Bottom Navigation Chats : " + e.getMessage());
			logger.error("Error occured while testing  Bottom Navigation Chats",e);
		}
	
		logger.info("Ending of testBottomNavigationChats method");
	}

	@Test(priority = 5, description = "Verify Multi-Batch Annocument in MoreOptions ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Multi-Batch Annocument in MoreOptions.") 
	@Story(" Verify Multi-Batch Annocument in MoreOptions.")
	public void testMultiBatchAnnocument() {
		logger.info("Starting of testMultiBatchAnnocument method");
		
		try {
			multiBatchAnnouncementPage.clickOnMoreOptionsFAB();
			
			//Assertion for label MultiBatchAnnouncement in MoreOptionsFAB PopUp
			String lblMultiBatchAnnouncement=multiBatchAnnouncementPage.assertMultiBatchAnnouncement();
			Assert.assertEquals(lblMultiBatchAnnouncement,expectedAssertionsProp.getProperty("chats.lblMultiBatchAnnouncement"));
			
			multiBatchAnnouncementPage.clickOnMultiBatchAnnocument();
			
			//Assertion for Title Make Announcement 
			String lblMakeAnnouncement=multiBatchAnnouncementPage.assertMakeAnnouncement();
			Assert.assertEquals(lblMakeAnnouncement,expectedAssertionsProp.getProperty("chats.lblMakeAnnouncement"));
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Multi-Batch Annocument : " + e.getMessage());
			logger.error("Error occured while testing Multi-Batch Annocument",e);
		}
	
		logger.info("Ending of testMultiBatchAnnocument method");
	}
	
	@Test(priority = 6, description = "Verify Select Batches in  Make Announcement ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Select Batches in  Make Announcement.") 
	@Story(" Verify SelectBatches in  Make Announcement.")
	public void testSelectBatches() {
		logger.info("Starting of testSelectBatches method");

		try {
			multiBatchAnnouncementPage.clickOnSelectBatches(testDataProp.getProperty("make.announcement.for.SelectBatches"),testDataProp.getProperty("make.announcement.for.add.SelectBatches"));
			
			//Assertion for Title Select Batches 
			String imgAddOnSelectBatches=multiBatchAnnouncementPage.assertSelectBatches();
			Assert.assertEquals(imgAddOnSelectBatches,expectedAssertionsProp.getProperty("chats.imgSelectBatches"));
			
			multiBatchAnnouncementPage.clickOnDoneButton();
			
			//Assertion for Title MakeAnnouncement 
			String lblMakeAnnouncement=multiBatchAnnouncementPage.assertMakeAnnouncement();
			Assert.assertEquals(lblMakeAnnouncement,expectedAssertionsProp.getProperty("chats.lblMakeAnnouncement"));	
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Select Batches : " + e.getMessage());
			logger.error("Error occured while testing Selet Batches",e);
		}
		logger.info("Ending of testSelectBatches method");
	}
	
	@Test(priority = 7, description = "Make Announcement with attachments like Document,Image,VoiceMemo and Text")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Make Announcement with attachments like Document,Image,VoiceMemo and Text.") 
	@Story("Make Announcement with Attachments.")
	public void testMakeAnnouncement() {
		logger.info("Starting of testMakeAnnouncement method");
		
		try {
			multiBatchAnnouncementPage.clickOnAttachDocumentFile();
			
			//Assertion for Title MakeAnnouncement 
			String lblMakeAnnouncement=multiBatchAnnouncementPage.assertMakeAnnouncement();
			Assert.assertEquals(lblMakeAnnouncement,expectedAssertionsProp.getProperty("chats.lblMakeAnnouncement"));
			
			multiBatchAnnouncementPage.clickOnAttachImageFile();
			
			//Assertion for Title MakeAnnouncement 
			String lblMakeAnnouncement1=multiBatchAnnouncementPage.assertMakeAnnouncement();
			Assert.assertEquals(lblMakeAnnouncement1,expectedAssertionsProp.getProperty("chats.lblMakeAnnouncement"));
			
			multiBatchAnnouncementPage.clickOnAudioRecordButton();
			
			//Assertion for Title MakeAnnouncement 
			String lblMakeAnnouncement2=multiBatchAnnouncementPage.assertMakeAnnouncement();
			Assert.assertEquals(lblMakeAnnouncement2,expectedAssertionsProp.getProperty("chats.lblMakeAnnouncement"));
			
			multiBatchAnnouncementPage.clickOnSendTextMsg(testDataProp.getProperty("text.message"));
			
			//Assertion for label Chats in Home Page
			String lblChats=multiBatchAnnouncementPage.assertChatsButton();
			Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));
		} catch (Exception e) {
			Assert.fail("Exception occured while testing Make Annocument : " + e.getMessage());
			logger.error("Error occured while testing Make Annocument",e);
		}
		logger.info("Ending of testMakeAnnouncement method");
	}
	
	@Parameters({"udid1"})
	@AfterClass
	public void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method");
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			logger.error("Error occured while testing quitDriver",e);
		}
		logger.info("Ending of quitDriver method");
	}
}