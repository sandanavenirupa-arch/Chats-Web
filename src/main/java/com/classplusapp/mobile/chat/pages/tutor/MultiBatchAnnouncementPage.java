package com.classplusapp.mobile.chat.pages.tutor;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.time.Duration;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;

public class MultiBatchAnnouncementPage {
	
	private By lblChat = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By btnMoreOptionsFAB = By.id("co.classplus.app.test:id/fabChat");

	private By lblMultiBatchAnnocument = By.xpath("//android.widget.TextView[@text = 'Multi-Batch Announcement']");

	private By imgAddRecipent = By.id("co.classplus.app.test:id/iv_add_recipient");

	private By lblSearchByName = By.id("co.classplus.app.test:id/et_search");

	private By lblSpecificBatchName = By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");

	private By lblSpecificAddBatchName = By.xpath("//android.widget.TextView[@text = 'Organic']");

	private By btnDoneInMediaPage = By.id("co.classplus.app.test:id/action_done");

	private By imgAttachFile = By.xpath("//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/android.widget.ScrollView[1]/android.widget.RelativeLayout[1]/android.widget.LinearLayout[2]/android.widget.ImageView[1]");
	
	private By lblDocument = By.xpath("//android.widget.TextView[@text = 'Document']");

	private By lblTxtFile = By.xpath("//android.widget.TextView[@text = 'soc2_csa_ccm_report (1).pdf']");

	private By btnEnablePermissionsAccept = By.id("co.classplus.app.test:id/btn_accept");
	
	private By btnWhileUsingThisApp = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");

	private By btnStaggingClassplusAllow = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By btnDone= By.xpath("//android.widget.Button");
	
	private By lblImage = By.xpath("//android.widget.TextView[@text = 'Image']");

	private By lblSelectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By lblSelectImageFromMedia = By.xpath("//android.widget.RelativeLayout[4]/android.widget.ImageView");

	private By lblVoiceMemo = By.id("co.classplus.app.test:id/tv_attach_audio");

	private By btnTapAndHoldToRecord = By.id("co.classplus.app.test:id/btnStartStopRecording");

	private By edtTxtMsg = By.id("co.classplus.app.test:id/et_message");

	private By btnSend = By.id("co.classplus.app.test:id/option_1");

	private AppiumDriver<MobileElement> driver = null;

	private String lblAssertChat,lblAssertMoreOptionsFAB,lblAssertMultiBatchAnnouncement,lblAssertMakeAnnouncement,lblAssertSelectBatches;

	private static final Logger logger = Logger.getLogger(MultiBatchAnnouncementPage.class.getName());

	public MultiBatchAnnouncementPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;
	}

	public void clickOnChatsIcon() {
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChat).click();

		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnMoreOptionsFAB() {
		logger.info("Starting of clickOnMoreOptionsFAB method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnMoreOptionsFAB).click();

		logger.info("Ending of clickOnMoreOptionsFAB method");
		
	}
	public void clickOnMultiBatchAnnocument() {
		logger.info("Starting of clickOnMultiBatchAnnocument method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblMultiBatchAnnocument).click();

		logger.info("Ending of clickOnMultiBatchAnnocument method");
	}

	public void clickOnSelectBatches(String batchName,String batchName1) {
		logger.info("Starting of clickOnSelectBatches method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAddRecipent).click();
		
		try {
			Thread.sleep(5000);
			driver.findElement(lblSearchByName).sendKeys(batchName);

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSpecificBatchName).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).clear();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).sendKeys(batchName1);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSpecificAddBatchName).click();

		logger.info("Ending of clickOnSelectBatches method");
	}
	
	public void clickOnDoneButton() {
		logger.info("Starting of clickOnDoneButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnDone).click();

		logger.info("Ending of clickOnDoneButton method");
	}

	public void clickOnAttachDocumentFile(){
		logger.info("Starting of clickOnAttachDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
			driver.findElement(imgAttachFile).click();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblTxtFile).click();

		logger.info("Ending of clickOnAttachDocumentFile method");
	}

	public void clickOnAttachImageFile(){
		logger.info("Starting of clickOnAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblImage).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnWhileUsingThisApp).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.findElement(lblSelectImageFromMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(btnDoneInMediaPage).click();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnAttachImageFile method");
	}

	public void clickOnAudioRecordButton(){
		logger.info("Starting of clickOnAudioRecordButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(imgAttachFile).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblVoiceMemo).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnWhileUsingThisApp).click();

		WebElement holdElement= driver.findElement(btnTapAndHoldToRecord);
		AndroidTouchAction t = new AndroidTouchAction(driver);   

		  t.longPress(LongPressOptions.longPressOptions()
		  .withElement(ElementOption.element(holdElement))
		  .withDuration(Duration.ofMillis(5000)))
		  .release()
		  .perform();
		  
		logger.info("Ending of clickOnAudioRecordButton method");
	}

	public void clickOnSendTextMsg(String name) {
		logger.info("Starting of clickOntextMsg method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtTxtMsg).sendKeys(name);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnSend).click();

		logger.info("Ending of clickOntextMsg method");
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
	
	public String assertMoreOptionsFAB() {
		logger.info("Starting of assertMoreOptionsFAB method");
		
		WebElement lblMoreOptionFAB =  driver.findElement(By.xpath("//android.widget.LinearLayout[7]//android.widget.TextView[2]"));

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertMoreOptionsFAB = lblMoreOptionFAB.getText();
	
		System.out.println(lblAssertMoreOptionsFAB);
		
		logger.info("ending of assertMoreOptionsFAB method");
		return lblAssertMoreOptionsFAB;
	}
	
	public String assertMultiBatchAnnouncement() {
		logger.info("Starting of assertMultiBatchAnnouncement method");

		WebElement lblMultiBatchAnnouncement=  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Multi-Batch Announcement']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertMultiBatchAnnouncement = lblMultiBatchAnnouncement.getText();
		
		System.out.println(lblAssertMultiBatchAnnouncement);
		
		logger.info("ending of assertMultiBatchAnnouncement method");
		return lblAssertMultiBatchAnnouncement;
	}
	
	public String assertMakeAnnouncement() {
		logger.info("Starting of assertMakeAnnouncement method");

		WebElement lblMakeAnnouncement =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Make Announcement']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertMakeAnnouncement = lblMakeAnnouncement.getText();
		
		System.out.println(lblAssertMakeAnnouncement);
		
		logger.info("ending of assertMakeAnnouncement method");
		return lblAssertMakeAnnouncement;
	}
	
	public String assertSelectBatches() {
		logger.info("Starting of assertSelectBatches method");

		WebElement lblSelectBatches =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Select Batches']"));
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		lblAssertSelectBatches= lblSelectBatches.getText();
		
		System.out.println(lblAssertMakeAnnouncement);
		
		logger.info("ending of assertSelectBatches method");
		return lblAssertSelectBatches;
	}
	
	//Negative scenario  for SelectBatchesWithEmptySpace
	public void clickOnSearchElementInSelectBatches(String batchName) {
		logger.info("Starting of clickOnSelectBatches method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAddRecipent).click();
			
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchByName).sendKeys(batchName);

			logger.info("Ending of clickOnSelectBatches method");
	}
	
	//Negative scenarios for sending announcement with empty message	
	public void makeAnnouncementWithEmptyMessage(String name) {
		logger.info("Starting of clickOntextMsg method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(edtTxtMsg).sendKeys(name);

		logger.info("Ending of clickOntextMsg method");
	}
	
	//Negative scenarios for send button 
		public void clickOnSendButton() {
			logger.info("Starting of clickOntextMsg method");

			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			driver.findElement(btnSend).click();

			logger.info("Ending of clickOntextMsg method");
		}	
}
