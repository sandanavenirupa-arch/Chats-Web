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

public class NewGroupChatPage {
	
	private By lblChats =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By btnMoreOptions = By.id("co.classplus.app.test:id/fabChat");
	
	private By lblNewGroupChat =  By.xpath("//android.widget.TextView[@text = 'New group chat']");
	
	private By lblFilters = By.xpath("//android.widget.TextView[@text = 'FILTERS']");

	private By lblSelectRecipient = By.xpath("//android.widget.LinearLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.LinearLayout[1]/android.widget.CheckBox");;

	private By btnApply = By.xpath("//android.widget.Button[@text = 'APPLY']");
	
	private By lblSearchStudent = By.id("co.classplus.app.test:id/et_search");
	
	private By chkAddParticipant =  By	.xpath("//android.widget.TextView[@text = 'Roopa']");
	
	private By chkAddParticipantParent =  By	.xpath("//android.widget.TextView[@text = 'Shivam Parent']");
	
	private By btnNext =  By.xpath("//android.widget.Button[@text = 'Next']");
	
	private By lblEntergroupName =  By.xpath("//android.widget.EditText[@text = 'Enter group name (required)']");
	
	private By lblCreateGroup =  By.id("co.classplus.app.test:id/btn_done");
	
	private By lblNewGroupChatName = By.xpath("//android.widget.TextView[@text = 'sciencegrp']");
	
	private By lblTextMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By btnSend = By.id("co.classplus.app.test:id/layoutSendChatMessage");
	
	private By btnEnablePermissionsAccept = By.id("co.classplus.app.test:id/btn_accept");

	private By btnWhileUsingThisApp = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");

	private By btnfabDoneDoddle = By.id("co.classplus.app.test:id/fabDoneDoodle");

	private By imgAttachFile = By.id("co.classplus.app.test:id/layoutAttachment");

	private By lblDocument = By.id("co.classplus.app.test:id/tv_option_1");
	
	private By imgshowRoots = By.xpath("//android.widget.ImageButton[@content-desc = 'Show roots']");
	
	private By lblDownloads = By.xpath("//android.widget.LinearLayout/android.widget.LinearLayout/android.widget.TextView[@text = 'Downloads']");
	
	private By lblTxtFile = By.xpath("//android.widget.TextView[@text = 'soc2_csa_ccm_report (1).pdf']");

	private By lblImage = By.id("co.classplus.app.test:id/tv_option_2");

	private By imgSelectimageFromMedia = By.xpath("//android.widget.RelativeLayout[4]/android.widget.ImageView");

	private By imgaudioRecord = By.xpath("//android.widget.LinearLayout[2]/android.widget.ImageView");

	private By btnrecord = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");

	private By lblSelectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.view.View");

	private By lbldone = By.xpath("//android.widget.TextView[@text = 'DONE']");
	
	private By btnCancel= By.xpath("//android.widget.TextView[@text = 'CANCEL']");

	private By mnuVerticalIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	
	private By imgDownloadDocFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadImgFile = By.id("co.classplus.app.test:id/imageView_download_left");
	
	private By imgDownloadAudioFile = By.id("co.classplus.app.test:id/imageView_download_left");

	private By imgViewDocFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgViewImgFile = By.id("co.classplus.app.test:id/imageView_message_left");
	
	private By imgViewAudioFile = By.id("co.classplus.app.test:id/imageView_message_left");

	private By btnClose = By.id("com.search.music.mp3.musicplayer:id/play_close");
	
	private By btnNavigateFromDoc = By.xpath("//android.widget.ImageButton");
	
	private By btnNavigateBack = By.xpath("//android.view.ViewGroup/android.widget.ImageButton");

	private By lblTurnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	
	private By lblMuteOrUnmuteConversation =  By.id("co.classplus.app.test:id/tv_option_2");
	
	private By lblClearConversation =  By.id("co.classplus.app.test:id/tv_option_3");
	
	private By lblGroupInformation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By btnEdit = By.id("co.classplus.app.test:id/tv_edit");
	
	private By lblenterGroupName = By.id("co.classplus.app.test:id/et_grp_name");
	
	private By btnSave = By.id("co.classplus.app.test:id/tv_edit");
	
	private By btnDeleteGroup =  By.id("co.classplus.app.test:id/tv_option_6");
	
	private By btnconfirmationDeleteGroup =  By.id("co.classplus.app.test:id/tv_done");
	
	private By lblReportConversation =  By.id("co.classplus.app.test:id/tv_option_7");
	
	private By chkReport = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	
	private By btnReportSubmit = By.id("co.classplus.app.test:id/btn_submit");
	
	private By btnBackIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By btnbackIconInGroup =By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private AppiumDriver<MobileElement> driver = null;
	
	public String lblAssertChat;

	private By btnBackIconInGroup;

	private static final Logger logger = Logger.getLogger(NewGroupChatPage.class.getName());
	
	public NewGroupChatPage(AppiumDriver<MobileElement> driver) {
		this.driver = driver;
	}
	
