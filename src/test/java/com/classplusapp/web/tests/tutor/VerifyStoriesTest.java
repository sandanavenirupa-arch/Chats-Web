package com.classplusapp.web.tests.tutor;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.student.StudentConversationPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class VerifyStoriesTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver studentDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage studChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;
	private StudentConversationPage studentConversationPage = null;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, ORG_CODE, TUTOR_MOBILENUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		this.studentDriver = super.loginClassPlusSite(browser, ORG_CODE, STUDENTONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
		this.studChatsPage = new ChatsPage(this.studentDriver);

		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);
		this.studentConversationPage = new StudentConversationPage(this.studentDriver);

		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}

	@Test(priority = 1, description = "Verify Tutor can able to add a video which should be display in the chat page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to add a video which should be display in the chat page")
	@Story("Verify Tutor can able to add a video which should be display in the chat page")
	public void testAddVideo() {
		logger.info("Starting of testAddVideo method");

		try {
			tutorChatsPage.clickOnBatchsTab();

			assertTrue(tutorConversationPage.getIconSearch());
			tutorChatsPage.setSearchBar(testDataProp.getProperty(SEARCH_FOR_BATCH));

			String lblSearchBatchName = tutorConversationPage.getSearchBatchNameLabel();
			Assert.assertEquals(lblSearchBatchName, expectedAssertionsProp.getProperty(SEARCH_BATCH_NAME));

			tutorChatsPage.clickOnBatch();

			String lblVideoTab = tutorConversationPage.getVideosTabTxt();
			Assert.assertEquals(lblVideoTab, expectedAssertionsProp.getProperty(VIDEO_TAB_TXT));

			tutorConversationPage.clickOnVideosTab();

			String lblVideos = tutorConversationPage.getVideosTxt();
			Assert.assertEquals(lblVideos, expectedAssertionsProp.getProperty(VIDEOS_TXT));

			String lblChatLabel = tutorConversationPage.getAddButtonTxt();
			Assert.assertEquals(lblChatLabel, expectedAssertionsProp.getProperty(BUTTON_ADD_VIDEO_TXT));

			tutorConversationPage.clickOnAddButton();

			String lblNewVideoTxt = tutorConversationPage.getNewVideoTxt();
			Assert.assertEquals(lblNewVideoTxt, expectedAssertionsProp.getProperty(NEW_VIDEO_TXT));

			tutorConversationPage.clickOnNewVideo();

			String headerAddVideoTxt = tutorConversationPage.getHeaderAddVideoTxt();
			Assert.assertEquals(headerAddVideoTxt, expectedAssertionsProp.getProperty(HEADER_ADD_VIDEO_TXT));

			String pasteLinkTxt = tutorConversationPage.getPasteLinkTxt();
			Assert.assertEquals(pasteLinkTxt, expectedAssertionsProp.getProperty(PASTE_LINK__TXT));

			tutorConversationPage.clickOnPasteLink();

			String checkVideoButtonTxt = tutorConversationPage.getCheckVideoButtonTxt();
			Assert.assertEquals(checkVideoButtonTxt, expectedAssertionsProp.getProperty(CHECK_VIDEO_BUTTON_TXT));

			tutorConversationPage.clickOnCheckVideo();

			String headerYouTubeLinkTxt = tutorConversationPage.getHeaderYoutubeLinkTxt();
			Assert.assertEquals(headerYouTubeLinkTxt, expectedAssertionsProp.getProperty(LABEL_HEADER_YOUTUBE_LINK));

			tutorConversationPage.clickOnCheckVideo();

			String successTxt = tutorConversationPage.getSuccessTxt();
			Assert.assertEquals(successTxt, expectedAssertionsProp.getProperty(SUCCESS_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Video\" : " + e.getMessage());
			logger.error("Error occured while testing Add Video", e);
		}

		logger.info("Ending of testAddVideo method");
	}

	@Test(priority = 2, description = "Verify Tutor can able to view the video in batch chat group")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to view the video in batch chat group")
	@Story("Verify Tutor can able to view the video in batch chat group")
	public void testViewVideoMessageInBatch() {
		logger.info("Starting of testViewVideoMessageInBatch method");

		try {
			// Tutor end
			super.testChatsTab(tutorChatsPage);
			tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_BATCH));
			tutorChatsPage.clickOnBatchChatGroup(testDataProp.getProperty(SEARCH_FOR_BATCH));

			// Assertion for Batch label
			String LblBatchGroupHeaderName = tutorChatsPage.getBatchGroupHeaderNameTxt();
			Assert.assertEquals(LblBatchGroupHeaderName, expectedAssertionsProp.getProperty(BATCH_NAME_TXT));

			String lblVideoAddedTxt = tutorChatsPage.getVideoAddedInBatchesTxt();
			Assert.assertEquals(lblVideoAddedTxt, expectedAssertionsProp.getProperty(LABEL_VIDEO_ADDED));

			// studentEnd
			super.testChatsTab(studChatsPage);
			studChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_BATCH));
			studChatsPage.clickOnBatchChatGroup(testDataProp.getProperty(SEARCH_FOR_BATCH));

			// Assertion for Batch label
			String LblBatchGroupHeaderNameStudentEnd = studChatsPage.getBatchGroupHeaderNameTxt();
			Assert.assertEquals(LblBatchGroupHeaderNameStudentEnd, expectedAssertionsProp.getProperty(BATCH_NAME_TXT));

			String lblVideoAddedTxtAtStudentEnd = studChatsPage.getVideoAddedInBatchesTxt();
			Assert.assertEquals(lblVideoAddedTxtAtStudentEnd, expectedAssertionsProp.getProperty(LABEL_VIDEO_ADDED));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Video Added In Batch\" : " + e.getMessage());
			logger.error("Error occured while testing Video Added In Batch", e);
		}

		logger.info("Ending of testViewVideoMessageInBatch method");
	}

	@Test(priority = 3, description = "Verify Tutor can able to delete a video")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Tutor can able to delete a video")
	@Story("Verify Tutor can able to delete a video")
	public void testDeleteVideo() {
		logger.info("Starting of testDeleteVideo method");

		try {

			tutorChatsPage.clickOnBatchsTab();

			assertTrue(tutorConversationPage.getIconSearch());

			tutorChatsPage.setSearchBar(testDataProp.getProperty(SEARCH_FOR_BATCH));

			String lblSearchBatchName = tutorConversationPage.getSearchBatchNameLabel();
			Assert.assertEquals(lblSearchBatchName, expectedAssertionsProp.getProperty(SEARCH_BATCH_NAME));

			tutorChatsPage.clickOnBatch();

			String lblVideoTab = tutorConversationPage.getVideosTabTxt();
			Assert.assertEquals(lblVideoTab, expectedAssertionsProp.getProperty(VIDEO_TAB_TXT));

			tutorConversationPage.clickOnVideosTab();

			String folderNameTxt = tutorConversationPage.getFolderNameTxt();
			Assert.assertEquals(folderNameTxt, expectedAssertionsProp.getProperty(LABEL_VIDEO_FOLDER_NAME));

			tutorConversationPage.clickOnThreeDottedVerticalIcon();

			String deleteVideoTxt = tutorConversationPage.getDeleteVideoTxt();
			Assert.assertEquals(deleteVideoTxt, expectedAssertionsProp.getProperty(LABEL_DELETE_VIDEO));

			tutorConversationPage.clickOnDeleteVideo();

			String deleteInfoTxt = tutorConversationPage.getDeleteInfoTxt();
			Assert.assertEquals(deleteInfoTxt, expectedAssertionsProp.getProperty(LABEL_DELETE_INFO));

			String deleteVideoButtonTxt = tutorConversationPage.getDeleteVideoButtonTxt();
			Assert.assertEquals(deleteVideoButtonTxt, expectedAssertionsProp.getProperty(LABEL_DELETE_VIDOE_BUTTON));

			tutorConversationPage.clickOnDeleteVideoButton();

			String successTxt = tutorConversationPage.getSuccessTxt();
			Assert.assertEquals(successTxt, expectedAssertionsProp.getProperty(SUCCESS_TXT));

			// validating whether batch deleted or not

			tutorConversationPage.clickOnSearchVideos();

			String emptyHeadingTxt = tutorConversationPage.getEmptyHeadingTxt();
			Assert.assertEquals(emptyHeadingTxt, expectedAssertionsProp.getProperty(EMPTY_HEADING_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Video\" : " + e.getMessage());
			logger.error("Error occured while testing Delete Video", e);
		}

		logger.info("Ending of testDeleteVideo method");
	}

	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (tutorDriver != null && studentDriver != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.TUTOR_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}
}
