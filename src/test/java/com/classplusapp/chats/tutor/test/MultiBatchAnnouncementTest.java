package com.classplusapp.chats.tutor.test;

import org.apache.log4j.Logger;
import org.junit.BeforeClass;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chats.login.pages.StudentLoginPage;
import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.test.BaseMobileAutomationTest;
import com.classplusapp.chats.login.test.StudentLoginTest;
import com.classplusapp.chats.student.pages.StudentToTutorConversationPage;
import com.classplusapp.chats.tutor.pages.MultiBatchAnnouncementPage;
import com.classplusapp.chats.tutor.pages.TutorToStudentConversationPage;
import com.classplusapp.vo.MobileConfigurationVO;

public class MultiBatchAnnouncementTest  extends BaseMobileAutomationTest {

//	private TutorToStudentConversationPage tutorToStudentConversationPage = null;

	//private TutorBatchesPage tutorbatchesPage = null;

	private TutorLoginPage tutorLoginPage = null;
	
	private MultiBatchAnnouncementPage multiBatchAnnouncementPage = null;

//	private VisualComparisionPage visualComparisionPage = null;

	public static final Logger logger = Logger.getLogger(StudentLoginTest.class.getName());


	@BeforeClass 
	@Parameters({ "deviceName1", "udid1", "platformName1", "platformVersion1", "deviceName2", "udid2", "platformName2", "platformVersion2"})
	public void initClass(String deviceName, String udid, String platformName,String platformVersion)
			throws Exception {
		logger.info("Starting of initClass method in ChatsLoginTest");

		MobileConfigurationVO mobileConfigurationVO = new MobileConfigurationVO(deviceName, udid, platformName,platformVersion);

		this.initMobileDriver(mobileConfigurationVO);
		
		this.tutorLoginPage = new TutorLoginPage(this.getMobileDriver(udid));
		
		this.multiBatchAnnouncementPage = new MultiBatchAnnouncementPage(this.getMobileDriver(udid));
	
		logger.info("Ending of initClass method in ChatsLoginTest");
	}
	
	
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 1, description = "Click on None Of The Above Popup")
	public void noneOfTheAbovePopup(String deviceName, String udid) {
		logger.info("Starting of noneOfTheAbovePopup method");

		tutorLoginPage.clickOnNoneOfTheAbove(SCREEN_ID.NONE_OF_THE_ABOVE, deviceName);

		logger.info("Ending of noneOfTheAbovePopup method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 2, description = "Click On clickOnInformationIcon Number")
	public void clickOnInformationIcon(String deviceName, String udid) {
		logger.info("Starting of  method clickOnInformationIcon");

		tutorLoginPage.clickOnInformationIcon();

		logger.info("Ending of clickOnInformationIcon method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 3, description = "Click On clickOnChangeEvironment Number")
	public void clickOnChangeEnvironment(String deviceName, String udid) {
		logger.info("Starting of  method clickOnChangeEnvironment");

		tutorLoginPage.clickOnChangeEnvironment();
		this.noneOfTheAbovePopup(deviceName, udid);

		logger.info("Ending of clickOnChangeEnvironment method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 4, description = "Set Mobile number")
	public void loginWithMobileNumber(String deviceName, String udid) {
		logger.info("Starting of login method");

		tutorLoginPage.setMobileNumber(testDataProp.getProperty("login.chats.tutor.mobile.number"),
				SCREEN_ID.CLASSPLUS_LOGIN, deviceName);

		String actualTitle = "Verify your mobile number";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("verify.otp.page.title"));

		logger.info("Ending of login method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 5, description = "Verify your Mobile Number Page")
	public void verifyOTP(String deviceName, String udid) {
		logger.info("Starting of verifyOTP method");

		tutorLoginPage.verifyYourMobileNumberPage(testDataProp.getProperty("login.tutor.otp"),
				SCREEN_ID.VERIFY_MOBILE_NUMBER, deviceName);

		String actualTitle = "CLASSPLUS";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("dashboard.page.title"));

		logger.info("Ending of verifyOTP method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 6, description = "close popup")
	public void clickOnClose(String deviceName, String udid) {
		logger.info("Starting of clickOnClose method");

		tutorLoginPage.clickOnClose();

		logger.info("Ending of clickOnClose method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 7, description = "clickonChats")
	public void clickOnChats(String deviceName, String udid) {
		logger.info("Starting of clickOnChats method");

		multiBatchAnnouncementPage.clickOnChatsIcon();

		logger.info("Ending of clickOnChats method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 8, description = "clickOnMoreOptionsIcon")
	public void clickOnMoreOptionsIcon(String deviceName, String udid) {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		multiBatchAnnouncementPage.clickOnmoreOptionsIcon();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 9, description = "multiBatchAnnocument")
	public void clickOnMultiBatchAnnocument(String deviceName, String udid) {
		logger.info("Starting of clickOnMultiBatchAnnocument method");

		multiBatchAnnouncementPage.clickOnmultiBatchAnnocument();

		logger.info("Ending of clickOnMultiBatchAnnocument method");
	}
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 10, description = "clickOnSelectBatches")
	public void clickOnSelectBatches(String deviceName, String udid) throws InterruptedException {
		logger.info("Starting of clickOnSelectBatches method");

		multiBatchAnnouncementPage.clickOnSelectBatches(testDataProp.getProperty("make.announcement.for.SelectBatches"));

		logger.info("Ending of clickOnSelectBatches method");
	}
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 11, description = "clickOnSelectAddBatches")
	public void clickOnSelectAddBatches(String deviceName, String udid) throws InterruptedException {
		logger.info("Starting of clickOnSelectAddBatches method");

		multiBatchAnnouncementPage.clickOnSelectAddBatches(testDataProp.getProperty("make.announcement.for.add.SelectBatches"));

		logger.info("Ending of clickOnSelectAddBatches method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 12, description = "addAttachment")
	public void clickOnAttachDocumentFile(String deviceName, String udid) throws InterruptedException {
		logger.info("Starting of clickOnAddAttachment method");

		multiBatchAnnouncementPage.clickOnAttachDocumentFile();

		logger.info("Ending of clickOnAddAttachment method");
	}
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 13, description = "SelectImage")
	public void clickOnAttachImageFile(String deviceName, String udid) throws InterruptedException {
		logger.info("Starting of clickOnSelectImage method");

		multiBatchAnnouncementPage.clickOnAttachImageFile();

		logger.info("Ending of clickOnSelectImage method");
	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 14, description = "audioRecordButton")
	public void clickOnAudioRecordButton(String deviceName, String udid) throws InterruptedException {
		logger.info("Starting of clickOnAudioRecordButton method");

		multiBatchAnnouncementPage.clickOnAudioRecordButton();

		logger.info("Ending of clickOnAudioRecordButton method");
	}
	@Parameters({ "deviceName", "udid" })
	@Test(priority = 15, description = "textMsg")
	public void clickOnSendTextMsg(String deviceName, String udid) throws InterruptedException {
		logger.info("Starting of clickOnTextMsg method");

		multiBatchAnnouncementPage.clickOnSendTextMsg(testDataProp.getProperty("text.message"));

		logger.info("Ending of clickOnTextMsg method");
	}
	
}


