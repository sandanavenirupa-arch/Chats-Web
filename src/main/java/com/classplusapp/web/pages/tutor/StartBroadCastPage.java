package com.classplusapp.web.pages.tutor;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;

import org.apache.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;

public class StartBroadCastPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//li[text()='Start a broadcast']")
	private WebElement lblStartBroadCast;

	@FindBy(xpath = "//img[@src='/newApp/static/media/filter.979b8d83.svg']")
	private WebElement imgFilters;

	@FindBy(xpath = "//span[text()='Filters']")
	private WebElement lblFilters;

	@FindBy(xpath = "//div[contains(@class, 'FilterRecipient_ModalBody')]/div/*/input[@placeholder='Search by name or number']")
	private WebElement etSearchBarInFilters;

	@FindBy(xpath = "//span[contains(text(), 'Filter recipients by')]/ancestor::div/div/*/*/following-sibling::div/*/*/following-sibling::div/*/*/div/input")
	private WebElement lblAddParticipant1;

	@FindBy(xpath = "//div[text()='Broadcast Message']")
	private WebElement lblBroadCastMessage;

	@FindBy(xpath = "//div[text()='View more']")
	private WebElement lblViewMore;

	@FindBy(xpath = "//lable[text()='Students']/parent::div/child::input")
	private WebElement chkStudentRecipient;

	@FindBy(xpath = "//lable[text()='Faculty']/parent::div/child::input")
	private WebElement chkFacultyRecipient;

	@FindBy(xpath = "//lable[text()='Parents']/parent::div/child::input")
	private WebElement chkParentRecipient;

	@FindBy(xpath = "//button[text()='Apply Filters']")
	private WebElement btnApplyFilters;

	@FindBy(xpath = "//span[text()='Select']")
	private WebElement lblSelect;

	@FindBy(xpath = "//img[@class='input_left__2FOuN input_attachmentImg__3M88i']")
	private WebElement imgAttachment;

	@FindBy(xpath = "//input[@type='file']")
	private WebElement inputFile;

	@FindBy(xpath = "//li[text()=' Documents']")
	private WebElement lblDocument;

	@FindBy(xpath = "//li[text()=' Documents']")
	private WebElement lblImage;

	@FindBy(xpath = "//textarea[@placeholder='Write something here …']")
	private WebElement txtWriteSomethingHere;

	@FindBy(xpath = "//img[@class='input_right__2Z46_']")
	private WebElement btnSend;

	@FindBy(xpath = "//div[text()='Message broadcasted succesfully']")
	private WebElement lblBroadCastMessageSent;

	private static final Logger logger = Logger.getLogger(StartBroadCastPage.class.getName());
	Robot robot = null;

	public StartBroadCastPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StartBroadCastPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StartBroadCastPage method");
	}

	public void clickOnStartBroadCast() {
		logger.info("Starting of clickOnStartBroadCast method");

		this.explicitWait(lblStartBroadCast);
		this.clickOnWebElement(lblStartBroadCast);

		logger.info("Starting of clickOnStartBroadCast method");
	}

	public void clickOnFilters() {
		logger.info("Starting of clickOnFilters method");

		try {
			this.explicitWait(imgFilters);
			this.imgFilters.click();
			Thread.sleep(3000);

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

	public void clickOnFacultyRecipient() {
		logger.info("Starting of clickOnFacultyRecipient method");

		this.explicitWait(chkFacultyRecipient);
		this.clickOnWebElement(chkFacultyRecipient);

		logger.info("Starting of clickOnFacultyRecipient method");
	}

	public void clickOnParentRecipient() {
		logger.info("Starting of clickOnParentRecipient method");

		this.explicitWait(chkParentRecipient);
		this.clickOnWebElement(chkParentRecipient);

		logger.info("Starting of clickOnParentRecipient method");
	}

	public void clickOnViewMore() {
		logger.info("Starting of clickOnViewMore method");

		this.explicitWait(lblViewMore);
		this.clickOnWebElement(lblViewMore);

		logger.info("Starting of clickOnViewMore method");
	}

	public void clickOnSearchRecipients(String batchName) throws InterruptedException {
		logger.info("Starting of clickOnSearchRecipients method");

		this.explicitWait(etSearchBarInFilters);
		this.etSearchBarInFilters.click();
		this.etSearchBarInFilters.clear();
		try {

			robot = new Robot();
			StringSelection stringSelection = new StringSelection(batchName);
			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
			clipboard.setContents(stringSelection, null);
			this.etSearchBarInFilters.sendKeys(Keys.ENTER);
			this.etSearchBarInFilters.sendKeys(Keys.CONTROL + "v");
			Thread.sleep(500);
			this.etSearchBarInFilters.sendKeys(Keys.ENTER);
			this.explicitWait(lblAddParticipant1);
			this.clickOnWebElement(lblAddParticipant1);
		} catch (Exception e) {

		}

		logger.info("Starting of clickOnSearchRecipients method");
	}

	public void clickOnApplyFiltersButton() {
		logger.info("Starting of clickOnApplyFilters method");

		this.explicitWait(btnApplyFilters);
		this.clickOnWebElement(btnApplyFilters);

		logger.info("Starting of clickOnApplyFilters method");
	}

	public void clickOnSelectLabel() {
		logger.info("Starting of clickOnSelectLabel method");

		this.explicitWait(lblSelect);
		this.clickOnWebElement(lblSelect);

		logger.info("Starting of clickOnSelectLabel method");
	}

	public String getLblBroadCastMessageText() {
		logger.info("Starting of getLblBroadCastMessageText method");
		logger.info("Ending of getLblBroadCastMessageText method");

		return lblBroadCastMessage.getText();
	}

	public String getLblSendBroadCastMessageSentText() {
		logger.info("Starting of getLblSendBroadCastMessageSent method");
		logger.info("Ending of getLblSendBroadCastMessageSent method");

		System.out.println(lblBroadCastMessageSent.getText());

		return lblBroadCastMessageSent.getText();
	}

	public String getLblFiltersText() {
		logger.info("Starting of getLblFiltersText method");
		logger.info("Ending of getLblFiltersText method");

		return lblFilters.getText();
	}
}
