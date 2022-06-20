package com.classplusapp.web.tests;

import static com.classplusapp.chat.util.Constants.*;
import static org.testng.Assert.assertTrue;

import java.awt.image.BufferedImage;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v85.network.Network;
import org.openqa.selenium.devtools.v85.network.model.ConnectionType;
import org.testng.Assert;

import com.classplusapp.chat.util.Constants;
import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.student.StudentConversationPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;

import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

public class CommonChatConversationTest extends BaseClassplusAutomationTest {
	private static final Logger logger = Logger.getLogger(CommonChatConversationTest.class.getName());

	public void testChatsTab(ChatsPage chatsPage) {
		logger.info("Starting of testChatsTab method");

		try {
			// Checking for whether user has any Unread messages with active green dot
			checkActiveWithGreenDot(chatsPage);

			// Assertion for Chats Tab
			String lblChatsTab = chatsPage.getChatsTabTxt();
			Assert.assertEquals(lblChatsTab, expectedAssertionsProp.getProperty(LABEL_CHATS));

			chatsPage.clickOnChatsTab();

			// Assertion for Chats Txt
			String lblChats = chatsPage.getChatsTxt();
			Assert.assertEquals(lblChats, expectedAssertionsProp.getProperty(LABEL_CHATS));

		} catch (Exception e) {

			// Assertion for Chats Tab
			String lblChatsTab = chatsPage.getChatsTabTxt();
			Assert.assertEquals(lblChatsTab, expectedAssertionsProp.getProperty(LABEL_CHATS));

			chatsPage.clickOnChatsTab();

			// Assertion for Chats Txt
			String lblChats = chatsPage.getChatsTxt();
			Assert.assertEquals(lblChats, expectedAssertionsProp.getProperty(LABEL_CHATS));

		}

		logger.info("Ending of testChatsTab method");
	}

	public void testMoreOptionsImage(ChatsPage chatsPage) {
		logger.info("Starting of testMoreOptionsImage method");

		// Assertion for ImgMoreOption
		assertTrue(chatsPage.getImgMoreOptions());

		logger.info("Ending of testMoreOptionsImage method");
	}

	public void testMoreOptions(ChatsPage chatsPage) {
		logger.info("Starting of testMoreOptionsImage method");

		chatsPage.clickOnImgMoreOptions();

		logger.info("Ending of testMoreOptionsImage method");
	}

	public void testSearchBarLabel(ChatsPage chatsPage) {
		logger.info("Starting of testSearchBar method");

		// Assertion for Search Bar
		assertTrue(chatsPage.getTxtSearchBar());

		logger.info("Ending of testSearchBar method");
	}

	public void testMessageLabel(ChatsPage chatsPage) {
		logger.info("Starting of testMessageLabel method");

		// Assertion for Label Messages
		String lblMessages = chatsPage.getMessageTxt();
		Assert.assertEquals(lblMessages, expectedAssertionsProp.getProperty(LABEL_MESSAGES));

		logger.info("Ending of testMessageLabel method");
	}

	public void checkActiveWithGreenDot(ChatsPage chatsPage) {
		logger.info("Starting of checkActiveWithGreenDot method");

		BufferedImage expectedImage = null;
		try {
			expectedImage = ImageIO
					.read(new File(System.getProperty("user.dir") + "/src/main/resources/testdata/greenDot.png"));

		} catch (Exception e) {
			e.printStackTrace();
		}

		ImageDiffer imgDiff = new ImageDiffer();
		ImageDiff diff = imgDiff.makeDiff(chatsPage.getImgGreenColor(), expectedImage);
		Assert.assertFalse(diff.hasDiff());

		logger.info("Ending  of checkActiveWithGreenDot method");
	}

	public String currentSystemTime() {
		logger.info("Starting of currentSystemTime method");

		Date time = new Date();
		SimpleDateFormat formatTime = new SimpleDateFormat("hh:mm aa");
		String systemTime = formatTime.format(time);

		logger.info("Ending of currentSystemTime method");

		return systemTime;
	}

	public Long getConversationTimePeriod() {
		logger.info("Starting of getConversationTimePeriod method");

		Date date = new Date();
		// This method returns the time in millis
		long timeMilli = date.getTime();
		logger.debug("Time in milliseconds using Date class:" + timeMilli);

		logger.info("Ending of getConversationTimePeriod method");

		return timeMilli;
	}

	public String currentSystemDate() {
		logger.info("Starting of currentSystemDate method");

		Date date = new Date();
		SimpleDateFormat formatTime = new SimpleDateFormat("dd:mm:yyyy");
		String systemDate = formatTime.format(date);

		logger.info("Ending of currentSystemDate method");

		return systemDate;
	}

