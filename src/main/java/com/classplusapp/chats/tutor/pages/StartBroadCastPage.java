package com.classplusapp.chats.tutor.pages;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.touch.TouchActions;

import com.classplusapp.chats.login.pages.TutorLoginPage;
import com.classplusapp.chats.login.pages.VisualComparisionPage;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class StartBroadCastPage {

	private By chatsIcon =  By.xpath("//android.widget.FrameLayout[3]/android.widget.ImageView");
	
	private By moreOptionsIcon =  By.id("co.classplus.app.test:id/fabChat");
	
	private By startBroadCast = By.xpath("");

	private By selectRecepient = By.xpath("");

	private By NextButton = By.xpath("");
	
	private By textMsg = By.xpath("");
	
	private By sendButton = By.id("");
	
	private By attachFile = By.id("");
	
	private By selectDocument = By.id("");
	
	private By textFile = By.xpath("");
	
	private By selectTextFile = By.xpath("");
	
	private By doneButton = By.xpath("");
	
	private By selectImage = By.id("");
	
	private By selectMedia = By.xpath("");
	
	private By selectimageFromMedia = By.xpath("");
	
	private By cancelButton = By.xpath("");
	
	private By audioRecordButton = By.xpath("");
	
	private By recordButton = By.xpath("");

	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StartBroadCastPage.class.getName());
	
	public StartBroadCastPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
		
	}
	
	public void clickOnChatsIcon()
	{
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chatsIcon).click();
		
		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnMoreOptionsIcon()
	{
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(moreOptionsIcon).click();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}
	
	public void clickOnStartBroadCast()
	{
		logger.info("Starting of clickOnStartBroadCast method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(startBroadCast).click();
		
		logger.info("Ending of clickOnStartBroadCast method");
	}
	
	public void selectRecepients()
	{
		logger.info("Starting of selectRecepients method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(selectRecepient).click();
		driver.findElement(NextButton).click();
		
		logger.info("Ending of selectRecepients method");
	}
	
	public void selectRecepient()
	{
		logger.info("Starting of selectRecepient method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(selectRecepient).click();
		driver.findElement(NextButton).click();
		
		logger.info("Ending of selectRecepient method");
	}
	
	public void clickOnSendBroadCatTextMessage()
	{
		logger.info("Starting of clickOnSendBroadCatTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(selectRecepient).click();
		driver.findElement(NextButton).click();
		
		logger.info("Ending of clickOnSendBroadCatTextMessage method");
	}
	

	public void clickOnAttachBroadCastDocumentFile()
	{
		logger.info("Starting of clickOnAttachBroadCastDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();
		driver.findElement(selectDocument).click();
		driver.findElement(textFile).click();
		driver.findElement(selectTextFile).click();
		driver.findElement(doneButton).click();
		
		logger.info("Ending of clickOnAttachBroadCastDocumentFile method");
	}
	
	public void clickOnBroadCastAttachImageFile()
	{
		logger.info("Starting of clickOnBroadCastAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();
		driver.findElement(selectImage).click();
		driver.findElement(selectMedia).click();
		driver.findElement(selectimageFromMedia).click();
		driver.findElement(doneButton).click();
		driver.findElement(fabSendButton).click();
		
		logger.info("Ending of clickOnBroadCastAttachImageFile method");
	}
	
	public void clickOnBroadCastCancelButton()
	{
		logger.info("Starting of clickOnBroadCastCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();
		driver.findElement(cancelButton).click();
		
		logger.info("Ending of clickOnBroadCastCancelButton method");
	}
	
	public void clickOnBroadCastAudioRecordButton()
	{
		logger.info("Starting of clickOnBroadCastAudioRecordButton method");

		/*driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(audioRecordButton).click();
		driver.findElement(enablePermissionsAcceptButton).click();
		driver.findElement(staggingClassplusAllowButton1).click();
		
		TouchActions action =new TouchActions(driver);
		MobileElement ele = driver.findElement(recordButton);
		action.longPress(ele);
		action.perform();
		action.release();*/
		
		logger.info("Ending of clickOnBroadCastAudioRecordButton method");
	}
	
}
