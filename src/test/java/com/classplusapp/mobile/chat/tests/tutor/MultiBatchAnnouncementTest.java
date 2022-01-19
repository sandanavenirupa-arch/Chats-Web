package com.classplusapp.mobile.chat.tests.tutor;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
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

@Epic("Chats Multi-Batch-Announcement Test at Tutor End")
@Feature("Make Announcement")
public class MultiBatchAnnouncementTest  extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(MultiBatchAnnouncementTest.class.getName());
	
	private LoginPage tutorLoginPage = null;
	private MultiBatchAnnouncementPage multiBatchAnnouncementPage = null;

	@BeforeClass
	@Parameters({  "tutorNumber","otp","deviceName1", "udid1", "platformName1", "platformVersion1" })
	public void initMultiBatchAnnouncementClass(String tutorNumber,String otp,String deviceName1, String udid1, String platformName1, String platformVersion1)	throws Exception {
		logger.info("Starting of initMultiBatchAnnouncementClass method in MultiBatchAnnouncementTest");

		//Initializing MobileConfiguration Page Objects
		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,	platformVersion1);
		this.initMobileDriver(mobileConfigurationVO);

		//Initializing Page Objects
		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		//this.appLogin("8076767315","1234","udid");
		this.multiBatchAnnouncementPage = new MultiBatchAnnouncementPage(this.getMobileDriver(udid1));

		logger.info("Ending of initMultiBatchAnnouncementClass method in MultiBatchAnnouncementTest");
	}

	@Test(priority = 1, description = "Change Environment in CLP-Staging")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Change Environment in CLP-Staging.") 
	@Story(" Change Environment in CLP-Staging.")
	public void testChangeEnvironment() {
		logger.info("Starting of testChangeEnvironment method ");

		tutorLoginPage.clickOnInformationIcon();
		
		//Assertion for 1-clp.staging Page Title
		String lblClpStaging = tutorLoginPage.assertChangeEnvironment();
		Assert.assertEquals(lblClpStaging, expectedAssertionsProp.getProperty("1-clp.staging"));
		
		tutorLoginPage.clickOnChangeEnvironment();

		//Assertion for LoginOrSignUp Page Title
		String lblLoginOrSignUp = tutorLoginPage.assertLoginOrSignUp();
		Assert.assertEquals(lblLoginOrSignUp, expectedAssertionsProp.getProperty("login.or.signup"));

		logger.info("Ending of testChangeEnvironment method");
	}

	@Parameters({ "tutorNumber"})
	@Test(priority = 2, description = "Set Mobile Number in Login or SignUp.")
	@Severity(SeverityLevel.BLOCKER)
	@Description("Test Description: Set Mobile Number in Login or SignUp.") 
	@Story(" Set Mobile Number in Login or SignUp.")
	public void testLoginWithValidNumber(String tutorNumber) {
		logger.info("Starting of testLoginWithValidNumber method");

		tutorLoginPage.setMobileNumber(tutorNumber);
		
		//Assertion for Verify Your Mobile Number Page Title
		String lblverifyNumber = tutorLoginPage.assertVerifyYourMobileNumber();
		Assert.assertEquals(lblverifyNumber, expectedAssertionsProp.getProperty("verify.your.mobilenumber"));

		logger.info("Ending of testLoginWithValidNumber method");
	}

	@Parameters({ "otp"})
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
		multiBatchAnnouncementPage.clickOnChatsIcon();
		
		//Assertion for label Chats in Home Page
		String lblChats=multiBatchAnnouncementPage.assertChatsButton();
		Assert.assertEquals(lblChats,expectedAssertionsProp.getProperty("bottomNavigation.lblChats"));		
		
		logger.info("Ending of testChatsBottomNavigationIcon method");
	}

	@Test(priority = 5, description = "Verify MultiBatchAnnocument in MoreOptions ")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify MultiBatchAnnocument in MoreOptions.") 
	@Story(" Verify MultiBatchAnnocument in MoreOptions.")
	public void testMultiBatchAnnocument() {
		logger.info("Starting of testMultiBatchAnnocument method");
		
		multiBatchAnnouncementPage.clickOnMoreOptionsFAB();
		
		//Assertion for label MultiBatchAnnouncement in MoreOptionsFAB PopUp
		String lblMultiBatchAnnouncement=multiBatchAnnouncementPage.assertMultiBatchAnnouncement();
		Assert.assertEquals(lblMultiBatchAnnouncement,expectedAssertionsProp.getProperty("chats.lblMultiBatchAnnouncement"));
		
		multiBatchAnnouncementPage.clickOnMultiBatchAnnocument();
		
		//Assertion for Title Make Announcement 
		String lblMakeAnnouncement=multiBatchAnnouncementPage.assertMakeAnnouncement();
		Assert.assertEquals(lblMakeAnnouncement,expectedAssertionsProp.getProperty("chats.lblMakeAnnouncement"));

		logger.info("Ending of testMultiBatchAnnocument method");
	}
	
	@Test(priority = 6, description = "Verify Select Batches in  Make Announcement ")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify Select Batches in  Make Announcement.") 
	@Story(" Verify SelectBatches in  Make Announcement.")
	public void testSelectBatches() {
		logger.info("Starting of testOnSelectBatches method");

		multiBatchAnnouncementPage.clickOnSelectBatches(testDataProp.getProperty("make.announcement.for.SelectBatches"),testDataProp.getProperty("make.announcement.for.add.SelectBatches"));
		
		//Assertion for Title Select Batches 
		String imgAddOnSelectBatches=multiBatchAnnouncementPage.assertSelectBatches();
		Assert.assertEquals(imgAddOnSelectBatches,expectedAssertionsProp.getProperty("chats.imgSelectBatches"));
		
		multiBatchAnnouncementPage.clickOnDoneButton();
		
		//Assertion for Title MakeAnnouncement 
		String lblMakeAnnouncement=multiBatchAnnouncementPage.assertMakeAnnouncement();
		Assert.assertEquals(lblMakeAnnouncement,expectedAssertionsProp.getProperty("chats.lblMakeAnnouncement"));

		logger.info("Ending of testOnSelectBatches method");
	}
	
	@Test(priority = 7, description = "Make Announcement with attachments like Document,Image,VoiceMemo and Text")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Make Announcement with attachments like Document,Image,VoiceMemo and Text.") 
	@Story("Make Announcement with Attachments.")
	public void testMakeAnnouncement() {
		logger.info("Starting of testAttachDocumentFile method");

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

		logger.info("Ending of testAttachDocumentFile method");
	}

	@Parameters({"udid1"})
	@AfterClass
	public void quitDriver(String udid1) {
		logger.info("Starting of quitDriver method");
		try {
			quitMobileDriver(udid1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.info("Ending of quitDriver method");
	}
}