	public void clickOnChatsTab(){
		logger.info("Starting of clickOnChatsTab method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblChats).click();

		logger.info("Ending of clickOnChatsTab method");
	}
	
	public void clickOnMoreOptionsFAB(){
		logger.info("Starting of clickOnMoreOptionsFAB method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnMoreOptions).click();

		logger.info("Ending of clickOnMoreOptionsFAB method");
	}
	
	public void clickOnNewGroupChat(){
		logger.info("Starting of clickOnNewGroupChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblNewGroupChat).click();

		logger.info("Ending of clickOnNewGroupChat method");
	}
	
	public void clickOnFiltersIcon(){
		logger.info("Starting of clickOnFiltersIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblFilters).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectRecipient).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnApply).click();

		logger.info("Ending of clickOnFiltersIcon method");
	}
	
	public void clickOnAddParticipantCheckBox(String studentName){
		logger.info("Starting of clickOnAddParticipantCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchStudent).sendKeys(studentName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chkAddParticipant).click();
		
		logger.info("Ending of clickOnAddParticipantCheckBox method");
	}
	

	public void clickOnAddParticipantParentCheckBox(String studentName){
		logger.info("Starting of clickOnAddParticipantParentCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchStudent).sendKeys(studentName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chkAddParticipantParent).click();
		
		logger.info("Ending of clickOnAddParticipantParentCheckBox method");
	}
	
	public void clickOnNextButton(){
		logger.info("Starting of clickOnNextButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNext).click();

		logger.info("Ending of clickOnNextButton method");
	}
	
	public void clickOnEnterGroupName(String newGroupName){
		logger.info("Starting of clickOnEnterGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblEntergroupName).sendKeys(newGroupName);

		logger.info("Ending of clickOnEnterGroupName method");
	}
	
	public void clickOnCreateGroup(){
		logger.info("Starting of clickOnCreateGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblCreateGroup).click();

		logger.info("Ending of clickOnCreateGroup method");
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
		driver.findElement(btnEnablePermissionsAccept).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnWhileUsingThisApp).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgshowRoots).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			driver.findElement(lblDownloads).click();
		} catch (Exception e) {
			logger.error(e.getMessage());
		}

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblTxtFile).click();

		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		
		logger.info("Ending of clickOnAttachDocumentFile method");
	}

	public void clickOnAttachImageFile(){
		logger.info("Starting of clickOnAttachImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgAttachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblImage).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSelectMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(3000);
			driver.findElement(imgSelectimageFromMedia).click();

		} catch (Exception e) {
			logger.error(e.getMessage());
		}
	
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); 
		driver.findElement(lbldone).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnfabDoneDoddle).click();
		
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
		driver.findElement(imgaudioRecord).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEnablePermissionsAccept).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnWhileUsingThisApp).click();

		WebElement holdElement= driver.findElement(btnrecord);
		AndroidTouchAction t = new AndroidTouchAction(driver);   

		  t.longPress(LongPressOptions.longPressOptions()
		  .withElement(ElementOption.element(holdElement))
		  .withDuration(Duration.ofMillis(5000)))
		  .release()
		  .perform();
		  
		logger.info("Ending of clickOnAudioRecordButton method");
	}
	
	public void clickOnViewDocumentFile() {
		logger.info("Starting of clickOnViewDocumentFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewDocFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateFromDoc).click();
		
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}

		logger.info("Ending of clickOnViewDocumentFile method");
	}

	public void clickOnViewImageFile() {
		logger.info("Starting of clickOnViewImageFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewImgFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnNavigateBack).click();
		
		logger.info("Ending of clickOnViewImageFile method");
	}

	public void clickOnViewAudioFile() {
		logger.info("Starting of clickOnViewAudioFile method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgDownloadAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(imgViewAudioFile).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnClose).click();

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
	
	public void clickOnNewGroupChatCreatedByTutor(){
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblNewGroupChatName).click();

		logger.info("Ending of clickOnNewGroupChatCreatedByTutor method");
	}
	
	public void clickOnBtnBack() {
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIcon).click();

		logger.info("Ending of clickAudioFile method");
	}
	
	public void clickOnBtnBackInGroupInfo() {
	logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnBackIconInGroup).click();

		logger.info("Ending of clickAudioFile method");
	}
	
	public void clickOnTurnOffOnReplies(){ 
		 logger.info("Starting of clickOnTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(mnuVerticalIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(lblTurnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnTurnOffOnReplies method");	
	}
	
	public void clickOnIndividualTurnOffOnReplies(){
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(chkAddParticipant).click();
		
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(lblTurnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");	
	}

	public void clickOnMuteOrUnmuteConversation(){ 
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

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
		driver.findElement(lblClearConversation).click();

		logger.info("Ending of clickOnClearConversation method");
	}
	
	public void clickOnGroupInformation(){
		logger.info("Starting of clickOnGroupInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		driver.findElement(lblGroupInformation).click();

		logger.info("Ending of clickOnGroupInformation method");
	}
	
	public void clickOnEditGroupName(String newGroupName){	
		logger.info("Starting of clickOnEditGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnEdit).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblenterGroupName).sendKeys(newGroupName);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnSave).click();
		
		logger.info("Ending of clickOnEditGroupName method");	
	}
	
	public void clickOnSearchParticipant(String searchParticipant){
		logger.info("Starting of clickOnSearchParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(lblSearchStudent).sendKeys(searchParticipant);
				
		logger.info("Ending of clickOnSearchParticipant method");
	}
	
	public void clickOnDeleteGroup(){
		logger.info("Starting of clickOnDeleteGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(mnuVerticalIcon).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnDeleteGroup).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(btnconfirmationDeleteGroup).click();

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
