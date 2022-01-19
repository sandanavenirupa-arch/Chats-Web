package com.classplusapp.mobile.chat.tests.tutor.negative.scenarios;

import org.apache.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.LoginPage;
import com.classplusapp.mobile.chat.pages.negative.scenarios.ChatsPage;
import com.classplusapp.mobile.chat.pages.tutor.StudentGroupsPage;
import com.classplusapp.mobile.chat.tests.login.BaseMobileAutomationTest;
import com.classplusapp.vo.MobileConfigurationVO;

public class StudentGroupsTest extends BaseMobileAutomationTest {
	public static final Logger logger = Logger.getLogger(ChatsTest.class.getName());
	
	private LoginPage tutorLoginPage = null;
	private ChatsPage chatsPage = null;
	private StudentGroupsPage studentsGroupPage = null;
	
	@BeforeClass
	@Parameters({ "deviceName2", "udid2", "platformName2", "platformVersion2" })
	public void initClass(String deviceName1, String udid1, String platformName1, String platformVersion1)throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName1, udid1, platformName1,	platformVersion1);
		this.initMobileDriver(mobileConfigurationVO);

		this.tutorLoginPage = new LoginPage(this.getMobileDriver(udid1));
		this.chatsPage = new ChatsPage(this.getMobileDriver(udid1));
		this.studentsGroupPage= new StudentGroupsPage(this.getMobileDriver(udid1));


		logger.info("Ending of initClass method in ChatsLoginTest");
	}
	
	 @Test(priority = 1, description = "Click On clickOnInformationIcon Number")
	  public void testInformationIcon() {
	  logger.info("Starting of  method clickOnInformationIcon");
	  
	  tutorLoginPage.clickOnInformationIcon();
	  
	  logger.info("Ending of clickOnInformationIcon method");
	 }
	  
	@Test(priority = 2, description = "Click On clickOnChangeEvironment Number")
	public void testChangeEnvironment() {
		logger.info("Starting of  method clickOnChangeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
	
		logger.info("Ending of clickOnChangeEnvironment method");
	}

	@Test(priority = 3, description = "Set Mobile number")
	public void testloginWithValidMobileNumber() {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"));

		logger.info("Ending of login method");
	}

	@Test(priority = 4, description = "Verify your Mobile Number Page")
	public void testOTPVerify() {
		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"));

		logger.info("Ending of verifyOTP method");
	}

	@Test(priority = 5, description = "close popup")
	public void testCloseButton() {
		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnCloseButton();

		logger.info("Ending of clickOnClose method");
	}

	@Test(priority = 6, description = "clickonChats")
	public void testBottomNavigationChatsIcon() {
		logger.info("Starting of clickOnChats method");

		chatsPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}
	
	@Test(priority = 7, description = "Click on StudentGroups")
	public void testStudentGroupsLink() {
		logger.info("Starting of clickOnStudentGroups method");

		studentsGroupPage.clickOnStudentGroups();

		logger.info("Ending of clickOnStudentGroups method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 8, description = "searchElement With BlankSpace")
	public void searchElementWithBlankSpace(String deviceName, String udid) {
		logger.info("Starting of searchElementWithBlankSpace method");

		chatsPage.searchElementWithBlankSpace();

		logger.info("Ending of searchElementWithBlankSpace method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 9, description = "searchElement with InvalidText")
	public void searchElementWithInvalidText(String deviceName, String udid) {
		logger.info("Starting of searchElementWithInvalidText method");

		chatsPage.searchElementWithInvalidText();

		logger.info("Ending of searchElementWithInvalidText method");
	}
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 10, description = "searchElement with InvalidNumber")
	public void searchElementWithInvalidNumber(String deviceName, String udid) {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		chatsPage.searchElementWithInvalidNumber();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}
	
	@Test(priority = 11, description = "searchElement with emojis")
	public void searchElementWithEmojis() {
		logger.info("Starting of searchElementWithEmojis method");

		chatsPage.searchElementWithEmoji();

		logger.info("Ending of searchElementWithEmojis method");
	}
}