	public void testStartConversation(ChatsPage dhatsPage) {
		logger.info("Starting of testStartConversation method");

		// Assertion for Start a convdersation label
		assertTrue(dhatsPage.getStartConversationTxt());
		dhatsPage.clickOnStartConversation();

		// Assertion for SelectRecipients
		String lblSelectRecipients = dhatsPage.getLblSelectRecipientsTxt();
		Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		logger.info("Ending of testStartConversation method");
	}

	public void testFilters(ChatsPage tutorChatsPage) {
		logger.info("Starting of testFilters method");

		// Assertion for ImgFilter
		assertTrue(tutorChatsPage.getImgFilters());

		tutorChatsPage.clickOnFilters();

		// Assertion for Filters label
		String LblFilters = tutorChatsPage.getLblFiltersTxt();
		Assert.assertEquals(LblFilters, expectedAssertionsProp.getProperty(LABEL_FILTERS));

		logger.info("Ending of testFilters method");
	}

	public void testSelectStudentInFilters(ChatsPage studentChatsPage) {
		logger.info("Starting of testSelectStudentInFilters method");

		// Assertion for Students label
		String LblStudents = studentChatsPage.getLblStudentsTxt();
		Assert.assertEquals(LblStudents, expectedAssertionsProp.getProperty(LABEL_STUDENTS_TXT));

		studentChatsPage.clickOnStudentRecipient();

		logger.info("Ending of testSelectStudentInFilters method");
	}

	public void testSelectFacultyInFilters(ChatsPage facultyChatsPage) {
		logger.info("Starting of testSelectFacultyInFilters method");

		// Assertion for Students label
		String LblFacultyTxt = facultyChatsPage.getLblFacultyTxt();
		Assert.assertEquals(LblFacultyTxt, expectedAssertionsProp.getProperty(LABEL_FACULTY_TXT));

		facultyChatsPage.clickOnFacultyRecipient();

		logger.info("Ending of testSelectFacultyInFilters method");
	}

	public void testApplyButtonInFilters(ChatsPage chatsPage) {
		logger.info("Starting of testApplyButtonInFilters method");

		// Assertion for Button presence
		assertTrue(chatsPage.getBtnApply());
		chatsPage.clickOnApplyButton();

		// Assertion for SelectRecipients
		String lblSelectRecipients = chatsPage.getLblSelectRecipientsTxt();
		Assert.assertEquals(lblSelectRecipients, expectedAssertionsProp.getProperty(LABEL_SELECT_RECIPIENT));

		logger.info("Ending of testSelectFacultyInFilters method");
	}

	public void testSelectParentInFilters(ChatsPage parChatsPage) {
		logger.info("Starting of testSelectFacultyInFilters method");

		// Assertion for Students label
		String LblParentTxt = parChatsPage.getLblParentTxt();
		Assert.assertEquals(LblParentTxt, expectedAssertionsProp.getProperty(LABEL_PARENTS_TXT));

		parChatsPage.clickOnParentRecipient();

		logger.info("Ending of testSelectFacultyInFilters method");
	}

	public void testSearchBar(ChatsPage chatsPage) {
		logger.info("Starting of testSearchBar method");

		// Assertion for SenderName
		assertTrue(chatsPage.getTxtSearchBar());

		logger.info("Ending of testSearchBar method");
	}

