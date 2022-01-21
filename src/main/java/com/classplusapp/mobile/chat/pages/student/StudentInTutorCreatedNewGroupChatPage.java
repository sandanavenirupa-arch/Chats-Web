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

	private By imgShowRootsIcon = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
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
	
	public void clickOnChatsIcon()
	{
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChats).click();
		
		try {
			Thread.sleep(15000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void clickOnNewGroupChatCreatedByTutor(){
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblNewGroupChatName).click();

		logger.info("Ending of clickOnNewGroupChatCreatedByTutor method");
	}
	
	public void clickOnNewGroupChatNameCreatedByTutor()
	{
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
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgshowRootsIcon).click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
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
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.findElement(lblSelectimageFromMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(btnDone).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnFabSend).click();	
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
	
	public void clickOnDocumentFile(){
		logger.info("Starting of clickOnDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();
		  
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnStaggingClassplusAllow).click(); 
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateFromDoc).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateFromDocToChatPage).click();

		logger.info("Ending of clickOnDocumentFile method");
	}

	public void clickOnImageFile(){
		logger.info("Starting of clickOnImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(openImgFile).click();
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateBack).click();

		logger.info("Ending of clickOnImageFile method");
	}

	public void clickOnAudioFile(){
		logger.info("Starting of clickAudioFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewAudioFile).click();

		logger.info("Ending of clickAudioFile method");
	}
	
	
	public void clickOnCancelButton(){
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(btnCancel).click();

		logger.info("Ending of clickOnCancelButton method");
	}
	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(btnBackIcon).click();

		logger.info("Ending of clickAudioFile method");
	}
	public void clickOnTurnOffOrOnReplies()
	{
		logger.info("Starting of clickOnTurnOffOrOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(lblTurnOffOrOnReplies).click();
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(lblTurnOffOrOnReplies).click();
		
		logger.info("Ending of clickOnTurnOffOrOnReplies method");
	}
	public void clickOnMuteOrUnmuteConversation()
	{
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(lblMuteOrUnmuteConversation).click();
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(lblMuteOrUnmuteConversation).click();
		
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	public void clickOnClearConversation()
	{
		logger.info("Starting of clickOnClearConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(lblClearConversation).click();

		logger.info("Ending of clickOnClearConversation method");
	}
	public void clickOnGroupInformation()
	{
		logger.info("Starting of clickOnGroupInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(lblGroupInformation).click();
		driver.findElement(btnBackIcon).click();

		logger.info("Ending of clickOnGroupInformation method");
	}
	
	public void clickOnDeleteGroup()
	{
		logger.info("Starting of clickOnDeleteGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(btnDeleteGroup).click();
		driver.findElement(btnConfirmationDeleteGroup).click();

		logger.info("Ending of clickOnDeleteGroup method");
	}
	
	public void clickOnReportConversation()
	{
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(lblReportConversation).click();
		driver.findElement(chkReport).click();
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
			// TODO Auto-generated catch block
						e.printStackTrace();
		}
		lblAssertChat = lblChats.getText();
	
		System.out.println(lblAssertChat);
		
		logger.info("ending of assertChatsButton method");
		return lblAssertChat;
	}
		
}


/*
 * package com.classplusapp.mobile.chat.pages.student;
 * 
 * import java.time.Duration; import java.util.concurrent.TimeUnit;
 * 
 * import org.apache.log4j.Logger; import org.openqa.selenium.By; import
 * org.openqa.selenium.WebElement; import
 * org.openqa.selenium.interactions.touch.TouchActions;
 * 
 * import io.appium.java_client.AppiumDriver; import
 * io.appium.java_client.MobileElement; import
 * io.appium.java_client.android.AndroidTouchAction; import
 * io.appium.java_client.touch.LongPressOptions; import
 * io.appium.java_client.touch.offset.ElementOption;
 * 
 * public class StudentInTutorCreatedNewGroupChatPage {
 * 
 * 
 * private By chatsIcon =
 * By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
 * 
 * private By moreOptionsIcon = By.id("co.classplus.app.test:id/fabChat");
 * 
 * private By newGroupChat =
 * By.xpath("//android.widget.TextView[@text = 'New group chat']");
 * 
 * private By textMsg =
 * By.xpath("//android.widget.EditText[@text = 'Write something here…']");
 * 
 * private By sendButton =
 * By.id("co.classplus.app.test:id/layoutSendChatMessage");
 * 
 * private By enablePermissionsAcceptButton =
 * By.id("co.classplus.app.test:id/btn_accept");
 * 
 * private By staggingClassplusAllowButton1 =
 * By.id("com.android.permissioncontroller:id/permission_allow_button");
 * 
 * private By fabSendButton = By.id("co.classplus.app.test:id/fabDoneDoodle");
 * 
 * private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");
 * 
 * private By selectDocument = By.id("co.classplus.app.test:id/tv_option_1");
 * 
 * private By showRootsIcon =
 * By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
 * 
 * private By Downloads = By.
 * xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']"
 * );
 * 
 * private By selectTextFile =
 * By.xpath("//android.widget.TextView[@text = 'sample (1).pdf']");
 * 
 * private By doneButton = By.id("co.classplus.app.test:id/action_done");
 * 
 * private By selectImage = By.id("co.classplus.app.test:id/tv_option_2");
 * 
 * private By selectMedia =
 * By.xpath("//android.widget.RelativeLayout[2]/android.view.View");
 * 
 * private By selectimageFromMedia = By.xpath(
 * "//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[1]/android.widget.ImageView[1]"
 * );
 * 
 * private By cancelButton =
 * By.xpath("//android.widget.TextView[@text = 'CANCEL']");
 * 
 * private By audioRecordButton =
 * By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");
 * 
 * private By recordButton =
 * By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");
 * 
 * 
 * private By addParticipant1CheckBox = By.xpath(
 * "//android.widget.LinearLayout[1]/android.widget.LinearLayout/android.widget.CheckBox"
 * );
 * 
 * private By addParticipant2CheckBox = By.xpath(
 * "//android.widget.LinearLayout[2]/android.widget.LinearLayout/android.widget.CheckBox"
 * );
 * 
 * private By addParticipant3CheckBox =
 * By.xpath("//android.widget.LinearLayout[3]//android.widget.CheckBox");
 * 
 * private By nextButton = By.xpath("//android.widget.Button[@text = 'Next']");
 * 
 * private By entergroupName =
 * By.xpath("//android.widget.EditText[@text = 'Enter group name (required)']");
 * 
 * private By createGroup = By.id("co.classplus.app.test:id/btn_done");
 * 
 * private By newGroupChatName =
 * By.xpath("//android.widget.TextView[@text = 'sciencegrp']");
 * 
 * private By newGroupChatNewName =
 * By.xpath("//android.widget.TextView[@text = 'ScienceGrp']");
 * 
 * private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
 * 
 * private By turnOffOrOnReplies =
 * By.id("co.classplus.app.test:id/tv_option_1");
 * 
 * private By muteOrUnmuteConversation =
 * By.id("co.classplus.app.test:id/tv_option_2");
 * 
 * private By clearConversation = By.id("co.classplus.app.test:id/tv_option_3");
 * 
 * private By groupInformation = By.id("co.classplus.app.test:id/tv_option_5");
 * 
 * private By deleteGroup = By.id("co.classplus.app.test:id/tv_option_6");
 * 
 * private By confirmationDeleteGroup =
 * By.id("co.classplus.app.test:id/tv_done");
 * 
 * private By reportConversation =
 * By.id("co.classplus.app.test:id/tv_option_7");
 * 
 * private By reportCheckBox =
 * By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
 * 
 * private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
 * 
 * private By backIcon = By.id("co.classplus.app.test:id/iv_back");
 * 
 * private By okayButton = By.id("co.classplus.app.test:id/tv_done");
 * 
 * public String lblAssertChat;
 * 
 * private AppiumDriver<MobileElement> driver = null;
 * 
 * private static final Logger logger =
 * Logger.getLogger(StudentNewGroupChatPage.class.getName());
 * 
 * public StudentInTutorCreatedNewGroupChatPage(AppiumDriver<MobileElement>
 * driver) {
 * 
 * this.driver = driver;
 * 
 * }
 * 
 * public void clickOnChatsIcon() {
 * logger.info("Starting of clickOnChatsIcon method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(chatsIcon).click();
 * 
 * try { Thread.sleep(15000); } catch (InterruptedException e) { // TODO
 * Auto-generated catch block e.printStackTrace(); }
 * 
 * logger.info("Ending of clickOnChatsIcon method"); }
 * 
 * public void clickOnNewGroupChatCreatedByTutor(){
 * logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(newGroupChatName).click();
 * 
 * logger.info("Ending of clickOnNewGroupChatCreatedByTutor method"); }
 * 
 * public void clickOnNewGroupChatNameCreatedByTutor() {
 * logger.info("Starting of clickOnNewGroupChatNameCreatedByTutor method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(newGroupChatNewName).click();
 * 
 * logger.info("Ending of clickOnNewGroupChatNameCreatedByTutor method"); }
 * 
 * public void clickOnSendTextMessage(String message){
 * logger.info("Starting of clickOnSendTextMessage method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * 
 * driver.findElement(textMsg).sendKeys(message);
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * 
 * driver.findElement(sendButton).click();
 * 
 * logger.info("Ending of clickOnSendTextMessage method");
 * 
 * }
 * 
 * public void clickOnAttachDocumentFile(){
 * logger.info("Starting of clickOnAttachDocumentFile method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(attachFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(selectDocument).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(enablePermissionsAcceptButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(staggingClassplusAllowButton1).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(staggingClassplusAllowButton1).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(showRootsIcon).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); try {
 * Thread.sleep(2000); } catch (InterruptedException e1) { // TODO
 * Auto-generated catch block e1.printStackTrace(); }
 * driver.findElement(Downloads).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(selectTextFile).click(); try { Thread.sleep(1000); } catch
 * (InterruptedException e) { // TODO Auto-generated catch block
 * e.printStackTrace(); }
 * logger.info("Ending of clickOnAttachDocumentFile method"); }
 * 
 * public void clickOnAttachImageFile(){
 * logger.info("Starting of clickOnAttachImageFile method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(attachFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(selectImage).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(selectMedia).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); try {
 * Thread.sleep(5000); } catch (InterruptedException e1) { // TODO
 * Auto-generated catch block e1.printStackTrace(); }
 * driver.findElement(selectimageFromMedia).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(doneButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(fabSendButton).click(); try { Thread.sleep(5000); } catch
 * (InterruptedException e) { // TODO Auto-generated catch block
 * e.printStackTrace(); }
 * logger.info("Ending of clickOnAttachImageFile method"); }
 * 
 * public void clickOnAudioRecordButton(){
 * logger.info("Starting of clickOnAudioRecordButton method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(audioRecordButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(enablePermissionsAcceptButton).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(staggingClassplusAllowButton1).click();
 * 
 * WebElement holdElement= driver.findElement(recordButton); AndroidTouchAction
 * t = new AndroidTouchAction(driver);
 * 
 * t.longPress(LongPressOptions.longPressOptions()
 * .withElement(ElementOption.element(holdElement))
 * .withDuration(Duration.ofMillis(5000))) .release() .perform();
 * 
 * logger.info("Ending of clickOnAudioRecordButton method"); }
 * 
 * public void clickOnCancelButton(){
 * logger.info("Starting of clickOnCancelButton method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * 
 * driver.findElement(attachFile).click();
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * 
 * driver.findElement(cancelButton).click();
 * 
 * logger.info("Ending of clickOnCancelButton method"); } public void
 * clickOnBackIcon() { logger.info("Starting of clickOnBackIcon method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * 
 * driver.findElement(backIcon).click();
 * 
 * logger.info("Ending of clickAudioFile method"); } public void
 * clickOnTurnOffOrOnReplies() {
 * logger.info("Starting of clickOnTurnOffOrOnReplies method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * driver.findElement(turnOffOrOnReplies).click();
 * driver.findElement(threeDotsIcon).click();
 * driver.findElement(turnOffOrOnReplies).click();
 * 
 * logger.info("Ending of clickOnTurnOffOrOnReplies method"); } public void
 * clickOnMuteOrUnmuteConversation() {
 * logger.info("Starting of clickOnMuteOrUnmuteConversation method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * driver.findElement(muteOrUnmuteConversation).click();
 * driver.findElement(threeDotsIcon).click();
 * driver.findElement(muteOrUnmuteConversation).click();
 * 
 * logger.info("Ending of clickOnMuteOrUnmuteConversation method"); } public
 * void clickOnClearConversation() {
 * logger.info("Starting of clickOnClearConversation method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * driver.findElement(clearConversation).click();
 * 
 * logger.info("Ending of clickOnClearConversation method"); } public void
 * clickOnGroupInformation() {
 * logger.info("Starting of clickOnGroupInformation method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * driver.findElement(groupInformation).click();
 * driver.findElement(backIcon).click();
 * 
 * logger.info("Ending of clickOnGroupInformation method"); }
 * 
 * public void clickOnDeleteGroup() {
 * logger.info("Starting of clickOnDeleteGroup method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * driver.findElement(deleteGroup).click();
 * driver.findElement(confirmationDeleteGroup).click();
 * 
 * logger.info("Ending of clickOnDeleteGroup method"); }
 * 
 * public void clickOnReportConversation() {
 * logger.info("Starting of clickOnMoreOptionsIcon method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * driver.findElement(threeDotsIcon).click();
 * driver.findElement(reportConversation).click();
 * driver.findElement(reportCheckBox).click();
 * driver.findElement(reportSubmitButton).click();;
 * 
 * logger.info("Ending of clickOnMoreOptionsIcon method"); }
 * 
 * public void clickOnDeleteConversationStudentEnd(){
 * logger.info("Starting of clickOnDeleteConversationStudentEnd method");
 * 
 * driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
 * 
 * driver.findElement(okayButton).click();
 * 
 * logger.info("Ending of clickOnDeleteConversationStudentEnd method"); }
 * 
 * public String assertChatsButton() {
 * logger.info("Starting of assertChatsButton method");
 * 
 * WebElement lblChats = null; driver.manage().timeouts().implicitlyWait(30,
 * TimeUnit.SECONDS); try { Thread.sleep(3000); lblChats =
 * driver.findElement(By.xpath("//android.widget.TextView[@text = 'Chats']"));
 * 
 * } catch (Exception e) { // TODO Auto-generated catch block
 * e.printStackTrace(); } lblAssertChat = lblChats.getText();
 * 
 * System.out.println(lblAssertChat);
 * 
 * logger.info("ending of assertChatsButton method"); return lblAssertChat; }
 * 
 * }
 */