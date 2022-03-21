package com.classplusapp.web.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ChatsPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//img[@alt='close']")
	private WebElement imgClose;

	@FindBy(xpath = "//p[contains(text(),'Batches')]")
	private WebElement dashBoard;

	@FindBy(xpath = "//p[contains(text(),'Chats')]")
	private WebElement lblChatsTab;

	@FindBy(xpath = "//span[text()='Chats']")
	private WebElement lblChats;

	@FindBy(xpath = "//div[@class='Dropdown_ChatDropdown__34tKP ChatDropdown undefined']")
	private WebElement imgMoreOptions;

	@FindBy(xpath = "//span[text()='Filters']")
	private WebElement lblFiltersTxt;

	@FindBy(xpath = "//lable[text()='Students']")
	private WebElement lblStudentsTxt;

	@FindBy(xpath = "//img[@src='/newApp/static/media/filter.979b8d83.svg']")
	private WebElement imgFilters;
	
	@FindBy(xpath="//span[contains(text(),'Apply')]")
	private WebElement btnApply;

	@FindBy(xpath = "//input[@placeholder='Search by name or number']")
	private WebElement txtSearchBar;
	
	@FindBy(xpath = "//lable[text()='Students']/parent::div/child::input")
	private WebElement chkStudentRecipient;

	@FindBy(xpath = "//span[text()='Select recipient(s)']")
	private WebElement lblSelectRecipients;
	
	@FindBy(xpath = "//img[@class='input_left__2FOuN input_attachmentImg__3M88i']")
	private WebElement imgAttachment;

	@FindBy(xpath = "//input[@type='file']")
	private WebElement etInputFile;

	@FindBy(xpath = "//li[text()='Documents']")
	private WebElement lblDocument;

	@FindBy(xpath = "//li[text()='Images']")
	private WebElement lblImage;
	
	@FindBy(xpath = "//img[@src='/newApp/static/media/SendIcon.8015788b.svg']")
	private WebElement imgSendButton;
	
	@FindBy(xpath = "//textarea[@placeholder='Write something here …']")
	private WebElement txtWriteSomethingHere;

	@FindBy(xpath = "//img[@class='input_right__2Z46_']")
	private WebElement btnSend;
	
	@FindBy(xpath = "//span[@class='Header_verticalText__2JxzK']")
	private WebElement mnuThreeDotVerticalIcon;
	
	//li[text()='Clear conversation']
	//li[text()='Report Conversation']
	//li[@class='Header_listItems__8Wkki'] //img[@src='/newApp/static/media/turnOffReplies.954f5a78.svg']
	//li[@class='Header_listItems__8Wkki'] //img[@src='/newApp/static/media/unmute.1911ac56.svg']
	
	

	public ChatsPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of ChatsPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of ChatsPage method");
	}

	public void clickOnCloseAddPopup() {
		logger.info("Starting of clickOnCloseAddPopup method");

		this.clickOnWebElement(imgClose);

		logger.info("Starting of clickOnCloseAddPopup method");
	}

	public void clickOnChatsTab() {
		logger.info("Starting of clickOnChatsTab method");

		this.lblChatsTab.click();

		logger.info("Starting of clickOnChatsTab method");
	}

	public void clickOnImgMoreOptions() {
		logger.info("Starting of clickOnImgMoreOptions method");

		this.clickOnWebElement(imgMoreOptions);

		logger.info("Starting of clickOnImgMoreOptions method");
	}

	public void clickOnFilters() {
		logger.info("Starting of clickOnFilters method");

		try {
			this.explicitWait(imgFilters);
			this.imgFilters.click();

		} catch (Exception e) {
			this.explicitWait(imgFilters);
			this.clickOnWebElement(imgFilters);
		}

		logger.info("Starting of clickOnFilters method");
	}
	
	public void clickOnStudentRecipient() {
		logger.info("Starting of clickOnStudentRecipient method");

		this.explicitWait(chkStudentRecipient);
		this.clickOnWebElement(chkStudentRecipient);

		logger.info("Starting of clickOnStudentRecipient method");
	}
	
	public void clickOnApplyButton() {
		logger.info("Starting of clickOnApplyButton method");
		
		this.btnApply.click();
		
		logger.info("Ending of clickOnApplyButton method");
	}
	
	public void clickOnSearchRecipients(String userName) {
		logger.info("Starting of clickOnSearchRecipients method");
	
		this.txtSearchBar.click();
		this.txtSearchBar.sendKeys(userName);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		logger.info("Starting of clickOnSearchRecipients method");
	}

	public void clickOnImgAttachment() {
		logger.info("Starting of clickOnDocumentLabel method");

		this.clickOnWebElement(imgAttachment);

		logger.info("Starting of clickOnDocumentLabel method");
	}

	public void clickOnDocumentLabel(String filePath) {
		logger.info("Starting of clickOnDocumentLabel method");

		lblDocument.click();
		etInputFile.sendKeys(filePath);
		this.closeOSWindow();

		logger.info("Starting of clickOnDocumentLabel method");
	}

	public void cllickOnImageLabel(String filePath) {
		logger.info("Starting of cllickOnImageLabel method");

		lblImage.click();
		etInputFile.sendKeys(filePath);
		imgSendButton.click();
		this.closeOSWindow();

		logger.info("Starting of cllickOnImageLabel method");
	}

	public void clickOnWriteSomeThingHereLabel() {
		logger.info("Starting of clickOnWriteSomeThingHereLabel method");

		this.txtWriteSomethingHere.click();
		this.txtWriteSomethingHere.sendKeys("testing send announcement");

		logger.info("Starting of clickOnWriteSomeThingHereLabel method");
	}

	public void clickOnSendButton() {
		logger.info("Starting of clickOnSendButton method");

		this.btnSend.click();

		logger.info("Starting of clickOnSendButton method");
	}

	// Assertions for Home Page
	public String getDashBoardText() {
		logger.info("Starting of getDashBoardText method");
		logger.info("Ending of getDashBoardText method");
		
		return dashBoard.getText();
	}
	
	public String getLblChatsTabTxt() {
		logger.info("Starting of getLblChatsTabTxt method");
		logger.info("Ending of getLblChatsTabTxt method");
		
		return lblChatsTab.getText();
	}

	public String getLblChatsTxt() {
		logger.info("Starting of getLblChatsTxt method");
		logger.info("Ending of getLblChatsTxt method");

		this.explicitWait(lblChats);
		return lblChats.getText();
	}

	public boolean getImgMoreOptions() {
		logger.info("Starting of getImgMoreOptions method");
		logger.info("Ending of getImgMoreOptions method");

		return imgMoreOptions.isDisplayed();
	}
	
	public String getLblFiltersTxt() {
		logger.info("Starting of getLblFiltersTxt method");
		logger.info("Ending of getLblFiltersTxt method");
	
		return lblFiltersTxt.getText();
	}
	
	public String getLblStudentsTxt() {
		logger.info("Starting of getLblStudentsTxt method");
		logger.info("Ending of getLblStudentsTxt method");
		
		return lblStudentsTxt.getText();
	}
	
	public String getLblSelectRecipientsTxt() {
		logger.info("Starting of getLblSelectRecipientsText method");
		logger.info("Ending of getLblSelectRecipientsText method");

		return lblSelectRecipients.getText();
	}
	
	public  boolean getImgFilters() {
		logger.info("Starting of getImgFilters method");
		logger.info("Ending of getImgFilters method");
		
		this.explicitWait(imgFilters);
		return imgFilters.isDisplayed();
	}

	public boolean getBtnApply() {
		logger.info("Starting of getBtnApply method");
		logger.info("Ending of getBtnApply method");
		
		return btnApply.isDisplayed();
	}
	
	public boolean getWriteSomethingHereTxt() {
		logger.info("Starting of getWriteSomethingHereTxt method");
		logger.info("Ending of getWriteSomethingHereTxt method");
		
		return txtWriteSomethingHere.isDisplayed();
	}
}
