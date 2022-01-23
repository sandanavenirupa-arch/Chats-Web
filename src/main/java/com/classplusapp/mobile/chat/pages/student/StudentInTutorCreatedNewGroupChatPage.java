package com.classplusapp.mobile.chat.pages.student;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.touch.TouchActions;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.touch.offset.ElementOption;

public class StudentInTutorCreatedNewGroupChatPage {

	
	private By lblChats =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By lblTextMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By btnSend = By.id("co.classplus.app.test:id/layoutSendChatMessage");
	
	private By btnEnablePermissionsAccept = By.id("co.classplus.app.test:id/btn_accept");
	
	private By btnStaggingClassplusAllow = By.id("com.android.permissioncontroller:id/permission_allow_button");
	
	private By imgshowRootsIcon = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By btnFabSend = By.id("co.classplus.app.test:id/fabDoneDoodle");

	private By imgAttachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By lblSelectDocument = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By lblDownloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");

	private By btnDone = By.id("co.classplus.app.test:id/action_done");

	private By lblSelectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By lblSelectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By lblSelectimageFromMedia = By.xpath(	"//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[1]/android.widget.ImageView[1]");

	private By btnCancel= By.xpath("//android.widget.TextView[@text = 'CANCEL']");
	
	private By lblSelectTextFile = By.xpath("//android.widget.TextView[@text = 'sample.pdf']");

	private By btnAudioRecord = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By btnRecord = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By imgDownloadDocFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadImgFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgOpenFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By openImgFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgDownloadAudioFile = By.id("co.classplus.app.test:id/imageView_download_left");

	private By imgViewDocFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgViewAudioFile = By.id("co.classplus.app.test:id/imageView_message_left");

	private By btnNavigateFromDoc = By.xpath("//android.widget.ImageButton");
	
	private By btnNavigateFromDocToChatPage =By.id("com.yozo.vivo.office:id/icon_back_im");
	
	private By btnNavigateBack = By.xpath("//android.view.ViewGroup/android.widget.ImageButton");
	
	private By lblNewGroupChatName = By.xpath("//android.widget.TextView[@text = 'sciencegrp']");
	
	private By lblNewGroupChatNewName = By.xpath("//android.widget.TextView[@text = 'ScienceGrp']");
	
	private By mnuVerticalIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	
	private By lblTurnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	
	private By lblMuteOrUnmuteConversation =  By.id("co.classplus.app.test:id/tv_option_2");
	
	private By lblClearConversation =  By.id("co.classplus.app.test:id/tv_option_3");
	
	private By lblGroupInformation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By btnDeleteGroup =  By.id("co.classplus.app.test:id/tv_option_6");
	
	private By btnConfirmationDeleteGroup =  By.id("co.classplus.app.test:id/tv_done");
	
	private By lblReportConversation =  By.id("co.classplus.app.test:id/tv_option_7");
	
	private By chkReport = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	
	private By btnReportSubmit = By.id("co.classplus.app.test:id/btn_submit");
	
	private By btnBackIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By btnOkay = By.id("co.classplus.app.test:id/tv_done");
	