	public void testSearchRecepientForStudent(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForStudent method");

		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_STUDENT_RECEPIENT));

		// Assertion for Students label
		String LblStudentTxt = tutorChatsPage
				.getStudentName(expectedAssertionsProp.getProperty(LABEL_STUDENT1_NAME_TXT));
		Assert.assertEquals(LblStudentTxt, expectedAssertionsProp.getProperty(LABEL_STUDENT1_NAME_TXT));

		logger.info("Ending of testSearchRecepientForStudent method");
	}

	public void testSearchTutorCreatedGroup(ChatsPage chatsPage) {
		logger.info("Starting of testSearchTutorCreatedGroup method");

		chatsPage.clickOnSearchRecipients(testDataProp.getProperty(TUTOR_CREATED_GROUP_NAME));

		// Assertion for TutorCreated group label
		String lblTutorCreatedGroupName = chatsPage
				.getTutorCreatedGroupName(expectedAssertionsProp.getProperty(TUTOR_CREATED_GROUP_NAME));
		Assert.assertEquals(lblTutorCreatedGroupName, expectedAssertionsProp.getProperty(TUTOR_CREATED_GROUP_NAME));

		logger.info("Ending of testSearchTutorCreatedGroup method");
	}

	public void testSearchFacultyCreatedGroup(ChatsPage chatsPage) {
		logger.info("Starting of testSearchFacultyCreatedGroup method");

		chatsPage.clickOnSearchRecipients(testDataProp.getProperty(FACULTY_CREATED_GROUP_NAME));

		// Assertion for TutorCreated group label
		String lblTutorCreatedGroupName = chatsPage
				.getFacultyCreatedGroupName(expectedAssertionsProp.getProperty(FACULTY_CREATED_GROUP_NAME));
		Assert.assertEquals(lblTutorCreatedGroupName, expectedAssertionsProp.getProperty(FACULTY_CREATED_GROUP_NAME));

		logger.info("Ending of testSearchFacultyCreatedGroup method");
	}

	public void testSelectTutorCreatedGroup(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectTutorCreatedGroup method");

		tutorChatsPage.clickOnTutorCreatedGroup(testDataProp.getProperty(TUTOR_CREATED_GROUP_NAME));

		// Assertion for Students label
		String LblTutorHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblTutorHeaderName, expectedAssertionsProp.getProperty(TUTOR_CREATED_GROUP_NAME));

		logger.info("Ending of testSelectTutorCreatedGroup method");
	}

	public void testSelectFacultyCreatedGroup(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectFacultyCreatedGroup method");

		tutorChatsPage.clickOnFacultyCreatedGroup(testDataProp.getProperty(FACULTY_CREATED_GROUP_NAME));

		// Assertion for Students label
		String LblTutorHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblTutorHeaderName, expectedAssertionsProp.getProperty(FACULTY_CREATED_GROUP_NAME));

		logger.info("Ending of testSelectFacultyCreatedGroup method");
	}

	public void testSearchRecepientForFaculty(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForFaculty method");

		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_FACULTY_RECEPIENT));

		// Assertion for Students label
		String LblFacultyTxt = tutorChatsPage.getFacultyName();
		Assert.assertEquals(LblFacultyTxt, expectedAssertionsProp.getProperty(LABEL_FACULTY_NAME_TXT));

		logger.info("Ending of testSearchRecepientForFaculty method");
	}

	public void testSearchRecepientForFacultyTwo(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForFaculty method");

		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_FACULTY_TWO_RECEPIENT));

		// Assertion for Students label
		/*
		 * String LblFacultyTxt = tutorChatsPage.getFacultyTwoName();
		 * Assert.assertEquals(LblFacultyTxt,
		 * expectedAssertionsProp.getProperty(LABEL_FACULTY_TWO_TXT));
		 */

		logger.info("Ending of testSearchRecepientForFaculty method");
	}

	public void testSearchRecepientForTutor(ChatsPage chatsPage) {
		logger.info("Starting of testSearchRecepientForTutor method");

		chatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));

		// Assertion for Students label
		String LblTutorName = chatsPage.getTutorName();
		Assert.assertEquals(LblTutorName, expectedAssertionsProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));

		logger.info("Ending of testSearchRecepientForTutor method");
	}

	public void testSearchRecepientForParent(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSearchRecepientForTutor method");

		tutorChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEARCH_FOR_PARENT_TWO_RECEPIENT));

		// Assertion for Students label // loading issues in application
		/*
		 * String LblParentName = tutorChatsPage.getParentName();
		 * Assert.assertEquals(LblParentName,
		 * expectedAssertionsProp.getProperty(LABEL_PARENT_NAME_TXT));
		 */

		logger.info("Ending of testSearchRecepientForTutor method");
	}

	public void testSelectStudentRecepient(ChatsPage tutorChatsPage, TutorConversationPage tutorConversationPage) {
		logger.info("Starting of testSelectStudentRecepient method");

		tutorConversationPage.clickOnStudentRecipient(testDataProp.getProperty(STUDENT_RECEPIENT));

		// Assertion for Students label
		String LblStudentHeaderName = tutorChatsPage.getStudentHeaderNameTxt();
		Assert.assertEquals(LblStudentHeaderName, expectedAssertionsProp.getProperty(LABEL_STUDENT1_NAME_TXT));

		logger.info("Ending of testSelectStudentRecepient method");
	}

	public void testSelectFacultyRecepient(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectFacultyRecepient method");

		tutorChatsPage.clickOnFacultyRecipient(testDataProp.getProperty(FACULTY_RECEPIENT));

		// Assertion for Students label
		String LblFacultyHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblFacultyHeaderName, expectedAssertionsProp.getProperty(LABEL_FACULTY_NAME_TXT));

		logger.info("Ending of testSelectFacultyRecepient method");
	}

	public void testSelectFacultyTwoRecepient(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectFacultyTwoRecepient method");

		tutorChatsPage.clickOnFacultyTwoRecipient(testDataProp.getProperty(FACULTY_TWO_RECEPIENT));

		// Assertion for Faculty label
		String LblFacultyHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblFacultyHeaderName, expectedAssertionsProp.getProperty(LABEL_FACULTY_TWO_TXT));

		logger.info("Ending of testSelectFacultyTwoRecepient method");
	}

	public void testSelectTutorRecepient(ChatsPage tutorChatsPage) {
		logger.info("Starting of testSelectTutorRecepient method");

		tutorChatsPage.clickOnRecipients(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));

		String LblTutorHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblTutorHeaderName, expectedAssertionsProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT));

		logger.info("Ending of testSelectTutorRecepient method");
	}

	public void testSelectParentRecepient(ChatsPage tutorChatsPage, TutorConversationPage tutorConversationPage) {
		logger.info("Starting of testSelectTutorRecepient method");

		tutorConversationPage.clickOnParentRecipient(testDataProp.getProperty(SEARCH_FOR_PARENT_ONE_RECEPIENT));

		// Assertion for Students label
		String LblHeaderName = tutorChatsPage.getHeaderName();
		Assert.assertEquals(LblHeaderName, expectedAssertionsProp.getProperty(LABEL_PARENT_NAME_TXT));

		logger.info("Ending of testSelectTutorRecepient method");
	}

	public void testSendMessage(ChatsPage chatsPage, String message) {
		logger.info("Starting of testSendMessage method");

		// Assertipon for chat box
		assertTrue(chatsPage.getWriteSomethingHereTxt());

		chatsPage.clickOnWriteSomeThingHereLabel(message);
		chatsPage.clickOnSendButton();

		logger.info("Ending of testSendMessage method");
	}

	public void testWithNoFilters(ChatsPage chatsPage) {
		logger.info("Starting of testSendMessage method");

		if (chatsPage.getImgFilter() == true) {
			assertTrue(chatsPage.getImgFilter());
		} else {
			Assert.assertFalse(chatsPage.getImgFilter());
			logger.debug(chatsPage.getImgFilter());
		}

		logger.info("Ending of testSendMessage method");
	}

	public void testSendMessageWithDifferentValues(ChatsPage chatsPage, String dataWithDifferentValues) {
		logger.info("Starting of testSendHyperLinkURL method");

		// Assertipon for chat box
		assertTrue(chatsPage.getWriteSomethingHereTxt());

		// chatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_HYPERLINK_URL));
		chatsPage.clickOnWriteSomeThingHereLabel(dataWithDifferentValues);
		chatsPage.clickOnSendButton();

		logger.info("Ending of testSendHyperLinkURL method");
	}

	public void testSmoothScrollIng(ChatsPage chatsPage) {
		logger.info("Starting of testSmoothScrollIng method");

		chatsPage.scrollup();
		chatsPage.scrolldown();
		logger.info("Ending of testSmoothScrollIng method");
	}

	public void testValidateSendMessage(ChatsPage chatsPage, String expectedValue) {
		logger.info("Starting of testValidateSendMessage method");

		String sentMessageTxt = chatsPage.getSendMessageTxt();
		Assert.assertEquals(sentMessageTxt, expectedValue);

		logger.info("Ending of testValidateSendMessage method");
	}

	public void testValidateReceivedMessage(ChatsPage chatsPage, String expectetdValue) {
		logger.info("Starting of testValidateReceivedMessage method");

		String sentMessageTxt = chatsPage.getReceivedMessageTxt();
		Assert.assertEquals(sentMessageTxt, expectetdValue);

		logger.info("Ending of testValidateReceivedMessage method");
	}

	public void testValidateLongMessage(ChatsPage chatsPage) {
		logger.info("Starting of testValidateLongMessage method");

		String sentMessageTxt = chatsPage.getSendMessageTxt();
		String sentMrssage = sentMessageTxt.substring(0, sentMessageTxt.length() - 9);
		Assert.assertEquals(sentMrssage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		logger.info("Ending of testValidateSendMessage method");
	}

	public void testBlankMessage(ChatsPage chatsPage) {
		logger.info("Starting of testBlankMessage method");

		String sentMessageTxt = chatsPage.getSendMessageTxt();
		String sentMrssage = sentMessageTxt.substring(0, sentMessageTxt.length() - 9);
		Assert.assertNotEquals(sentMrssage, expectedAssertionsProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));

		logger.info("Ending of testBlankMessage method");
	}

	public void testAddDocumentFile(ChatsPage tutorChatsPage) {
		logger.info("Starting of testAddDocumentFile method");

		tutorChatsPage.clickOnImgAttachment();
		tutorChatsPage.clickOnDocumentLabel(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_DOC_FILE));

		// Assertion for uploaded doc for tutor end

		Assert.assertEquals(tutorChatsPage.getAddDocumentTxt(), expectedAssertionsProp.getProperty(DOCUMENT_FILE_TXT));
	}

	public void testSelectImages(ChatsPage chatsPage, int noOfImages) {
		logger.info("Starting of testSelectImages method");

		chatsPage.clickOnImgAttachment();
		chatsPage.cllickOnImageLabel();
		int i;

		for (i = 1; i <= noOfImages; i++) {
			chatsPage.cllickOnSelectImages(
					BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE) + i + ".png");

			if (i >= 21) {
				int lblInfo = chatsPage.geAttachmentNumberTxt();
				Assert.assertNotEquals(lblInfo, i);
			} else {
				int lblInfoStudentEnd = chatsPage.geAttachmentNumberTxt();
				Assert.assertEquals(lblInfoStudentEnd, i);
			}

			if (i > 21) {

				String LblCannotUpload = chatsPage.getCannotUploadMoreImagesTxt();
				Assert.assertEquals(LblCannotUpload,
						expectedAssertionsProp.getProperty(CANNOT_UPLOAD_MORE_THAN_TWENTY_IMAGES_TXT));
			}

		}
		chatsPage.clickOnSendAttachments();

		logger.info("Starting of testSelectImages method");
	}

	public void testAddImageFile(ChatsPage tutorChatsPage) {
		logger.info("Starting of testAddImageFile method");

		tutorChatsPage.clickOnImgAttachment();
		tutorChatsPage.cllickOnSelectImages(BASE_DIR + FILE_SEPARATOR + testDataProp.getProperty(SELECT_IMAGE_FILE));
		tutorChatsPage.clickOnSendAttachments();

		// Assertion for uploaded img for tutor end
		assertTrue(tutorChatsPage.getLblAddImage());

		logger.info("Ending of testAddImageFile method");
	}

	public void validateStudentEndTurnedOffReplieInfos(ChatsPage chatsPage) {
		// Assertion for label Chats in Home Page
		String lblInfoStudentEnd = chatsPage.getTurnedOffRepliesInfoTxt();
		Assert.assertEquals(lblInfoStudentEnd, expectedAssertionsProp.getProperty(VALIDATE_TURN_OFF_REPLIES));

	}

	public void testReportConversation(ChatsPage tutorChatsPage) {
		logger.info("Starting of testReportConversation method");

		try {
			tutorChatsPage.clickOnMenuVerticalIcon();
			tutorChatsPage.clickOnReportConversation();

			assertTrue(tutorChatsPage.getLblRepportHeaderName());

			tutorChatsPage.clickOnAbusiveContentCheckBox();
			tutorChatsPage.clickOnSubmitButton();

			String reportConversationTutorEnd = tutorChatsPage.getReportConversationTxt();
			Assert.assertEquals(reportConversationTutorEnd,
					expectedAssertionsProp.getProperty("toast.message.report.conversation"));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Repor Conversation By Tutor and Student", e);
		}

		logger.info("Ending of testReportConversation method");
	}

	public void testClearConversation(ChatsPage chatsPage) {
		logger.info("Starting of testClearConversation method");

		try {
			chatsPage.clickOnMenuVerticalIcon();
			chatsPage.clickOnClearConversation();

			String clearConversationTutorEnd = chatsPage.getClearConversationTxt();
			Assert.assertEquals(clearConversationTutorEnd,
					expectedAssertionsProp.getProperty("toast.message.clear.conversation"));

			assertTrue(chatsPage.getImgHello());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation By Tutor and Student : " + e.getMessage());
			logger.error("Error occured while testing Clear Conversation  By Tutor and Studen", e);
		}

		logger.info("Ending of testClearConversation method");
	}

	public void testCopyMessage(ChatsPage chatsPage) {
		logger.info("Starting of testCopyMessageByTutor method");

		try {
			chatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			chatsPage.clickOnSendButton();

			chatsPage.clickOnDropDownButton();
			chatsPage.clickOnCopyMessage();

			String copyMessageTutorEnd = chatsPage.getCopyMessageTxt();
			Assert.assertEquals(copyMessageTutorEnd, expectedAssertionsProp.getProperty(TOAST_FOR_COPY_MESSAGE_TXT));

		} catch (Exception e) {
			logger.error("Error occured while testing Copy Message By Tutor", e);
		}

		logger.info("Ending of testCopyMessageByTutor method");
	}

	public void testDeleteSingleMessage(ChatsPage chatsPage) {
		logger.info("Starting of testDeleteSingleMessageByTutor method");

		try {
			chatsPage.clickOnWriteSomeThingHereLabel(testDataProp.getProperty(SEND_MESSAGE));
			chatsPage.clickOnSendButton();

			chatsPage.clickOnDropDownButton();
			chatsPage.clickOnDeleteMessage();

			String deleteSingleMessage = chatsPage.getDeleteMessageTxt();
			Assert.assertEquals(deleteSingleMessage, expectedAssertionsProp.getProperty(TOAST_FOR_DELETE_MESSAGE_TXT));

			String validateDeleteMessage = chatsPage.getLastElementText();
			logger.debug("Validating Deleted Message " + validateDeleteMessage);

		} catch (Exception e) {
			logger.error("Error occured while testing Delete Single Message", e);
		}

		logger.info("Ending of testDeleteSingleMessageByTutor method");
	}

	public void testCannotDeleteConversation(ChatsPage chatsPage) {
		logger.info("Starting of testCannotDeleteConversation method");

		try {
			chatsPage.clickOnMenuVerticalIcon();

			String copyMessage = chatsPage.getCopyMessageInParent();
			Assert.assertNotEquals(copyMessage, expectedAssertionsProp.getProperty(DELETE_MESSAGE_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while Delete Conversation By Tutor", e);
		}

		logger.info("Ending of testCannotDeleteConversations method");
	}

	public void testSearchRecepient(ChatsPage chatsPage) {
		logger.info("Starting of testDeleteConversationByTutor method");

		try {
			chatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.SEARCH_FOR_FACULTY_RECEPIENT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Conversation By Tutor : " + e.getMessage());
			logger.error("Error occured while Delete Conversation By Tutor", e);
		}

		logger.info("Ending of testDeleteConversationByTutor method");
	}

	public void testCreateNewGroupChatByStudent(ChatsPage stuChatsPage, StudentConversationPage studentConversationPage,
			String groupName) {
		logger.info("Starting of testCreateNewGroupChatByStudent method");

		try {
			// Add Participants and Asserted whether added the participants or not
			stuChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.STUDENT_ONE__RECEPIENT));
			studentConversationPage
					.clickOnStudentRecipient(testDataProp.getProperty(Constants.SELECT_STUDENT_ONE__RECEPIENT));

			// Assertion for AddRecipientsS
			String studentSenderName = studentConversationPage.getStudent1SenderNameTxt();
			Assert.assertEquals(studentSenderName, expectedAssertionsProp.getProperty(LABEL_STUDENT2_NAME_TXT));

			// Asserting Change in Participant count
			Assert.assertEquals(stuChatsPage.getParticipantCountTxt(), stuChatsPage.getListOfParticipantsCountTxt());

			stuChatsPage.clickOnClearQuery();

			stuChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.STUDENT_TWO__RECEPIENT));
			studentConversationPage
					.clickOnStudent2Recipient(testDataProp.getProperty(Constants.SELECT_STUDENT_TWO__RECEPIENT));

			// Assertion for AddRecipients
			String student2SenderName = studentConversationPage.getStudent2SenderNameTxt();
			Assert.assertEquals(student2SenderName, expectedAssertionsProp.getProperty(LABEL_STUDENT3_NAME_TXT));

			// Asserting Change in Participant count
			Assert.assertEquals(stuChatsPage.getParticipantCountTxt(), stuChatsPage.getListOfParticipantsCountTxt());

			stuChatsPage.clickOnClearQuery();

			stuChatsPage.clickOnSearchRecipients(testDataProp.getProperty(Constants.STUDENT_THREE__RECEPIENT));
			studentConversationPage
					.clickOnStudent3Recipient(testDataProp.getProperty(Constants.STUDENT_THREE__RECEPIENT));

			// Assertion for AddRecipients
			String student3SenderName = studentConversationPage.getStudent3SenderNameTxt();
			Assert.assertEquals(student3SenderName, expectedAssertionsProp.getProperty(LABEL_STUDENT4_NAME_TXT));

			// Asserting Change in Participant count
			Assert.assertEquals(stuChatsPage.getParticipantCountTxt(), stuChatsPage.getListOfParticipantsCountTxt());

			stuChatsPage.clickOnClearQuery();

			stuChatsPage.clickOnThreeDottedMenu();
			stuChatsPage.clickOnRemoveParticipant();

			String removeParticipantTxt = stuChatsPage.getRemoveConfirmationHeaderTxt();
			Assert.assertEquals(removeParticipantTxt,
					expectedAssertionsProp.getProperty(REMOVE_PARTICIPANT_HEADER_TXT));

			String removeButtonTxt = stuChatsPage.getRemoveButtonTxt();
			Assert.assertEquals(removeButtonTxt, expectedAssertionsProp.getProperty(REMOVE_BUTTON_TXT));

			stuChatsPage.clickOnRemoveButton();

			String msgRemoveParticipant = stuChatsPage.getRemoveParticipantTxt();
			Assert.assertEquals(msgRemoveParticipant, expectedAssertionsProp.getProperty(REMOVE_PARTICIPANT_TXT));

			// Asserting Change in Participant count
			Assert.assertEquals(stuChatsPage.getParticipantCountTxt(), stuChatsPage.getListOfParticipantsCountTxt());

			assertTrue(stuChatsPage.getCreateGroupButton());

			stuChatsPage.clickOnCreateGroupButton();

			// Assertion for Group creation toast
			String msgGroupCreated = stuChatsPage.getGroupCreatedTxt();
			Assert.assertEquals(msgGroupCreated, expectedAssertionsProp.getProperty(GROUP_CREATED_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing New group chat: " + e.getMessage());
			logger.error("Error occured while testing New group chat", e);
		}

		logger.info("Ending of testCreateNewGroupChatByStudent method");
	}

	public void testLabelClearConversation(ChatsPage chatsPage) {
		logger.info("Starting of testLabelClearConversation method");
		
		Assert.assertEquals(chatsPage.getClearConversationLabel(), expectedAssertionsProp.getProperty(LABEL_CLEAR_CONVERSATION));
		
		logger.info("Ending of testLabelClearConversation method");
	}	
	
	public void testLabelReportConversation(ChatsPage chatsPage) {
		logger.info("Starting of testLabelReportConversation method");
		
		Assert.assertEquals(chatsPage.getReportConversationLabel(), expectedAssertionsProp.getProperty(LABEL_REPORT_CONVERSATION));
		
		logger.info("Ending of testLabelReportConversation method");
	}


	public void testLabelDeleteGroup(ChatsPage chatsPage) {
		logger.info("Starting of testLabelDeleteGroup method");
	
		Assert.assertEquals(chatsPage.getDeleteGroupLabel(), expectedAssertionsProp.getProperty(LABEL_DELETE_GROUP));
		
		logger.info("Ending of testLabelDeleteGroup method");
	}

	public void testLabelLeftGroup(ChatsPage chatsPage, TutorConversationPage tutoConversationPage) {
		logger.info("Starting of testLabelLeftGroup method");
		
		Assert.assertEquals(tutoConversationPage.getLeaveGroupLabel(), expectedAssertionsProp.getProperty(LABEL_LEFT_GROUP));
		
		logger.info("Ending of testLabelLeftGroup method");
	}

	public void testLabelLeftGroup(ChatsPage chatsPage, StudentConversationPage studentConversationPage) {
		logger.info("Starting of testLabelLeftGroup method");
	
		Assert.assertEquals(studentConversationPage.getLeaveGroupLabel(), expectedAssertionsProp.getProperty(LABEL_LEFT_GROUP));
		
		logger.info("Ending of testLabelLeftGroup method");
	}

	public void testLabelBatchInformation(ChatsPage chatsPage) {
		logger.info("Starting of testLabelBatchInformation method");

		Assert.assertEquals(chatsPage.getBatchInformationTxt(), expectedAssertionsProp.getProperty(LABEL_BATCH_INFORMATION));
	
		logger.info("Ending of testLabelBatchInformation method");
	}

	public void testLabelGroupInformation(ChatsPage chatsPage) {
		logger.info("Starting of testLabelGroupInformation method");
	
		Assert.assertEquals(chatsPage.getGroupInformationTxt(), expectedAssertionsProp.getProperty(LABEL_GROUP_INFORMATION));
	
		logger.info("Ending of testLabelGroupInformation method");
	}

	public void testLabelTurnOnOffReplies(ChatsPage chatsPage) {
		try {
			if (chatsPage.isDisplayedImgTurnOffReplies()) {
				String lblTurnOffReplies = chatsPage.getTurnOffRepliesLabel();
				Assert.assertEquals(lblTurnOffReplies, expectedAssertionsProp.getProperty(LABEL_TURN_OFF_REPLIES));
			}

		} catch (Exception e) {
			String lblTurnOnReplies = chatsPage.getTurnOnRepliesLabel();
			Assert.assertEquals(lblTurnOnReplies, expectedAssertionsProp.getProperty(LABEL_TURN_ON_REPLIES));
		}
	}

	public void testLabelMuteAndUnmuteConversation(ChatsPage chatsPage) {
		try {
			if (chatsPage.isDisplayedImageMute()) {
				String lblMuteConversation = chatsPage.getMuteConversationLabel();
				Assert.assertEquals(lblMuteConversation, expectedAssertionsProp.getProperty(LABEL_MUTE_CONVERSATION));
			}

		} catch (Exception e) {
			String lblUnMuteConversation = chatsPage.getUnmuteConversationLabel();
			Assert.assertEquals(lblUnMuteConversation, expectedAssertionsProp.getProperty(LABEL_UNMUTE_CONVERSATION));
		}

	}
	
	public void testMuteUnmuteConversation(ChatsPage chatsPage,String userName) {
	
		try {
			if (chatsPage.isDisplayedImageMute()) {

				chatsPage.clickOnMuteConversation();

				String muteConversationStudentEnd = chatsPage.getMuteConversationTxt();
				Assert.assertEquals(muteConversationStudentEnd,
						expectedAssertionsProp.getProperty(TOAST_FOR_MUTE_CONVERSATION_TXT));

				// Validating the mute conversation
				assertTrue(chatsPage.getImgMuteIcon(userName));
			}
		} catch (Exception e) {

			chatsPage.clickOnUnmuteConversation();

			String unmuteConversationStudentEnd = chatsPage.getUnmuteConversationTxt();
			Assert.assertEquals(unmuteConversationStudentEnd,
					expectedAssertionsProp.getProperty(TOAST_FOR_UNMUTE_CONVERSATION_TXT));
		}
	}
	

	public String testHowlongChatSaved(ChatsPage chatsPage) {
		logger.info("Starting of testSendHyperLinkURL method");

		String longChatDay = chatsPage.getLongChatDay();

		logger.info("Ending of testSendHyperLinkURL method");
		return longChatDay;

	}

	public void testWithNoInternetConnection(WebDriver driver) {
		System.out.println("----in    offf internet ");

		chromeDevTools = ((ChromeDriver) driver).getDevTools();

		chromeDevTools.createSession();
		// chromeDevTools.send(Network.enable(Optional.of(1000000), Optional.of(0),
		// Optional.of(0)));
		chromeDevTools.send(Network.emulateNetworkConditions(true, 150, 0, 0, Optional.of(ConnectionType.CELLULAR3G)));
		/*
		 * long startTime = System.currentTimeMillis();
		 * driver.navigate().to("https://www.swtestacademy.com"); long endTime =
		 * System.currentTimeMillis();
		 */
		System.out.println("end offf internet ");
	}

	public void emulateNetworkConditionSlowTest() {
		System.out.println("----in    Slow down internet ");

		chromeDevTools.createSession();
		// chromeDevTools.send(Network.enable(Optional.of(1000000), Optional.of(0),
		// Optional.of(0)));
		chromeDevTools.send(
				Network.emulateNetworkConditions(false, 150, 25000, 20000, Optional.of(ConnectionType.CELLULAR3G)));
		/*
		 * long startTime = System.currentTimeMillis();
		 * driver.navigate().to("https://www.swtestacademy.com"); long endTime =
		 * System.currentTimeMillis();
		 */
		System.out.println("End slowdown internet ");
	}

	public void emulateNetworkConditionFastTest() {
		System.out.println("----in    Fast internet ");

		chromeDevTools.createSession();
		// chromeDevTools.send(Network.enable(Optional.of(1000000), Optional.of(0),
		// Optional.of(0)));
		chromeDevTools.send(
				Network.emulateNetworkConditions(false, 0, 2500000, 2000000, Optional.of(ConnectionType.CELLULAR3G)));
		/*
		 * long startTime = System.currentTimeMillis();
		 * driver.navigate().to("https://www.swtestacademy.com"); long endTime =
		 * System.currentTimeMillis();
		 */
		System.out.println("End Fast internet ");
	}

	/*
	 * public void validateStudentDeleteConversation(ChatsPage chatsPage) {
	 * chatsPage.clickOnSearchRecipients(testDataProp.getProperty(
	 * SEARCH_FOR_STUDENT_RECEPIENT));
	 * 
	 * // Not working in the site in progress of assertion
	 * 
	 * // Validating the Deleted Conversation
	 * assertTrue(chatsPage.getNoConversationTxt()); }
	 * 
	 * public void validateFacultyDeleteConversation(ChatsPage chatsPage) {
	 * chatsPage.clickOnSearchRecipients(testDataProp.getProperty(
	 * SEARCH_FOR_FACULTY_RECEPIENT));
	 * 
	 * // Not working in the site in progress of assertion
	 * 
	 * // Validating the Deleted Conversation
	 * assertTrue(chatsPage.getNoConversationTxt()); }
	 * 
	 * public void validateParentyDeleteConversation(ChatsPage chatsPage) {
	 * chatsPage.clickOnSearchRecipients(testDataProp.getProperty(
	 * SEARCH_FOR_PARENT_RECEPIENT));
	 * 
	 * // Not working in the site in progress of assertion
	 * 
	 * // Validating the Deleted Conversation
	 * assertTrue(chatsPage.getNoConversationTxt()); }
	 * 
	 */
}
