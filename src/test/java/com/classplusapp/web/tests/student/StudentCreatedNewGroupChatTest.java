package com.classplusapp.web.tests.student;

import static com.classplusapp.chat.util.Constants.*;

import static org.testng.Assert.assertTrue;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.chat.util.Constants;
import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.student.StudentConversationPage;

import com.classplusapp.web.tests.CommonChatConversationTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Epic("New group chat")
@Feature("Student Created New group chat")
public class StudentCreatedNewGroupChatTest extends CommonChatConversationTest {

	private WebDriver studentDriver1 = null;
	private WebDriver studentDriver2 = null;
	private ChatsPage student1ChatsPage = null;
	private ChatsPage student2ChatsPage = null;
	private StudentConversationPage studentOneConversationPage = null;
	private StudentConversationPage studentTwoConversationPage = null;

	private Long SystemTimeAtStudentOneEnd, SystemTimeAtStudentTwoEnd;

	private static final Logger logger = Logger.getLogger(StudentCreatedNewGroupChatTest.class.getName());

	@BeforeClass
	@Parameters({ "browser" })
	public void initClassplusSiteLogin(String browser) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in StudentCreatedNewGroupChatTest");

		this.studentDriver1 = super.loginClassPlusSite(browser, ORG_CODE, STUDENTONE_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
		this.student1ChatsPage = new ChatsPage(this.studentDriver1);

		this.studentDriver2 = super.loginClassPlusSite(browser, ORG_CODE, STUDENTTWO_MOBILE_NUMBER, EMAIL_ADDRESS,
				WEB_DRIVER.STUDENT_TWO_DRIVER_TEST);
		this.student2ChatsPage = new ChatsPage(this.studentDriver2);

		this.studentOneConversationPage = new StudentConversationPage(this.studentDriver1);
		this.studentTwoConversationPage = new StudentConversationPage(this.studentDriver2);

		logger.info("Ending of initClassplusSiteLogin method in StudentCreatedNewGroupChatTest");
	}

	@Test(priority = 1, description = "Verify Student_One and Student_Two can able to click Chats Tab ")
	@Description("Test Description:Verify Student_One and Student_Two can able to click Chats Tab")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify Student_One and Student_Two can able to click Chats Tab ")
	public void testChatsTab() {
		logger.info("Starting of testChatsTab method");

		try {
			super.testChatsTab(student1ChatsPage);
			super.testChatsTab(student2ChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Chats Tab: " + e.getMessage());
			logger.error("Error occured while testing Chats Tab", e);
		}

		logger.info("Ending of testChatsTab method");
	}

	@Test(priority = 2, description = "Verify Search with Invalid Queries")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Search with Invalid Queries")
	@Story("Verify Search with Invalid Queries")
	public void testSearchWithInvalidQuery() {
		logger.info("Starting of testSearchWithInvalidQuery method");

		try {
			student1ChatsPage.clickOnImgMoreOptions();

			assertTrue(this.student1ChatsPage.getNewGroupChatTxt());// validate with list size

			student1ChatsPage.clickOnNewGroupChat();
			student1ChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_BLANK_SPACE));

			String lblErrorFetchingInConveration = student1ChatsPage.getErrorFetchingConversationTxt();
			Assert.assertEquals(lblErrorFetchingInConveration,
					expectedAssertionsProp.getProperty(ERROR_IN_FETCHING_ONVERSATION_TXT));

			student1ChatsPage.clickOnSearchRecipients(testDataProp.getProperty(SEND_MESSAGE_WITH_INVALID_QUERY));

			String lblItsEmptyOUtHere = student1ChatsPage.getItsEmptyOutHereTxt();
			Assert.assertEquals(lblItsEmptyOUtHere, expectedAssertionsProp.getProperty(ITS_EMPTY_OUT_HERE_TXT));

			student1ChatsPage.clickOnClearQuery();// insert step into search method

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Search With Invalid Query In New group chat : " + e.getMessage());
			logger.error("Error occured while testing Search With Invalid Query In New group chat ", e);
		}

