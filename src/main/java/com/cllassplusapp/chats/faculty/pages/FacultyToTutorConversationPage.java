package com.cllassplusapp.chats.faculty.pages;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;

import com.classplusapp.chats.student.pages.StudentToTutorConversationPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class FacultyToTutorConversationPage {
	
	private By chatsIcon =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By specificUserProfile = By.xpath("//android.widget.TextView[@text = 'CLP MASTER 1993']");
	
	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");
	
	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(FacultyToTutorConversationPage.class.getName());
	
	public FacultyToTutorConversationPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
		
	}
	
	public void clickOnChatsIcon()
	{
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chatsIcon).click();

		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnSpecificUser()
	{
		logger.info("Starting of clickOnStartConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(specificUserProfile).click();
		
		logger.info("Ending of clickOnStartConversation method");
	}

	public void clickOnSendTextMessage() {
		
		logger.info("Starting of clickOnSendTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(textMsg).sendKeys("Hello Harish");
		driver.findElement(sendButton).click();
		
		logger.info("Ending of clickOnSendTextMessage method");
		
	}
	
}
