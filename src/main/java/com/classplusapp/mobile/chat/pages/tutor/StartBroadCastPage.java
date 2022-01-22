package com.classplusapp.mobile.chat.pages.tutor;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.offset.ElementOption;

public class StartBroadCastPage {
	
	private By lblchats = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By btnMoreOptions = By.id("co.classplus.app.test:id/fabChat");

	private By lblStartBroadCast = By.xpath("//android.widget.TextView[@text = 'Start a BroadCast']");

	private By lblFilters = By.xpath("//android.widget.TextView[@text = 'FILTERS']");

	private By btnApply = By.xpath("//android.widget.Button[@text = 'APPLY']");

	private By lblSearchByName = By.id("co.classplus.app.test:id/et_search");

	private By lblSpecificUserProfile = By.xpath("//android.widget.TextView[@text = 'Mallesh']");
	 
	private By lblSpecificUserProfile2 = By.xpath("//android.widget.TextView[@text = 'Roopa']");
	
	private By lblSpecificUserProfileFaculty1 = By.xpath("//android.widget.TextView[@text = 'Raghuna']");
	 
	private By lblSpecificUserProfile2Faculty2 = By.xpath("//android.widget.TextView[@text = 'Kiran']");

	private By lblAddRecipient = By.id("co.classplus.app.test:id/iv_add_recipient");

	private By btnNext = By.xpath("//android.widget.Button[@text = 'Next']");

	private By imgAttachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By lblSelectDocument = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By lblShowRootsIcon = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By lblDownloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");
	
	private By lblSelectTextFile = By.xpath("//android.widget.TextView[@text = 'soc2_csa_ccm_report (1).pdf']");
	
	private By btnEnablePermissionsAccept = By.id("co.classplus.app.test:id/btn_accept");

	private By btnStaggingClassplusAllow = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By btnwhileUsingThisApp = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");

	private By edtsendTextMessage = By.id("co.classplus.app.test:id/editTextChatWindow");

	private By btnSend = By.id("co.classplus.app.test:id/layoutSendChatMessage");
	
	private By lblSelectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By lblSelectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By lblSelectimageFromMedia = By.xpath(	"//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[1]/android.widget.ImageView[1]");