		logger.info("Ending of testSearchWithInvalidQuery method");
	}

	@Test(priority = 3, description = "Verify Whether New Group Can Be Create Without Any Participants Or Not")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Whether New Group Can Be Created Without Any Participants Or Not")
	@Story("Verify Whether New Group Can Be Created Without Any Participants Or Not")
	public void testCreateGroupWithoutParticipantsByStudent() {
		logger.info("Starting of testCreateGroupWithoutParticipantsByStudent method");

		try {
			assertTrue(this.student1ChatsPage.getGroupNameTxt());
			student1ChatsPage.setGroupName(testDataProp.getProperty(Constants.STUDENT_CREATED_GROUP_NAME));

			assertTrue(this.student1ChatsPage.getCreateGroupButton());

			student1ChatsPage.clickOnCreateGroupButton();

			String lblWeNeedParticipantsTxt = student1ChatsPage.getWeNeedParticipantsTxt();// change method name
			Assert.assertEquals(lblWeNeedParticipantsTxt,
					expectedAssertionsProp.getProperty(LABEL_WE_NEED_PARTICIPANTS_TEXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing create group without participants : " + e.getMessage());
			logger.error("Error occured while testing create group without participants", e);
		}

		logger.info("Ending of testCreateGroupWithoutParticipantsByStudent method");
	}

	//@Test(priority = 4, description = "Verify With No Filters")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description:Verify Verify With No Filters")
	@Story("Verify With No Filters")
	public void testWithNoFilterOption() {
		logger.info("Starting of testWithNoFilterOption method");

		try {
			Assert.assertFalse(student1ChatsPage.getImgFilter());

		} catch (Exception e) {
			Assert.fail("Exception occured while testing With No Filters : " + e.getMessage());
			logger.error("Error occured while testing With No Filters ", e);
		}

		logger.info("Ending of testWithNoFilterOption method");
	}

	@Parameters({ "browser" })
	//@Test(priority = 5, description = "Verify selected list  green dot or not if online in New group chat Page")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify selected list  green dot or not if online in  New group chat Pagee")
	@Story("Verify selected list  green dot or not if online in New group chat Page")
	public void testGreenDotInGroupChatByStudentOne(String browser) {
		logger.info("Starting of testGreenDotInGroupChatByStudentOne method");

		try {
			Assert.assertFalse(student1ChatsPage.getNoGreenColorDisplayed());

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Tutor With Active Item Greed Dot By Parent: " + e.getMessage());
			logger.error("Error occured while testing Tutor With Active Item Greed Dot By Parent", e);
		}

		logger.info("Ending of testGreenDotInGroupChatByStudentOne method");
	}

	@Test(priority = 6, description = "Verify Create NewGroupChat By StudentOne")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Create NewGroupChat By StudentOne")
	@Story("Verify Create NewGroupChat By StudentOne")
	public void testCreateNewGroupChatByStudentOne() {
		logger.info("Starting of testCreateNewGroupChatByStudentOne method");

		try {
			super.testCreateNewGroupChatByStudent(student1ChatsPage, studentOneConversationPage, "StudentCreatedGroup");

			student1ChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
			studentOneConversationPage
					.clickOnStudentCreatedGroupName(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing New group chat: " + e.getMessage());
			logger.error("Error occured while testing New group chat", e);
		}

		logger.info("Ending of testCreateNewGroupChatByStudentOne method");
	}

	@Test(priority = 7, description = "Verify Select Group Name By StudentTwo")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Select Group Name By StudentTwo")
	@Story("Verify Select Group Name By StudentTwo")
	public void testSelectGroupNameByStudentTwo() {
		logger.info("Starting of testSelectGroupNameByStudentTwo method");

		try {
			student2ChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
			studentTwoConversationPage
					.clickOnStudentCreatedGroupName(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing New group chat: " + e.getMessage());
			logger.error("Error occured while testing New group chat", e);
		}

		logger.info("Ending of testSelectGroupNameByStudentTwo method");
	}

/*	@Test(priority = 14, description = "Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	@Story("Verify that multiple users can do chat or discussion in their group and every chat should be visible to every member of the group.")
	public void testMultipleUsersConversation() {
		logger.info("Starting of testMultipleUsersConversation method");

		try {
			super.testSendMessage(student1ChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateReceivedMessage(student2ChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			super.testSendMessage(student2ChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateReceivedMessage(student1ChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Multiple Users Conversation\" : " + e.getMessage());
			logger.error("Error occured while testing Multiple Users Conversation", e);
		}

		logger.info("Ending of testMultipleUsersConversation method");
	}

	@Test(priority = 15, description = "Verify Three dots Vertical Menu Options")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify Three dots Vertical Menu Options.")
	@Story("Verify Three dots Vertical Menu Options")
	public void testVerticalThreedotedMenuByStudentOne() {
		logger.info("Starting of testVerticalThreedotedMenuByStudentOne method");

		try {
			super.testSendMessage(student2ChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			student1ChatsPage.clickOnMenuVerticalIcon();

			super.testLabelClearConversation(student1ChatsPage);
			super.testLabelReportConversation(student1ChatsPage);
			super.testLabelGroupInformation(student1ChatsPage);
			super.testLabelMuteAndUnmuteConversation(student1ChatsPage);
			super.testLabelDeleteGroup(student1ChatsPage);
			super.testLabelTurnOnOffReplies(student1ChatsPage);

			this.loginPage.clickOutside();

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Vertical Three doted Menu By StudentOne \" : " + e.getMessage());
			logger.error("Error occured while testing Vertical Three doted Menu By StudentOne", e);
		}

		logger.info("Ending of testVerticalThreedotedMenuByStudentOne method");
	}
	
	@Test(priority = 16, description = "Verify whether 'Admin' in green colour is mentioned or not for the one who created the group")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify whether 'Admin' in green colour is mentioned or not for the one who created the group.")
	@Story("Verify whether 'Admin' in green colour is mentioned or not for the one who created the group")
	public void testAdminTagForCreatedGroupByStudentOne() {
		logger.info("Starting of testAdminTagForCreatedGroupByStudentOne method");

		try {
			student1ChatsPage.clickOnMenuVerticalIcon();
			student1ChatsPage.clickOnGroupInformation();
			
			Assert.assertEquals(studentOneConversationPage.getAdminTag(), expectedAssertionsProp.getProperty(ADMIN_TAG));
			Assert.assertEquals(studentOneConversationPage.isGreenColorDisplayed(), expectedAssertionsProp.getProperty(COLOR_FOR_ADMIN_TAG));
			
			student1ChatsPage.clickOnBackInGroupInformation();

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing 'Admin' in green colour is mentioned or not for the one who created the group \" : " + e.getMessage());
			logger.error("Error occured while testing 'Admin' in green colour is mentioned or not for the one who created the group", e);
		}

		logger.info("Ending of testAdminTagForCreatedGroupByStudentOne method");
	}

	@Test(priority = 17, description = "Verify that how much time is it taking to send a message from StudentOne to StudentTwo")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify that how much time is it taking to send a message from StudentOne to StudentTwor")
	@Story("Verify that how much time is it taking to send a message from StudentOne to StudentTwo")
	public void testConversationTimePeriodForStudentOneToStudentTwo() {
		logger.info("Starting of testConversationTimePeriodForStudentOneToStudentTwo method");

		try {
			super.testSendMessage(student1ChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			SystemTimeAtStudentOneEnd = super.getConversationTimePeriod();

			super.testValidateReceivedMessage(student2ChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

			String systemTime = this.currentSystemTime();

			String msgTimeStamp = student1ChatsPage.getMessageTimeStampTxt();
			logger.debug(msgTimeStamp);
			Assert.assertEquals(msgTimeStamp, systemTime);

			SystemTimeAtStudentTwoEnd = super.getConversationTimePeriod();

			Long TimeDifference = SystemTimeAtStudentOneEnd - SystemTimeAtStudentTwoEnd;
			logger.debug(TimeDifference);

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing how much time is it taking to send a message from StudentOne to StudentTwo\\\" : "
							+ e.getMessage());
			logger.error(
					"Error occured while testing Verify that how much time is it taking to send a message from StudentOne to StudentTwo",
					e);
		}

		logger.info("Ending of testConversationTimePeriodForStudentOneToStudentTwo method");
	}

	@Test(priority = 18, description = "Verify how long a chat can be saved")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description:Verify how long a chat can be saved")
	@Story("Verify how long a chat can be saved")
	public void testHowLongChatSavedAtStudentOneEnd() {
		logger.info("Starting of testHowLongChatSavedAtStudentOneEnd method");

		try {
			super.testHowlongChatSaved(student1ChatsPage);
			logger.debug("Last chat was on :" + testHowlongChatSaved(student1ChatsPage) + "Done");

		} catch (Exception e) {
			Assert.fail("Exception occured while testing how long a chat saved\" : " + e.getMessage());
			logger.error("Error occured while testing how long a chat saved", e);
		}

		logger.info("Ending of testHowLongChatSavedAtStudentOneEnd method");
	}

	@Test(priority = 18, description = "Verify Student_One can able to TurnOffOnReplies for a Student created group", invocationCount = 2)
	@Severity(SeverityLevel.CRITICAL)
	@Description("Test Description: Verify Student_One can able to TurnOffOnReplies for a Student created group")
	@Story("Verify Student_One can able to TurnOffOnReplies for a Student created group")
	public void testTurnOffOnRepliesByStudentOne() {
		logger.info("Starting of testTurnOffOnRepliesByStudentOne method");

		try {
			student1ChatsPage.clickOnMenuVerticalIcon();
			try {
				if (student1ChatsPage.isDisplayedImgTurnOffReplies()) {
					student1ChatsPage.clickOnTurnOffReplies();

					String turnOffReplies = student1ChatsPage.getTurnedOffRepliesTxt();
					Assert.assertEquals(turnOffReplies, expectedAssertionsProp.getProperty(TOAST_FOR_TURNED_OFF_TXT));

					String lblInfoStudentOneEnd = student1ChatsPage.getTurnedOffRepliesInfoTxt();
					Assert.assertEquals(lblInfoStudentOneEnd,
							expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_IN_GROUP_CHAT_INFO_TXT));

					String lblInfoStudentTwoEnd = student2ChatsPage.getTurnedOffRepliesInfoTxt();
					Assert.assertEquals(lblInfoStudentTwoEnd,
							expectedAssertionsProp.getProperty(TURN_OFF_REPLIES_IN_GROUP_CHAT_INFO_TXT));

				}
			} catch (Exception e) {
				student1ChatsPage.clickOnTurnOnReplies();

				String turnOnReplies = student1ChatsPage.getTurnedOnRepliesTxt();
				Assert.assertEquals(turnOnReplies, expectedAssertionsProp.getProperty(TOAST_FOR_TURNED_ON_TXT));

				super.testSendMessage(student2ChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing TurnOffOnReplies By StudentOne : " + e.getMessage());
			logger.error("Error occured while testing TurnOffOnReplies By StudentOne ", e);
		}

		logger.info("Ending of testTurnOffOnRepliesByStudentOne method");
	}

	@Test(priority = 19, description = "Verify StudentOne can able to View Group Information")
	@Description("Test Description:Verify StudentOne can able to View Group Information")
	@Severity(SeverityLevel.MINOR)
	@Story("Verify StudentOne can able to View Group Information")
	public void testGroupInformationByStudentOne() {
		logger.info("Starting of testGroupInformation method");

		try {
			student1ChatsPage.clickOnMenuVerticalIcon();
			student1ChatsPage.clickOnGroupInformation();

			// Assertion for Batch label 
			String LblBatchGroupHeaderName = studentOneConversationPage.getGroupNameInGroupInformation();
			Assert.assertEquals(LblBatchGroupHeaderName,
					expectedAssertionsProp.getProperty(STUDENT_CREATED_GROUP_NAME));

			// Assertion for Batch label
			Assert.assertEquals(student1ChatsPage.getParticipantCountTxt(),
					student1ChatsPage.getListOfParticipantsCountTxt());

			// tutorConversationPage.clickOnBackInGroupInformation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Gro : " + e.getMessage());
			logger.error("Error occured while testing Group Information", e);
		}

		logger.info("Ending of testGroupInformation method");
	}

	@Test(priority = 6, description =
	  "Verify Tutor can able to TurnOnOffReplies for a participant in Batch Information"
	  , invocationCount = 2)
	  
	  @Description("Test Description:Verify Tutor can able to TurnOnOffReplies for a participant in Batch Information"
	  )
	  
	  @Severity(SeverityLevel.MINOR)
	  
	  @Story("Verify Tutor can able to TurnOnOffReplies for a participant in Batch Information"
	  ) public void testIndividualTurnOnOffRepliesInBatchGroup() {
	  logger.info("Starting of testIndividualTurnOnOffRepliesInBatchGroup method");
	  
	  try {
	  student1ChatsPage.clickOnIndividualMenuVerticalIcon(testDataProp.getProperty(
	  STUDENT_ONE__RECEPIENT));
	  
	  if (student1ChatsPage.getTurnOffRepliesTxt().contains(" Turn off replies")) {
	  student1ChatsPage.clickOnIndividualTurnOffReplies();
	  
	  String turnOffReplies =
	  student1ChatsPage.getIndividualTurnedOnOffRepliesTxt();
	  Assert.assertEquals(turnOffReplies,
	  expectedAssertionsProp.getProperty(TOAST_FOR_INDIVIDUAL_TURNED_OFF_TXT));
	  
	  this.student2ChatsPage.refresh();
	  
	  String lblInfoStudentEnd = student2ChatsPage.getTurnedOffRepliesInfoTxt();
	  Assert.assertEquals(lblInfoStudentEnd, expectedAssertionsProp.getProperty(
	  TURN_OFF_REPLIES_IN_GROUP_CHAT_INFO_AT_STUDENT_END_TXT)); } else {
	  student1ChatsPage.clickOnIndividualTurnOnReplies();
	  
	  String turnOnReplies =
	  student1ChatsPage.getIndividualTurnedOnOffRepliesTxt();
	  Assert.assertEquals(turnOnReplies,
	  expectedAssertionsProp.getProperty(TOAST_FOR_INDIVIDUAL_TURNED_OFF_TXT));
	  
	  this.student2ChatsPage.refresh();
	  
	  super.testSendMessage(student2ChatsPage,
	  testDataProp.getProperty(SEND_MESSAGE));
	  
	  }
	  
	  } catch (Exception e) { // Assert.fail("Exception occured while testing
	  Individual TurnOnOffReplies In // Batch Group: " + e.getMessage()); logger.
	  error("Error occured while testing Individual TurnOnOffReplies In Batch Group"
	  , e); }
	  
	  logger.info("Ending of testIndividualTurnOnOffRepliesInBatchGroup method"); }

	@Test(priority = 7, description = "Verify Back Navigation From GroupInformation")

	@Severity(SeverityLevel.MINOR)

	@Description("Test Description:Verify Back Navigation From GroupInformation")

	@Story("Verify Back Navigation From GroupInformation")
	public void testBackNavigationFromGroupInformation() {
		logger.info("Starting of testBackNavigationFromGroupInformation method");

		try {
			student1ChatsPage.clickOnBackInGroupInformation();

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Back Navigation from GroupInformation : " + e.getMessage());
			logger.error("Error occured while testing  Back Navigation from GroupInformation", e);
		}

		logger.info("Ending of testBackNavigationFromGroupInformation method");
	}

	@Test(priority = 8, description = "Verify StudentOne can able to Mute and UnMute Conversation for a Group Chat", invocationCount = 2)

	@Severity(SeverityLevel.MINOR)

	@Description("Test Description: Verify StudentOne can able to Mute and UnMute Conversation for a Group Chat")

	@Story("Verify StudentOne can able to Mute and UnMute Conversation for a Group Chat")
	public void testMuteOrUnmuteConversationByStudentOne() {
		logger.info("Starting of testMuteOrUnmuteConversationByStudentOne method");

		try {
			student1ChatsPage.clickOnMenuVerticalIcon();

			try {
				if (student1ChatsPage.isDisplayedImageMute()) {

					student1ChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = student1ChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty(TOAST_FOR_MUTE_CONVERSATION_TXT));

					// Validating the mute conversation
					assertTrue(student1ChatsPage.getImgMuteIcon(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME)));
				}
			} catch (Exception e) {

				student1ChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = student1ChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty(TOAST_FOR_UNMUTE_CONVERSATION_TXT));
			}

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Mute and Unmute Conversation By StudentOne for a Group Chat : "
					+ e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By StudentOne for a Group Chat", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByStudentOne method");
	}

	@Test(priority = 9, description = "Verify StudentTwo can able to Mute and UnMute Conversation for a Group Chat", invocationCount = 2)

	@Severity(SeverityLevel.MINOR)

	@Description("Test Description:Verify StudentTwo can able to Mute and UnMute Conversation for a Group Chat")

	@Story("Verify StudentTwo can able to Mute and UnMute Conversation for a Group Chat")
	public void testMuteOrUnmuteConversationByStudentTwo() {
		logger.info("Starting of testMuteOrUnmuteConversationByStudentTwo method");

		try {
			student2ChatsPage.clickOnMenuVerticalIcon();
			try {
				if (student2ChatsPage.isDisplayedImageMute()) {
					student2ChatsPage.clickOnMuteConversation();

					String muteConversationStudentEnd = student2ChatsPage.getMuteConversationTxt();
					Assert.assertEquals(muteConversationStudentEnd,
							expectedAssertionsProp.getProperty(TOAST_FOR_MUTE_CONVERSATION_TXT));

					// Validating the mute conversation
					assertTrue(student2ChatsPage.getImgMuteIcon(testDataProp.getProperty(SEARCH_FOR_TUTOR_RECEPIENT)));
				}
			} catch (Exception e) {

				student2ChatsPage.clickOnUnmuteConversation();

				String unmuteConversationStudentEnd = student2ChatsPage.getUnmuteConversationTxt();
				Assert.assertEquals(unmuteConversationStudentEnd,
						expectedAssertionsProp.getProperty(TOAST_FOR_UNMUTE_CONVERSATION_TXT));

			}

		} catch (Exception e) {
			Assert.fail(
					"Exception occured while testing Mute and Unmute Conversation By StudentTwo for a Group Chat  : "
							+ e.getMessage());
			logger.error("Error occured while testing Mute and Unmute Conversation By StudentTwo for a Group Chat", e);
		}

		logger.info("Ending of testMuteOrUnmuteConversationByStudentTwo method");
	}

	@Test(priority = 10, description = "Verify StudentOne can able to send message in Group Chat Page")

	@Severity(SeverityLevel.CRITICAL)

	@Description("Test Description: Verify StudentOne can able to send message in Group Chat Page")

	@Story("Verify Send Message By StudentOne in Group Chat")
	public void testSendMessageByStudentOne() {
		logger.info("Starting of testSendMessageByStudentOne method");

		try {
			super.testSendMessage(student1ChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateSendMessage(student2ChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message in Group By StudentOne", e);
		}

		logger.info("Ending of testSendMessageByStudentOne method");
	}

	@Test(priority = 11, description = "Verify StudentTwo can able to send message in Group Chat Page")

	@Severity(SeverityLevel.CRITICAL)

	@Description("Test Description: Verify StudentTwo can able to send message in Group Chat Page")

	@Story("Verify Send Message By StudentTwo in Group Chat")
	public void testSendMessageByStudentTwo() {
		logger.info("Starting of testSendMessageByStudentTwo method");

		try {
			super.testSendMessage(student2ChatsPage, testDataProp.getProperty(SEND_MESSAGE));

			super.testValidateSendMessage(student1ChatsPage, expectedAssertionsProp.getProperty(SEND_MESSAGE));

		} catch (Exception e) {
			logger.error("Error occured while testing Send Message in Group  By StudentTwo", e);
		}

		logger.info("Ending of testSendMessageByStudentTwo method");
	}

	@Test(priority = 12, description = "Verify Report Conversation in Group Chat")

	@Severity(SeverityLevel.MINOR)

	@Description("Test Description:Verify Report Conversation in Group Chat")

	@Story("Verify Report Conversation")
	public void testReportConversationByStudentOneAndStudentTwo() {
		logger.info("Starting of testReportConversationByStudentOneAndStudentTwo method");

		try {
			super.testReportConversation(student1ChatsPage);
			super.testReportConversation(student2ChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Report Conversation By StudentOne and StudentTwo : "
					+ e.getMessage());
			logger.error("Error occured while testing Repor Conversation By StudentOne and StudentTwo", e);
		}

		logger.info("Ending of testReportConversationByStudentOneAndStudentTwo method");
	}

	@Test(priority = 13, description = "Verify Clear Conversation in Group Chat")

	@Severity(SeverityLevel.MINOR)

	@Description("Test Description: Verify Clear Conversation in Group Chat.")

	@Story(" Verify Clear Conversation")
	public void testClearConversationByStudentOneAndStudentTwo() {
		logger.info("Starting of testClearConversationByTutorAndStudent method");

		try {
			super.testClearConversation(student1ChatsPage);
			super.testClearConversation(student1ChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Clear Conversation By StudentOne and StudentTwo : "
					+ e.getMessage());
			logger.error("Error occured while testing Clear Conversation  By StudentOne and StudentTwo", e);
		}

		logger.info("Ending of testClearConversationByTutorAndStudent method");
	}

	@Test(priority = 14, description = "Verify Add Document")

	@Severity(SeverityLevel.CRITICAL)

	@Description("Test Description:Verify Add Document")

	@Story("Verify Add Document")
	public void testAddDocumentFileByStudentOneAndStudentTwo() {
		logger.info("Starting of testAddDocumentFileByStudentOneAndStudentTwo method");

		try {
			super.testAddDocumentFile(student1ChatsPage);
			super.testAddDocumentFile(student2ChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Document File : " + e.getMessage());
			logger.error("Error occured while testing Add Document File", e);
		}

		logger.info("Ending of testAddDocumentFileByStudentOneAndStudentTwo method");
	}

	@Test(priority = 13, description = "Verify Add Image")

	@Severity(SeverityLevel.CRITICAL)

	@Description("Test Description:Verify Add Image")

	@Story("Verify Add Image")
	public void testAddImageFileByStudentOneAndStudentTwo() {
		logger.info("Starting of testAddImageFileByStudentOneAndStudentTwo method");

		try {
			super.testAddImageFile(student1ChatsPage);
			super.testAddImageFile(student2ChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Add Image File  : " + e.getMessage());
			logger.error("Error occured while testing Add Image File ", e);
		}

		logger.info("Ending of testAddImageFileByStudentOneAndStudentTwo method");
	}

	@Test(priority = 14, description = "Verify Tutor a can able to copy a message in a group chat ")

	@Severity(SeverityLevel.MINOR)

	@Description("Test Description: Verify Tutor can able to copy a message in a group chat ")

	@Story("Verify Copy Message in Group Chat")
	public void testCopyMessageByStudentOneAndStudentTwo() {
		logger.info("Starting of testCopyMessageByStudentOneAndStudentTwo method");

		try {
			super.testCopyMessage(student1ChatsPage);
			super.testCopyMessage(student2ChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Copy Single Message By StudentOne And StudentTwo : "
					+ e.getMessage());
			logger.error("Error occured while testing Copy Message By StudentOne And StudentTwo", e);
		}

		logger.info("Ending of testCopyMessageByStudentOneAndStudentTwo method");
	}

	@Test(priority = 15, description = "Verify Tutor can able to delete single message in a batch chat group")

	@Severity(SeverityLevel.MINOR)

	@Description("Test Description: Verify Tutor can able to delete single message in a batch chat group")

	@Story("Verify Delete Single Message in Batch Chat Group")
	public void testDeleteSingleMessageByStudentOne() {
		logger.info("Starting of testDeleteSingleMessageByStudentOne method");

		try {
			super.testDeleteSingleMessage(student1ChatsPage);

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Delete Single Message By Tutor : " + e.getMessage());
			logger.error("Error occured while testing Delete Single Message  By Tutor", e);
		}

		logger.info("Ending of testDeleteSingleMessageByStudentOne method");
	}

	@Test(priority = 16, description =
	  "Verify Tutor can able to Delete Student Created Group ")
	  
	  @Severity(SeverityLevel.MINOR)
	  
	  @Description("Test Description: Verify Tutor can able to Delete Student Created Group"
	  )
	  
	  @Story("Verify Delete Group") public void testDeleteGroupByStudentOne() {
	  logger.info("Starting of testDeleteGroupByTutor method"); try {
	  student1ChatsPage.clickOnMenuVerticalIcon();
	  student1ChatsPage.clickOnDeleteGroup();
	  
	  String deleteConfirmationTxt =
	  student1ChatsPage.getHeaderDeleteConfirmationTxt();
	  Assert.assertEquals(deleteConfirmationTxt,
	  expectedAssertionsProp.getProperty(DELETE_CONFIRMATION_TXT));
	  
	  student1ChatsPage.clickOnDeleteButton();
	  
	  String deleteGroup = student1ChatsPage.getDeleteGroupTxt();
	  Assert.assertEquals(deleteGroup,
	  expectedAssertionsProp.getProperty("toast.message.delete.group.conversation")
	  );
	  
	  // student1ChatsPage.clickOnSearchRecipients(testDataProp.getProperty(
	  STUDENT_CREATED_GROUP_NAME));
	  
	  // Not working in the site in progress of assertion
	  
	  // Validating the Deleted Conversation //
	  assertTrue(this.student1ChatsPage.getNoConversationTxt());
	  
	  } catch (Exception e) {
	  Assert.fail("Exception occured while testing Delete Group : " +
	  e.getMessage()); logger.error("Error occured while testing Delete Group", e);
	  }
	  
	  logger.info("Ending of testDeleteGroupByTutor method"); }
*/
	
	@Test(priority = 8, description = "Verify StudentTwo can able to Leave Group from StudentOne Created Group")
	@Severity(SeverityLevel.MINOR)
	@Description("Test Description: Verify StudentTwo can able to Leave Group from StudentOne Created Group")
	@Story("Verify Leave Group")
	public void testLeaveGroupByStudentTwo() {
		logger.info("Starting of testLeaveGroupByStudentTwo method");

		try {
			student2ChatsPage.clickOnMenuVerticalIcon();
			student2ChatsPage.clickOnLeaveGroup();

			String deleteConfirmationTxt = student2ChatsPage.getHeaderConfirmationTxt();
			Assert.assertEquals(deleteConfirmationTxt, expectedAssertionsProp.getProperty(LEAVE_CONFIRMATION_TXT));

			student2ChatsPage.clickOnLeaveButton();

			String leaveGroup = student2ChatsPage.getLeftGroupTxt();
			Assert.assertEquals(leaveGroup, expectedAssertionsProp.getProperty(TOAST_FOR_LEAVE_GROUP_TXT));

			student2ChatsPage.clickOnSearchRecipients(testDataProp.getProperty(STUDENT_CREATED_GROUP_NAME));
			
			Assert.assertEquals(student2ChatsPage.getNoConversationFoundTxt(), expectedAssertionsProp.getProperty(NO_CONVERSATION_TXT));

		} catch (Exception e) {
			Assert.fail("Exception occured while testing Leave Group : " + e.getMessage());
			logger.error("Error occured while testing Leave Group", e);
		}

		logger.info("Ending of testLeaveGroupByStudentTwo method");
	}
	@AfterClass
	public void quitDriver() {
		logger.info("Starting of quitDriver method");

		try {
			if (studentDriver1 != null && student2ChatsPage != null) {
				Thread.sleep(5000);
				this.loginPage.clickOnLogOut();
				this.quitDriver(WEB_DRIVER.STUDENT_ONE_DRIVER_TEST);
				this.quitDriver(WEB_DRIVER.STUDENT_TWO_DRIVER_TEST);
				logger.info("Driver quit successfully");
			}
		} catch (Exception ex) {
			logger.error(ex.getMessage());
		}

		logger.info("Ending of quitDriver method");
	}

}
