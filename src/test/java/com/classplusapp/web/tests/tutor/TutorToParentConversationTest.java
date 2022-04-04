package com.classplusapp.web.tests.tutor;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.classplusapp.web.pages.ChatsPage;
import com.classplusapp.web.pages.tutor.TutorConversationPage;
import com.classplusapp.web.tests.CommonChatConversationTest;

public class TutorToParentConversationTest extends CommonChatConversationTest {

	private WebDriver tutorDriver = null;
	private WebDriver parentDriver = null;
	private ChatsPage tutorChatsPage = null;
	private ChatsPage parentChatsPage = null;
	private TutorConversationPage tutorConversationPage = null;

	private static final Logger logger = Logger.getLogger(TutorToStudentConversationTest.class.getName());

	@BeforeClass
	@Parameters({ "browser", "orgCode", "tutorMobileNumber", "parentMobileNumber", "emailAddress" })
	public void initClassplusSiteLogin(String browser, String orgCode, String tutorMobileNumber,
			String parentMobileNumber, String emailAddress) throws Exception {
		logger.info("Starting of initClassplusSiteLogin method in TutorConversationTest");

		this.tutorDriver = super.loginClassPlusSite(browser, orgCode, tutorMobileNumber, emailAddress,
				WEB_DRIVER.TUTOR_DRIVER_TEST);
		this.tutorChatsPage = new ChatsPage(this.tutorDriver);

		this.parentDriver = super.loginClassPlusSite(browser, orgCode, parentMobileNumber, emailAddress,
				WEB_DRIVER.FACULTY_ONE_DRIVER_TEST);
		this.parentChatsPage = new ChatsPage(this.parentDriver);

		this.tutorConversationPage = new TutorConversationPage(this.tutorDriver);
		
		logger.info("Ending of initClassplusSiteLogin method in TutorConversationTest");
	}
}