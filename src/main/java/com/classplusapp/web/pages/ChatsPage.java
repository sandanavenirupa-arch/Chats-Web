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

	@FindBy(xpath = "//span[text()='Select recipient(s)']")
	private WebElement lblSelectRecipients;
	
	@FindBy(xpath = "//img[@class='input_left__2FOuN input_attachmentImg__3M88i']")
	private WebElement imgAttachment;

	@FindBy(xpath = "//input[@type='file']")
	private WebElement etInputFile;

	@FindBy(xpath = "//li[text()=' Documents']")
	private WebElement lblDocument;

	@FindBy(xpath = "//li[text()=' Documents']")
	private WebElement lblImage;

	@FindBy(xpath = "//textarea[@placeholder='Write something here …']")
	private WebElement etWriteSomethingHere;

	@FindBy(xpath = "//img[@class='input_right__2Z46_']")
	private WebElement btnSend;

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

		this.explicitWait(lblChatsTab);
		this.lblChatsTab.click();

		logger.info("Starting of clickOnChatsTab method");
	}

	public void clickOnImgMoreOptions() {
		logger.info("Starting of clickOnImgMoreOptions method");

		this.explicitWait(imgMoreOptions);
		this.clickOnWebElement(imgMoreOptions);

		logger.info("Starting of clickOnImgMoreOptions method");
	}

	public void clickOnImgAttachment() {
		logger.info("Starting of clickOnDocumentLabel method");

		this.explicitWait(imgAttachment);
		this.clickOnWebElement(imgAttachment);

		logger.info("Starting of clickOnDocumentLabel method");
	}

	public void clickOnDocumentLabel(String filePath) {
		logger.info("Starting of clickOnDocumentLabel method");

		this.explicitWait(lblDocument);
		lblDocument.click();
		etInputFile.sendKeys(filePath);
		this.closeOSWindow();

		logger.info("Starting of clickOnDocumentLabel method");
	}

	public void cllickOnImageLabel(String filePath) {
		logger.info("Starting of cllickOnImageLabel method");

		this.explicitWait(lblImage);
		lblImage.click();
		etInputFile.sendKeys(filePath);
		this.closeOSWindow();

		logger.info("Starting of cllickOnImageLabel method");
	}

	public void clickOnWriteSomeThingHereLabel() {
		logger.info("Starting of clickOnWriteSomeThingHereLabel method");

		this.explicitWait(etWriteSomethingHere);
		this.etWriteSomethingHere.click();
		this.etWriteSomethingHere.sendKeys("testing send announcement");

		logger.info("Starting of clickOnWriteSomeThingHereLabel method");
	}

	public void clickOnSendButton() {
		logger.info("Starting of clickOnSendButton method");

		this.explicitWait(btnSend);
		this.btnSend.click();

		logger.info("Starting of clickOnSendButton method");
	}

	// Assertions for Home Page
	public String getDashBoardText() {
		logger.info("Starting of getDashBoardText method");
		logger.info("Ending of getDashBoardText method");
		
		return dashBoard.getText();
	}

	public String getLblChatsText() {
		logger.info("Starting of getLblChatsText method");
		logger.info("Ending of getLblChatsText method");

		return lblChats.getText();
	}

	public String getLblSelectRecipientsText() {
		logger.info("Starting of getLblSelectRecipientsText method");
		logger.info("Ending of getLblSelectRecipientsText method");

		return lblSelectRecipients.getText();
	}
}
