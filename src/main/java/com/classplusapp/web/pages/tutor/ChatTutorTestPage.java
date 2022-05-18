package com.classplusapp.web.pages.tutor;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;

public class ChatTutorTestPage extends BaseClassplusAutomationPage {

	public ChatTutorTestPage(WebDriver driver) {
		super(driver);

		PageFactory.initElements(driver, this);

	}

	private static final Logger logger = Logger.getLogger(ChatTutorTestPage.class.getName());

	@FindBy(xpath = "//div[@class='profile-name-and-options']//div")
	public WebElement userProfile;	
	
	@FindBy(xpath = "//div[contains(@class,'Dropdown_Btn')]")
	private WebElement plusIconSelector;

	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[4]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[2]/ul[1]/li[2]")
	private WebElement newGroupChatSelector;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[4]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[2]/ul[1]/li[4]")
	private WebElement multiBatchAnnouncementSelector;

	@FindBy(xpath = "//input[contains(@placeholder,'Enter group name (required)')]")
	public WebElement enterGroupNameSelector;
	
	@FindBy(xpath = "//div[contains(@class,'InfiniteScroll_InfiniteScroll__3CYvZ')]//div[1]//div[1]//span[2]//input[1]")
	private WebElement groupUsersSelectors;
		
	@FindBy(xpath = "//button[contains(@class,'CreateGroup_done__2AIZr')]")
	private WebElement createGroupChatSelector;
	
	@FindBy(xpath = "//div[@class='Header_nameContainer__3MWIq']")
	private WebElement getConversationNameSelector;
	
	//input[@placeholder='Search by name or number']
	@FindBy(xpath = "//input[@placeholder='Search by name or number']")
	public WebElement searchBarSelector;
	
	@FindBy(xpath = "//input[@placeholder='Search for Batches']")
	public WebElement searchBatchSelector;
	
	@FindBy(xpath = "//div[@class='List_senderName__UvVhm']")
	public WebElement firstElementFromSearchResultSelector;
	
	@FindBy(xpath = "//div[@class='Header_nameContainer__3MWIq']//span//span[contains(text(),'DVRSCUPB')]")
	public WebElement userProfileSelector;
	
	@FindBy(xpath = "//div[@class='profile-name-container']")
	private WebElement getProfileName;
	
	@FindBy(xpath = "//textarea[contains(@placeholder,'Write something here …')]")
	public WebElement typeMessageSelector;
	
	@FindBy(xpath = "//div[@class='List_senderName__UvVhm']")
	public WebElement selectBatchSelectorChatPage;
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[4]/div[3]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/a[1]/div[2]")
	public WebElement selectBatchSelectorBatchPage;
	
	@FindBy(xpath = "//img[contains(@class,'input_right__2Z46_')]")
	public WebElement sendMessageSelector;
	
	@FindBy(xpath = "//span[normalize-space()='Announcements']")
	public WebElement announcementSelector;
	
	@FindBy(xpath = "//div[@class='List_msgText__9G79W']")
	public WebElement sendEmojiFirstElementSelector;
	
	//span[normalize-space()='MULTI Batch Announcement']
	@FindBy(xpath = "//h3[@class='anc-desc']")
	public WebElement latestAnnouncementSelector;	
	
	@FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[4]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[22]/div[1]/span[1]/div[1]/span[1]")
	public WebElement latestMessageSelector;
	
	@FindBy(xpath = "(//div[contains(@class, 'List_senderName__UvVhm') and contains(.//span, 'DVRSCUPB')]//span)//div")
	public WebElement getMessageTimeSelector;
	
	@FindBy(xpath = "(//div[contains(@class, 'List_senderName__UvVhm') and contains(.//span, 'Free Online test leads')]//span)//div")
	public WebElement getMessageTimeSelectorForOldConversation;
	
	@FindBy(xpath = "(//div[contains(@class, 'Details_msgsContainer__nQ3R5')]//span//div)")
	public WebElement getOldMessageSelector;
	
	@FindBy(xpath = "//span[@class='Header_verticalText__2JxzK']")
	public WebElement threeDotsSelector;
	
	@FindBy(xpath = "//div[1]//div[1]//div[1]//div[2]//ul[1]//li[6]")
	public WebElement groupInformationSelector;
	
	@FindBy(xpath = "//span[@class='CreateGroup_adminLable__38zVL']")
	public WebElement adminLabelSelector;
	
	@FindBy(xpath = "//span[normalize-space()='multiple users chat']")
	public WebElement lastMessageSelectorForMultiUsersChat;
	
	@FindBy(xpath = "//span[normalize-space()='Verifying Send Message']")
	public WebElement lastMessageSelectorForVerifySendMessage;
	
	@FindBy(xpath = "//span[normalize-space()='Verifying multiGroup Chat']")
	public WebElement lastMessageSelectorForMultiGroupChat;	
	
	@FindBy(xpath = "//span[normalize-space()='testing empji - ❤']")
	public WebElement lastMessageSelectorForEmoticons;	
	
	@FindBy(xpath = "//div[@class='List_senderName__UvVhm']//span")
	public WebElement searchedConversationSelector;

	public void selectBatch(WebElement selector) {
		logger.info("Starting of sendMessage method");
		
		this.clickOnWebElement(selector);
		
		logger.info("Ending of sendMessage method");
	}
	