	private By btnAudioRecord = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By btnRecord = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private String lblAssertChat,lblAssertStartBroadCast,lblAssertSelectRecepient,lblAssertStartBroadCastTitle,lblAssertHomeTitle;
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StartBroadCastPage.class.getName());

	public StartBroadCastPage(AppiumDriver<MobileElement> driver) {
		this.driver = driver;
	}

	public void clickOnChatsTab() {
		logger.info("Starting of clickOnChatsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblchats).click();

		logger.info("Ending of clickOnChatsIcon method");
	}

	public void clickOnMoreOptionsFAB() {
		logger.info("Starting of clickOnMoreOptionsFAB method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnMoreOptions).click();

		logger.info("Ending of clickOnMoreOptionsFAB method");
	}

	public void clickOnStartBroadCast() {
		logger.info("Starting of clickOnStartBroadCast method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStartBroadCast).click();

		logger.info("Ending of clickOnStartBroadCast method");
	}

	public void clickOnImgFilters() {
		logger.info("Starting of clickOnImgFilters method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblFilters).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnApply).click();
		
		logger.info("Ending of clickOnImgFilters method");
	}

	public void clickOnSelectRecipients() {
		logger.info("Starting of clickOnSelectRecipients method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).sendKeys("roopa");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSpecificUserProfile2).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).clear();

		logger.info("Ending of clickOnSelectRecipients method");
	}

	public void clickOnBtnNext() {
		logger.info("Starting of clickOnBtnNext method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 try {
			Thread.sleep(3000);
			driver.findElement(btnNext).click();

		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		
		logger.info("Ending of clickOnBtnNext method");
	}
	
	public void clickOnAddRecipients(){
		logger.info("Starting of clickOnAddRecipients method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblAddRecipient).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).sendKeys("mallesh");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSpecificUserProfile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).clear();

		logger.info("Ending of clickOnAddRecipients method");
	}

	public void clickOnSelectRecipientsFacultyEnd() {
		logger.info("Starting of clickOnSelectRecipientsFacultyEnd method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).sendKeys("Kiran");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSpecificUserProfile2Faculty2).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).clear();

		logger.info("Ending of clickOnSelectRecipientsFacultyEnd method");
	}
	
	public void clickOnAddRecipientsFacultyEnd(){
		logger.info("Starting of clickOnAddRecipientsFacultyEnd method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblAddRecipient).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).sendKeys("Raghuna");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSpecificUserProfileFaculty1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).clear();
		
		logger.info("Ending of clickOnAddRecipientsFacultyEnd method");
	}
	
	public void clickOnAttachDocumentFile(){
		logger.info("Starting of clickOnAttachDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblShowRootsIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblDownloads).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectTextFile).click();
	
		logger.info("Ending of clickOnAttachDocumentFile method");
	}

	public void clickOnAttachImageFile(){
		logger.info("Starting of clickOnAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectImage).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnwhileUsingThisApp).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectImage).click();
		
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblSelectMedia).click();

		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblSelectimageFromMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(btnSend).click();
		
		logger.info("Ending of clickOnAttachImageFile method");
	}

	public void clickOnAudioRecordButton(){
		logger.info("Starting of clickOnAudioRecordButton method");
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnAudioRecord).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnwhileUsingThisApp).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnAudioRecord).click();
		
		WebElement holdElement= driver.findElement(btnRecord);
		AndroidTouchAction t = new AndroidTouchAction(driver);   

		  t.longPress(LongPressOptions.longPressOptions()
		  .withElement(ElementOption.element(holdElement))
		  .withDuration(Duration.ofMillis(5000)))
		  .release()
		  .perform();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(btnSend).click();
		  
		logger.info("Ending of clickOnAudioRecordButton method");
	}

	public void setTextMessage(String message) {
		logger.info("Starting of setTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtsendTextMessage).sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnSend).click();

		logger.info("Ending of setTextMessage method");
	}
	
	public String assertChatsButton() {
		logger.info("Starting of assertChatsButton method");
		
		WebElement lblChats = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			 lblChats =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Chats']"));

		} catch (Exception e) {
			// TODO Auto-generated catch block
						e.printStackTrace();
		}
		lblAssertChat = lblChats.getText();
	
		System.out.println(lblAssertChat);
		
		logger.info("ending of assertChatsButton method");
		return lblAssertChat;
	}
	
	public String assertStartBroadCast() {
		logger.info("Starting of assertStartBroadCast method");

		WebElement lblStartBroadCast=  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Start a BroadCast']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertStartBroadCast = lblStartBroadCast.getText();
		
		System.out.println(lblAssertStartBroadCast);
		
		logger.info("ending of assertStartBroadCast method");
		return lblAssertStartBroadCast;
	}
	
	public String assertSelectRecepient() {
		logger.info("Starting of assertSelectRecepient method");

		WebElement lblSelectRecepientTitle=  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Select Recipients']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertSelectRecepient= lblSelectRecepientTitle.getText();
		
		System.out.println(lblAssertSelectRecepient);
		
		logger.info("ending of assertSelectRecepient method");
		return lblAssertSelectRecepient;
	}
	
	public String assertStartBroadCastTitle() {
		logger.info("Starting of assertStartBroadCastTitle method");

		WebElement lblStartBroadCastTitle = null;
		
		try {
			Thread.sleep(3000);
			lblStartBroadCastTitle=  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Start a broadcast']"));
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertStartBroadCastTitle = lblStartBroadCastTitle.getText();
		
		System.out.println(lblAssertStartBroadCastTitle);
		
		logger.info("ending of assertStartBroadCastTitle method");
		return lblAssertStartBroadCastTitle;
	}
	
	public String assertHomeTitle() {
		logger.info("Starting of assertHomeTitle method");

		WebElement lblHomeTitle=  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Classplus']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertHomeTitle = lblHomeTitle.getText();
		
		System.out.println(lblAssertHomeTitle);
		
		logger.info("ending of assertHomeTitle method");
		return lblAssertHomeTitle;
	}
	
	//Negative scenario  for SelectRecepient Page
	public void clickOnSearchElementInSelectRecepients(String searchQuery) {
		logger.info("Starting of clickOnSearchElementInSelectRecepients method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).sendKeys(searchQuery);
			
		logger.info("Ending of clickOnSearchElementInSelectRecepients method");
	}
			
	//Negative scenarios clearQueryButton in SearchElement at SelectRecepient Page
	public void clickOnClearQuery() {
		logger.info("Starting of clickOntextMsg method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).clear();
		
		logger.info("Ending of clickOntextMsg method");		
	}	
}


