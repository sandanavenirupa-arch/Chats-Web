package com.classplusapp.web.pages.student;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;
import com.classplusapp.web.pages.tutor.ChatTutorTestPage;

public class AyushPage  extends BaseClassplusAutomationPage {
	
	@FindBy(xpath = "//p[normalize-space()='Chats']")  
	private WebElement chatTabSelector;
	
	@FindBy(xpath = "//p[normalize-space()='Store']")  
	private WebElement storeTabSelector;
	
	@FindBy(xpath = "//div[contains(@class,'Dropdown_Btn')]")  
	private WebElement plusIconSelector;
	
	@FindBy(xpath = "//li[@class='Header_listItems__2e5-B']")  
	private WebElement newGroupChatSelector;
	
	@FindBy(xpath = "//input[@placeholder='Enter group name (required)']")  
	public WebElement groupNameSelector;
	
	@FindBy(xpath = "//button[@class='CreateGroup_done__2AIZr']")  
	public WebElement createGroupSelector;
	
	@FindBy(xpath = "//div[@class='rrt-title']")  
	public WebElement negativePopUpSelector;
	
	@FindBy(xpath = "//div[contains(@class,'rrt-title')]")  
	public WebElement positivePopUpSelector;
	
	@FindBy(xpath = "//div[@class='InfiniteScroll_InfiniteScroll__3CYvZ']//div[1]//div[1]//span[2]//input[1]")  
	public WebElement groupUsersSelectors;
	
	@FindBy(xpath = "//input[@placeholder='Search by name or number']")  
	public WebElement searchBarSelector;

	@FindBy(xpath = "//div[@class='List_msgText__9G79W']")  
	public WebElement firstElementFromSearchResultSelector;
	
	@FindBy(xpath = "//img[@class='input_right__2Z46_']")  
	public WebElement sendMessageSelector;
	
	@FindBy(xpath = "//textarea[contains(@placeholder,'Write something here …')]")
	public WebElement typeMessageSelector;
	
	@FindBy(xpath = "//div[contains(@class,'List_senderName__UvVhm')]//span[contains(text(),'Gunjan Gupta')]")
	public WebElement latestConversationSelector;
	
	@FindBy(xpath = "//span[normalize-space()='!!@#$%%^%^&^&*()']")
	public WebElement latestMessageSelector;
	
	@FindBy(xpath = "//span[@class='Header_verticalText__2JxzK']")
	public WebElement threeDotsSelector;
	
	@FindBy(xpath = "//li[6]")
	private WebElement groupInformationSelector;
	
	@FindBy(xpath = "//div[6]//div[1]//a[1]")
	public WebElement openCourseSelector;
	
	@FindBy(xpath = "//p[normalize-space()='Talk to Tutor']")
	public WebElement clickTalkToTutorSelector;
	
	@FindBy(xpath = "//span[normalize-space()='Chats']")
	public WebElement verifyChatPageSelector;
	
	@FindBy(xpath = "//p[normalize-space()='Talk to Tutor']")
	public WebElement verifyStorePageSelector;
	
	@FindBy(xpath = "//span[normalize-space()='1232asdasd12323khnsd']")
	public WebElement lastMessageSelectorForAlphaNumbericText;
	
	@FindBy(xpath = "//span[normalize-space()='1232334']")
	public WebElement lastMessageSelectorForDigitsText;

	@FindBy(xpath = "//span[normalize-space()='Double space']")
	public WebElement lastMessageSelectorForDoubleSpacesText;
	
	@FindBy(xpath = "//span[normalize-space()='हिंदी भाषा में परीक्षण']")
	public WebElement lastMessageSelectorForDifferentLanguageText;

	@FindBy(xpath = "//span[normalize-space()='!!@#$%%^%^&^&*()']")
	public WebElement lastMessageSelectorForSpecialCharaters;
	
