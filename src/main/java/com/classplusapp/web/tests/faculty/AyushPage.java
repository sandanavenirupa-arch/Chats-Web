//package com.classplusapp.web.tests.faculty;
//
//public class AyushPage {
//
//}

package com.classplusapp.web.tests.faculty;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;
import com.classplusapp.web.pages.student.StudentConversationPage;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class AyushPage extends BaseClassplusAutomationPage {

	private static final Logger logger = Logger.getLogger(StudentConversationPage.class.getName());

	public AyushPage(WebDriver driver) {
		// TODO Auto-generated constructor stub

		super(driver);
		logger.info("Starting of StudentConversationPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StudentConversationPage method");
	}

	@FindBy(xpath = "//p[normalize-space()='Chats']")
	private WebElement chatTabSelector;

	@FindBy(xpath = "//p[normalize-space()='Batches']")
	private WebElement batchTabSelector;

	@FindBy(xpath = "//input[@placeholder='Search by name or number']")
	public WebElement searchBarSelector;

	@FindBy(xpath = "//div[@class='List_msgText__9G79W']")
	public WebElement firstElementFromSearchResultSelector;

	@FindBy(xpath = "//textarea[contains(@placeholder,'Write something here …')]")
	public WebElement typeMessageSelector;

	@FindBy(xpath = "//img[@class='input_right__2Z46_']")
	public WebElement sendMessageSelector;

	@FindBy(xpath = "//span[normalize-space()='!!@#$%%^%^&^&*()']")
	public WebElement latestMessageSelector;

	@FindBy(xpath = "//div[contains(@class,'Dropdown_Btn')]//*[name()='svg']")
	private WebElement plusIconSelector;

	@FindBy(xpath = "//ul[1]//li[3]")
	private WebElement broadCastSelector;

	@FindBy(xpath = "//li[4]")
	private WebElement multiBatchSelector;

	@FindBy(xpath = "//input[@placeholder='Search for Batches']")
	public WebElement searchBatchSelector;
	
	@FindBy(xpath = "//span[normalize-space()='Chat-Automation-Batch']")
	public WebElement getSelectedBatchSelector;

	@FindBy(xpath = "//div[contains(@class,'List_header')]//div[1]//div[1]//span[2]//input[1]")
	public WebElement searchBatchSelectorForAnnouncement;

	@FindBy(xpath = "//span[normalize-space()='Chat-Automation-Batch']")
	public WebElement selectBatchSelectorBatchPage;

	@FindBy(xpath = "//span[normalize-space()='Announcements']")
	public WebElement announcementSelector;

	@FindBy(xpath = "//div[@class='infinite-scroll-component']//div[1]//div[2]//div[1]//div[2]//div[3]//h3[1]//span[1]")
	public WebElement LastAnnouncementSelector;

	@FindBy(xpath = "//div[@class='Header_header__39F7j']//div[contains(@class,'Dropdown_Btn__3FGw8')]")
	public WebElement filterDropDownSelector;
	
	@FindBy(xpath = "//span[normalize-space()='123nkjhn34223']")
	public WebElement lastMessageSelectorForAlphaNumbericText;
	
	@FindBy(xpath = "//span[normalize-space()='1232312432123']")
	public WebElement lastMessageSelectorForDigitsText;

	@FindBy(xpath = "//span[normalize-space()='Double space']")
	public WebElement lastMessageSelectorForDoubleSpacesText;
	
	@FindBy(xpath = "//span[normalize-space()='हिंदी भाषा में परीक्षण']")
	public WebElement lastMessageSelectorForDifferentLanguageText;
	
	@FindBy(xpath = "//div[@class='List_senderName__UvVhm']//span")
	public WebElement searchedConversationSelector;
	
	public void openChatTab() {
		logger.info("Starting of clickOnStudentGroup method");

		this.clickOnWebElement(chatTabSelector);

		logger.info("Ending of clickOnStudentGroup method");
	}

	public void openBatchTab() {
		logger.info("Starting of clickOnStudentGroup method");

		this.clickOnWebElement(batchTabSelector);

		logger.info("Ending of clickOnStudentGroup method");
	}

	public void enterField(WebElement selector, String inputValue) {
		logger.info("Starting of enterField method");

		selector.sendKeys(inputValue);

		logger.info("Ending of enterField method");
	}

	public void openConversationForSelector(WebElement selector) {
		logger.info("Starting of openConversationForSelector method");

		this.clickOnWebElement(selector);

		logger.info("Starting of openConversationForSelector method");
	}

	public void sendMessage(WebElement selector, String message) {
		logger.info("Starting of sendMessage method");

		selector.sendKeys(message);
		this.clickOnWebElement(sendMessageSelector);

		logger.info("Ending of sendMessage method");
	}

	public String verifyLatestMessage() {
		logger.info("Starting of sendMessage method");
		return this.latestMessageSelector.getText();
	}

	public boolean verifyFilterDropDownSelector() {
		logger.info("Starting of verifyFilterDropDownSelector method");
		
		try {
			return this.filterDropDownSelector.isDisplayed();
		} catch (Exception e) {
			logger.error("Error occured while testing Chats Tab, here is the error - ", e);
			return false;
		}
	}

	public void clickPlusIcon() {
		logger.info("Starting of clickPlusIcon method");
		try {
			this.plusIconSelector.click();;
		} catch (Exception e) {
			System.out.println();
		}

		logger.info("Ending of clickPlusIcon method");
	}

	public void clickBroadcastDropdown() {
		logger.info("Starting of clickPlusIcon method");

		this.clickOnWebElement(broadCastSelector);

		logger.info("Ending of clickPlusIcon method");
	}

	public void clickMultiBatchAnnouncementDropdown() {
		logger.info("Starting of clickPlusIcon method");

		this.clickOnWebElement(multiBatchSelector);

		logger.info("Ending of clickPlusIcon method");
	}

	public String getSelectedBatchName() {
		logger.info("Starting of getSelectedBatchName method");

		return getSelectedBatchSelector.getText();
	}

	public void selectBatch(WebElement selector) {
		logger.info("Starting of sendMessage method");

		this.clickOnWebElement(selector);

		logger.info("Ending of sendMessage method");
	}

	public void clickOnAnnouncements() {
		logger.info("Starting of clickOnAnnouncement method");

		this.clickOnWebElement(announcementSelector);

		logger.info("Ending of clickOnAnnouncement method");
	}

	public String getLastAnnouncementText() {
		logger.info("Starting of clickOnAnnouncement method");

		return LastAnnouncementSelector.getText();
	}
	
	public String getLastMessageText(WebElement selector) {
		logger.info("Starting of getLastMessageForText method");
		
		return selector.getText();
	}
	
	public String verifySearchedConversation() {
		logger.info("Starting of getLastMessageForText method");
		
		return searchedConversationSelector.getText();
	}


}
