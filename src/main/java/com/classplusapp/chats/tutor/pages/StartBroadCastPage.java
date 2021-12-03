package com.classplusapp.chats.tutor.pages;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class StartBroadCastPage {

	private By chatsIcon = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By moreOptionsIcon = By.id("co.classplus.app.test:id/fabChat");

	private By startBroadCast = By.xpath("//android.widget.TextView[@text = 'Start a BroadCast']");

	private By filtersIcon = By.xpath("//android.widget.TextView[@text = 'FILTERS']");

	private By selectStudent = By.xpath(
			"//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[1]/android.widget.CheckBox");

	private By applyButton = By.xpath("//android.widget.Button[@text = 'APPLY']");

	private By searchByName = By.id("co.classplus.app.test:id/et_search");

	private By Specificuser = By.xpath("//android.widget.EditText");

	 private By specificUserProfile = By.xpath("//android.widget.TextView[@text = 'Mallesh']");
	 
	 private By specificUserProfile2 = By.xpath("//android.widget.TextView[@text = 'Roopa']");

	 private By addRecipient = By.id("co.classplus.app.test:id/iv_add_recipient");

	private By nextButton = By.xpath("//android.widget.Button[@text = 'Next']");

	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");

	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");

	private By staggingClassplusAllowButton1 = By.id("com.android.permissioncontroller:id/permission_allow_button");
	
	private By selectTextFile = By.xpath("//android.widget.TextView[@text = 'a7ed97cc-e8cf-4ea5-af5d-743c3919be39']");

	private By doneButton = By.xpath("//android.widget.TextView[@text = 'DONE']");

	private By sendTextMessage = By.id("co.classplus.app.test:id/editTextChatWindow");

	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StartBroadCastPage.class.getName());

	public StartBroadCastPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;

	}

	public void clickOnChatsIcon() {
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(chatsIcon).click();

		logger.info("Ending of clickOnChatsIcon method");
	}

	public void clickOnMoreOptionsIcon() {
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(moreOptionsIcon).click();

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}

	public void clickOnStartBroadCast() {
		logger.info("Starting of clickOnStartBroadCast method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(startBroadCast).click();

		logger.info("Ending of clickOnStartBroadCast method");
	}

	public void clickOnFiltersIcon() {
		logger.info("Starting of selectFiltersIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(filtersIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(applyButton).click();
		
		logger.info("Ending of selectFiltersIcon method");
	}

	public void clickOnSelectRecipients() {
		logger.info("Starting of clickOnSelectStudent method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchByName).sendKeys("roopa");
		
		driver.findElement(specificUserProfile2).click();
		
		driver.findElement(searchByName).clear();
		
		driver.findElement(nextButton).click();

		logger.info("Ending of clickOnSelectStudent method");
	}
	
	public void clickOnAddRecipients(){
		
		logger.info("Starting of clickOnAddRecipients method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(addRecipient).click();
	
		driver.findElement(searchByName).sendKeys("mallesh");
		
		driver.findElement(specificUserProfile).click();
		
		driver.findElement(searchByName).clear();
		
		driver.findElement(nextButton).click();

		logger.info("Ending of clickOnAddRecipients method");
		
	}

	public void clickOnAttachFile() {
		logger.info("Starting of clickOnAttachFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(selectDocument).click();
		
		driver.findElement(enablePermissionsAcceptButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(staggingClassplusAllowButton1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectTextFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(doneButton).click();

		logger.info("Ending of clickOnAttachFile method");
	}

	public void setTextMessage(String message) {
		logger.info("Starting of setSendTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(sendTextMessage).sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(sendButton).click();

		logger.info("Ending of setSendTextMessage method");

	}
}