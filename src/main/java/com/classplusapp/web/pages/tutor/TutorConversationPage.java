package com.classplusapp.web.pages.tutor;

import java.awt.Robot;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.classplusapp.web.pages.BaseClassplusAutomationPage;

public class TutorConversationPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//li[text()='Start a conversation']")
	private WebElement lblStartConversation;

	@FindBy(xpath = "//div[text()='Rupa'] ")  //div[@class='List_senderName__UvVhm']/div
	private WebElement lblSenderName;
	
	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div")  
	private List<WebElement> lblListOfSenderNames;
	
	
	@FindBy(xpath = "//div[@class='Header_nameContainer__3MWIq']")//div[text()='Rupa']
	private WebElement lblHeaderName;
	
	public TutorConversationPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of StartBroadCastPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of StartBroadCastPage method");
	}
	
	private static final Logger logger = Logger.getLogger(TutorConversationPage.class.getName());

	public void clickOnStartConversation() {
		logger.info("Starting of clickOnStartConversation method");

		this.clickOnWebElement(lblStartConversation);

		logger.info("Starting of clickOnStartConversation method");
	}
	
	public void clickOnRecipients(String userName) {
		logger.info("Starting of clickOnRecipients method");
		
		this.pickFromWebElemetList(lblListOfSenderNames,userName);
		this.lblSenderName.click();
		
		logger.info("Starting of clickOnRecipients method");
	}
	
	public boolean getLblStartConversationTxt() {
		logger.info("Starting of getLblStartConversationTxt method");
		logger.info("Starting of getLblStartConversationTxt method");
		
		return lblStartConversation.isDisplayed();
	}
	
	public boolean getLblSenderNameTxt() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Starting of getLblSenderNameTxt method");
		
		this.explicitWait(lblHeaderName);
		return lblHeaderName.isDisplayed();
	}

}