	public void sendMessage(WebElement selector,String message) {
		logger.info("Starting of sendMessage method");
		
		selector.sendKeys(message);
		this.clickOnWebElement(sendMessageSelector);
		
		logger.info("Ending of sendMessage method");
	}	
	
	public void clickOnPlusIcon() {
		logger.info("Starting of clickOnPlusIcon method");

		this.clickOnWebElement(plusIconSelector);

		logger.info("Ending of clickOnPlusIcon method");
	}

	public void clickNewGroupChat() {
		logger.info("Starting of clickNewGroupChat method");

		this.clickOnWebElement(newGroupChatSelector);

		logger.info("Ending of clickNewGroupChat method");
	}
	
	public void clickOnAnnouncements() {
		logger.info("Starting of clickOnAnnouncement method");

		this.clickOnWebElement(announcementSelector);

		logger.info("Ending of clickOnAnnouncement method");
	}
	
	public void clickMultiBatchAnnouncement() {
		logger.info("Starting of clickNewGroupChat method");

		this.clickOnWebElement(multiBatchAnnouncementSelector);

		logger.info("Ending of clickNewGroupChat method");
	}

	public void clickEnterNewGroupName() {
		logger.info("Starting of clickEnterNewGroupName method");

		this.clickOnWebElement(enterGroupNameSelector);

		logger.info("Ending of clickEnterNewGroupName method");
	}

	public void enterField(WebElement selector, String inputValue) {
		logger.info("Starting of enterField method");

		selector.sendKeys(inputValue);

		logger.info("Ending of enterField method");
	}
		
	public void selectGroupUsers() {
		logger.info("Starting of selectGroupUsers method");

		for (int i = 0; i < 2; i++) {
			this.clickOnWebElement(groupUsersSelectors);
		}	

		logger.info("Ending of selectGroupUsers method");
	}
	
	public void createGroupChat() {
		logger.info("Starting of createGroupChat method");

		this.clickOnWebElement(createGroupChatSelector);

		logger.info("Ending of createGroupChat method");
	}
	
	public boolean getConversationName() {
		logger.info("Starting of getConversationName method");

		return getConversationNameSelector.isDisplayed();
	}	
	
	public void openConversationForSelector(WebElement Selector) { 
		logger.info("Starting of openConversationForSelector method");

		this.clickOnWebElement(Selector);
		
		logger.info("Ending of openConversationForSelector method");
	}
	
	public void openUserProfile() {
		logger.info("Starting of openConversationForSelector method");

		this.clickOnWebElement(userProfileSelector);
		
		logger.info("Ending of openConversationForSelector method");
	}
	
	public String verifyUserProfile() {
		logger.info("Starting of verifyUserProfile method --------- ");
		logger.info(this.userProfile.getText());
		return this.userProfile.getText();
	}
	
	public String verifyAnnouncement() {
		logger.info("Starting of verifyUserProfile method");

		return this.latestAnnouncementSelector.getText();
	}
	
	public boolean verifySendMessage(String textMessage) {
		logger.info("Starting of verifySendMessage method");

		return this.latestMessageSelector.equals(textMessage);
	}
	
	public boolean verifyMessagetime(WebElement selector) {
		logger.info("Starting of verifyMessagetime method");

		return selector.isDisplayed();
	}	
	
	public boolean verifyOldMessages() {
		logger.info("Starting of verifyMessagetime method");

		return getOldMessageSelector.isDisplayed();
	}	
	
	public void clickOnSelector(WebElement selector) {
		logger.info("Starting of verifyMessagetime method");

		this.clickOnWebElement(selector);
		
		logger.info("Ending of verifyMessagetime method");
	}
	
	public String verifyAdmin() {
		logger.info("Starting of verifyMessagetime method");

		return this.adminLabelSelector.getText();
	}
	
	public String verifySearchedConversation() {
		logger.info("Starting of verifyMessagetime method");

		return this.searchedConversationSelector.getText();
	}
	
	public String verifyLatestMessage(WebElement selector) {
		logger.info("Starting of verifyMessagetime method");

		return selector.getText();
	}
	
	
}

/*
 * package com.classplusapp.web.pages.student;
 * 
 * import org.apache.log4j.Logger; import org.openqa.selenium.WebDriver; import
 * org.openqa.selenium.WebElement; import org.openqa.selenium.support.FindBy;
 * import org.openqa.selenium.support.PageFactory;
 * 
 * import com.classplusapp.web.pages.BaseClassplusAutomationPage;
 * 
 * public class NewGroupChat extends BaseClassplusAutomationPage {
 * 
 * public NewGroupChat(WebDriver driver) { super(driver);
 * 
 * PageFactory.initElements(driver, this);
 * 
 * }
 * 
 * private static final Logger logger =
 * Logger.getLogger(NewGroupChat.class.getName());
 * 
 * @FindBy(xpath = "//div[contains(@class,'Dropdown_Btn')]") private WebElement
 * plusIconSelector;
 * 
 * 
 * 
 * public void clickOnCloseAddPopup() {
 * logger.info("Starting of clickOnCloseAddPopup method");
 * 
 * this.clickOnWebElement(plusIconSelector);
 * 
 * logger.info("Ending of clickOnCloseAddPopup method"); }
 * 
 * public void clickOnNewGroupChat() { logger.info("Click on New Group chat");
 * 
 * this.clickOnWebElement(plusIconSelector); } }
 * 
 */