	@FindBy(xpath = "//div[@class='List_senderName__UvVhm']//span")
	public WebElement searchConversationSelector;
	
	public AyushPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StudentConversationPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StudentConversationPage method");
	}
	
	public void openChatTab() {
		logger.info("Starting of clickOnStudentGroup method");
		
		this.clickOnWebElement(chatTabSelector);
		
		logger.info("Ending of clickOnStudentGroup method");
	}
	
	public void openStoreTab() {
		logger.info("Starting of clickOnStudentGroup method");
		
		this.clickOnWebElement(storeTabSelector);
		
		logger.info("Ending of clickOnStudentGroup method");
	}
	
	public void clickPlusIcon() {
		logger.info("Starting of clickPlusIcon method");
		
		this.clickOnWebElement(plusIconSelector);
		
		logger.info("Ending of clickPlusIcon method");
	}
	
	public void selectCreateGroup() {
		logger.info("Starting of selectCreateGroup method");
		
		this.clickOnWebElement(newGroupChatSelector);
		
		logger.info("Ending of selectCreateGroup method");
	}
	
	public void enterField(WebElement selector, String inputValue) {
		logger.info("Starting of enterField method");

		selector.sendKeys(inputValue);

		logger.info("Ending of enterField method");
	}
	
	public void clickCreateGroup() {
		logger.info("Starting of enterField method");

		this.clickOnWebElement(createGroupSelector);

		logger.info("Ending of enterField method");
	}
	
	public boolean verifyGroupCreationNegativeCase() {
		logger.info("Starting of enterField method");

		return negativePopUpSelector.isDisplayed();
	}
	
	public void selectGroupUsers() {
		logger.info("Starting of selectGroupUsers method");

		for (int i = 0; i < 2; i++) {
			this.clickOnWebElement(groupUsersSelectors);
		}	

		logger.info("Ending of selectGroupUsers method");
	}
	
	public boolean verifyGroupCreationPositiveCase() {
		logger.info("Starting of enterField method");

		return positivePopUpSelector.isDisplayed();
	}
	
	
	public void openConversationForSelector(WebElement selector) {
		logger.info("Starting of openConversationForSelector method");

		this.clickOnWebElement(selector);
		
		logger.info("Starting of openConversationForSelector method");
	}
	
	public void sendMessage(WebElement selector,String message) {
		logger.info("Starting of sendMessage method");
		
		selector.sendKeys(message);
		this.clickOnWebElement(sendMessageSelector);
		
		logger.info("Ending of sendMessage method");
	}
	
	public String verifyLatestConversationDisplay() {
		logger.info("Starting of sendMessage method");
		return this.latestConversationSelector.getText();
	}
	
	public String verifyLatestMessage(WebElement selector) {
		logger.info("Starting of sendMessage method");
		return selector.getText();
	}

	public String sendAttachment() {
		logger.info("Starting of sendMessage method");
		return this.latestMessageSelector.getText();
	}
	
	public void clickOnSelector(WebElement selector) {
		logger.info("Starting of verifyMessagetime method");

		this.clickOnWebElement(selector);
		
		logger.info("Ending of verifyMessagetime method");
	}
	
	public boolean verifyGroupInfoDisplay() {
		logger.info("Starting of verifyMessagetime method");
		try {
			return this.groupInformationSelector.isDisplayed();
		} catch (Exception error) {
			return false;
		}
	}
	
	public boolean verifyChatPage() {
		logger.info("Starting of verifyChatPage method");

		return this.verifyChatPageSelector.isDisplayed();
	}
	
	public boolean verifyStorePage() {
		logger.info("Starting of verifyChatPage method");

		return this.verifyStorePageSelector.isDisplayed();
	}
	
	public String verifySearchedConversation() {
		logger.info("Starting of verifyChatPage method");

		return this.searchConversationSelector.getText();
	}
	
	private static final Logger logger = Logger.getLogger(StudentConversationPage.class.getName());
}



