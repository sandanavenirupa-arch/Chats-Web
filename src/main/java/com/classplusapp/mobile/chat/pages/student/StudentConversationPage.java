package com.classplusapp.mobile.chat.pages.student;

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

public class StudentConversationPage{

	private By lblChats = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By etsearch = By.xpath("//android.widget.TextView[@text = 'Search by name']");

	private By lblSpecificUserProfile = By	.xpath("//android.widget.TextView[@text = 'Gunjan Gupta']");
	
	private By imgDownloadDocFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadImgFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadAudioFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgViewDocFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgViewAudioFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgOpenFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By btnNavigateFromDoc = By.id("com.yozo.vivo.office:id/yozopdf_title_bar_return");

	private By btnNavigateFromDocToChatPage =By.id("com.yozo.vivo.office:id/icon_back_im");
	
	private By btnNavigateBack = By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private By btnEnablePermissionsAccept = By.id("co.classplus.app.test:id/btn_accept");

	private By btnStaggingClassplusAllow = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By lblTextMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By btnSend= By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private By btnFabSend = By.id("co.classplus.app.test:id/fabDoneDoodle");

	private By imgAttachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By lblSelectDocument = By.id("co.classplus.app.test:id/tv_option_1");

	private By imgshowRootsIcon = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By lblDownloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");
		
	private By lblSelectTextFile = By.xpath("//android.widget.TextView[@text = 'sample.pdf']");

	private By btnDone = By.id("co.classplus.app.test:id/action_done");
	
	private By lblSelectImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By lblSelectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By lblSelectimageFromMedia = By.xpath(	"//android.widget.ImageView");

	private By btnCancel = By.xpath("//android.widget.TextView[@text = 'CANCEL']");

	private By btnAudioRecord= By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By btnRecord= By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	 
	private By lblMuteOrUnmuteConversation = By.id("co.classplus.app.test:id/tv_option_2");
	  
	private By lblClearConversation = By.id("co.classplus.app.test:id/tv_option_3");
	  
	private By chkReport = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	  
	private By btnReportSubmit = By.id("co.classplus.app.test:id/btn_submit");
	  
	private By btnBackIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By btnOkay= By.id("co.classplus.app.test:id/tv_done");
	
	private By lblStudentGrp = By.xpath("//android.widget.TextView[@text = 'OrangeGrp']");
	
	private By lblBatchesIcon = By.xpath("//android.widget.TextView[@text = 'Batches']");
	
	private By etsearchInBatches = By.id("co.classplus.app.test:id/search_src_text");
	
	private By lblSpecificBatch = By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");
			
	private By lblAssignment = By.xpath("//android.widget.TextView[@text = 'ASSIGNMENTS']");
	
	private By lblAssignmentCard = By.xpath("//android.widget.TextView[@text = 'Test one']");
	
	private By lblTalkToTutor = By.id("co.classplus.app.test:id/tv_talk");
	
	private By btnNavigateUp = By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	public String lblAssertChat;
	
	private AppiumDriver<MobileElement> driver = null;
	
	public MobileElement scrollToElement = null;

	private static final Logger logger = Logger.getLogger(StudentConversationPage.class.getName());
	
	public StudentConversationPage(AppiumDriver<MobileElement> driver) {
		this.driver = driver;
	}
	
	public void waitForAnElement() {
		logger.info("Starting of waitForAnElement method");

		try {
			Thread.sleep(50000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		logger.info("Ending of waitForAnElement method");
	}
	
	public void clickOnChatsTab(){
		logger.info("Starting of clickOnChatsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChats).click();
		
		try {
			Thread.sleep(10000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		logger.info("Ending of clickOnChatsTab method");
	}

	public void clickOnSpecificTutorMessageCard(){
		logger.info("Starting of clickOnSpecificTutorMessageCard method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblSpecificUserProfile).click();

		logger.info("Ending of clickOnSpecificTutorMessageCard method");
	}
	
	public void clickOnBatchesTab(){
		logger.info("Starting of clickOnBatchesTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblBatchesIcon).click();

		logger.info("Ending of clickOnBatchesTab method");
	}

	public void clickOnSearchForBatch(){
		logger.info("Starting of clickOnSearchForBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(etsearch).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(etsearchInBatches).sendKeys("Rupa Batch");

		logger.info("Ending of clickOnSearchForBatch method");
	}
	
	public void clickOnSpecificBatch(){
		logger.info("Starting of clickOnSpecificBatch method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblSpecificBatch).click();

		logger.info("Ending of clickOnSpecificBatch method");
	}
	
	public void clickOnAssignmentTab(){
		logger.info("Starting of clickOnAssignmentTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblAssignment).click();

		logger.info("Ending of clickOnAssignmentTab method");
	}
	
	public void clickOnAssignment(){
		logger.info("Starting of clickOnAssignment method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(lblAssignmentCard).click();

		logger.info("Ending of clickOnAssignment method");
	}
	
	public void clickOnTalkToTutor(){
		logger.info("Starting of clickOnTalkToTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblTalkToTutor).click();

		logger.info("Ending of clickOnTalkToTutor method");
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
	
	public void clickOnCancelButton(){
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnCancel).click();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	public void clickOnMuteOrUnmuteConversation(){
		  logger.info("Starting of clickOnMuteOrUnmuteConversation method");
		  
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	 
		  driver.findElement(threeDotsIcon).click();
		 
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	  
		  driver.findElement(lblMuteOrUnmuteConversation).click();
		  
		  logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	
	public void clickOnClearConversation(){
		 logger.info("Starting of clickOnClearConversation method");
		 
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	
		  driver.findElement(threeDotsIcon).click();
		  
		  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	  
		  driver.findElement(lblClearConversation).click();
		  
		  logger.info("Ending of clickOnClearConversation method"); 
	}
		 
	public void clickOnReportConversation(){
		 logger.info("Starting of clickOnReportConversation method");
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		
		 driver.findElement(threeDotsIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(lblClearConversation).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		 
		 driver.findElement(chkReport).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		 
		 driver.findElement(btnReportSubmit).click();
		  
		 logger.info("Ending of clickOnReportConversation method"); 
	}
		
	public void clickOnDeleteConfirmationButtom(){
		 logger.info("Starting of clickOnDeleteConfirmationButtom method");
			 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);		
		 driver.findElement(btnOkay).click();
			
		 logger.info("Ending of clickOnDeleteConfirmationButtom method"); 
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
		
	public void clickOnBtnBack(){
		logger.info("Starting of clickOnBtnBack method");
		
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		driver.findElement(btnBackIcon).click();

		logger.info("Ending of clickOnBtnBack method");
		
	}
	
	//student group card
	public void clickOnStudentGroup(){
		logger.info("Starting of clickOnStudentGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblStudentGrp).click();
		
		logger.info("Ending of clickOnStudentGroup method");
	}
	
	public void backToHome() {
		logger.info("Starting of backToHome method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateUp).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIcon).click();
		
		logger.info("Ending of backToHome method");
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
}