	public String lblAssertChat;
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StudentNewGroupChatPage.class.getName());
	
	public StudentInTutorCreatedNewGroupChatPage(AppiumDriver<MobileElement> driver) {
		this.driver = driver;
	}
	
	public void clickOnChatsTab(){
		logger.info("Starting of clickOnChatsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChats).click();
		
		try {
			Thread.sleep(15000);
		} catch (InterruptedException e) {
			logger.error(e.getMessage());
		}

		logger.info("Ending of clickOnChatsTab method");
	}
	
	public void clickOnNewGroupChatCreatedByTutor(){
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblNewGroupChatName).click();

		logger.info("Ending of clickOnNewGroupChatCreatedByTutor method");
	}
	
	public void clickOnNewGroupChatNameCreatedByTutor(){
		logger.info("Starting of clickOnNewGroupChatNameCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblNewGroupChatNewName).click();

		logger.info("Ending of clickOnNewGroupChatNameCreatedByTutor method");
	}
	
	public void clickOnSendTextMessage(String message){
		logger.info("Starting of clickOnSendTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblTextMsg).sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnSend).click();

		logger.info("Ending of clickOnSendTextMessage method");
	}
	
	public void clickOnAttachDocumentFile(){
		logger.info("Starting of clickOnAttachDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();
		  
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click();
		
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgshowRootsIcon).click();
		
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(lblDownloads).click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectTextFile).click();
		
		logger.info("Ending of clickOnAttachDocumentFile method");
	}

	public void clickOnAttachImageFile(){
		logger.info("Starting of clickOnAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectImage).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblSelectimageFromMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(btnDone).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnFabSend).click();	
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		logger.info("Ending of clickOnAttachImageFile method");		
	}

	public void clickOnAudioRecordButton(){
		logger.info("Starting of clickOnAudioRecordButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnAudioRecord).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click();

		WebElement holdElement= driver.findElement(btnRecord);
		AndroidTouchAction t = new AndroidTouchAction(driver);   

		  t.longPress(LongPressOptions.longPressOptions()
		  .withElement(ElementOption.element(holdElement))
		  .withDuration(Duration.ofMillis(5000)))
		  .release()
		  .perform();
		  
		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	public void clickOnViewDocumentFile(){
		logger.info("Starting of clickOnViewDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();
		  
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click(); 
		
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateFromDoc).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateFromDocToChatPage).click();

		logger.info("Ending of clickOnViewDocumentFile method");
	}

	public void clickOnViewImageFile(){
		logger.info("Starting of clickOnViewImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgOpenFile).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateBack).click();

		logger.info("Ending of clickOnViewImageFile method");
	}

	public void clickOnViewAudioFile(){
		logger.info("Starting of clickOnViewAudioFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewAudioFile).click();

		logger.info("Ending of clickOnViewAudioFile method");
	}
	
	public void clickOnCancelButton(){
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnCancel).click();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	public void clickOnBtnBack() {
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIcon).click();

		logger.info("Ending of clickAudioFile method");
	}
	
	public void clickOnTurnOffOrOnReplies(){
		logger.info("Starting of clickOnTurnOffOrOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblTurnOffOrOnReplies).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblTurnOffOrOnReplies).click();
		
		logger.info("Ending of clickOnTurnOffOrOnReplies method");
	}
	
	public void clickOnMuteOrUnmuteConversation(){
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblMuteOrUnmuteConversation).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblMuteOrUnmuteConversation).click();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	public void clickOnClearConversation(){
		logger.info("Starting of clickOnClearConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblClearConversation).click();

		logger.info("Ending of clickOnClearConversation method");
	}
	
	public void clickOnGroupInformation(){
		logger.info("Starting of clickOnGroupInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblGroupInformation).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIcon).click();

		logger.info("Ending of clickOnGroupInformation method");
	}
	
	public void clickOnDeleteGroup(){
		logger.info("Starting of clickOnDeleteGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnDeleteGroup).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnConfirmationDeleteGroup).click();

		logger.info("Ending of clickOnDeleteGroup method");
	}
	
	public void clickOnReportConversation(){
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblReportConversation).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chkReport).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnReportSubmit).click();;

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}
	
	public void clickOnDeleteConversationStudentEnd(){
		 logger.info("Starting of clickOnDeleteConversationStudentEnd method");
			 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(btnOkay).click();
			
		 logger.info("Ending of clickOnDeleteConversationStudentEnd method"); 
	}
	
	public String assertChatsButton() {
		logger.info("Starting of assertChatsButton method");
		
		WebElement lblChats = null;
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			 lblChats =  driver.findElement(By.xpath("//android.widget.TextView[@text = 'Chats']"));

		} catch (Exception e) {

		}
		lblAssertChat = lblChats.getText();
	
		System.out.println(lblAssertChat);
		
		logger.info("ending of assertChatsButton method");
		return lblAssertChat;
	}
}

