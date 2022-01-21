package com.classplusapp.mobile.chat.pages.faculty;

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

public class FacultyInNewGroupPage {

	
	private By chatsIcon =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By moreOptionsIcon = By.id("co.classplus.app.test:id/fabChat");
	
	private By newGroupChat =  By.xpath("//android.widget.TextView[@text = 'New group chat']");
	
	private By searchStudent = By.id("co.classplus.app.test:id/et_search");
	
	private By addParticipantCheckBox =  By.xpath("//android.widget.TextView[@text = 'Raghuna']");
	
	private By addParticipantCheckBox1 =  By.xpath("//android.widget.TextView[@text = 'Kiran']");
	
	private By nextButton =  By.xpath("//android.widget.Button[@text = 'Next']");
	
	private By entergroupName =  By.xpath("//android.widget.EditText[@text = 'Enter group name (required)']");
	
	private By createGroup =  By.id("co.classplus.app.test:id/btn_done");
	
	private By groupChatName = By.xpath("//android.widget.TextView[@text = 'facultyGrp']");
	
	private By newGroupChatName = By.xpath("//android.widget.TextView[@text = 'FacultyGrp']");
	
	private By textMsg = By.xpath("//android.widget.EditText[@text = 'Write something here…']");

	private By sendButton = By.id("co.classplus.app.test:id/layoutSendChatMessage");

	private By attachFile = By.id("co.classplus.app.test:id/layoutAttachment");
	
	private By cancelButton = By.xpath("//android.widget.TextView[@text = 'CANCEL']");

	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");	
	
	private By turnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	
	private By muteOrUnmuteConversation =  By.id("co.classplus.app.test:id/tv_option_2");
	
	private By clearConversation =  By.id("co.classplus.app.test:id/tv_option_3");
	
	private By groupInformation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By editButton = By.id("co.classplus.app.test:id/tv_edit");
	
	private By enterGroupName = By.id("co.classplus.app.test:id/et_grp_name");
	
	private By saveButton = By.id("co.classplus.app.test:id/tv_edit");
	
	private By deleteGroup =  By.id("co.classplus.app.test:id/tv_option_6");
	
	private By confirmationDeleteGroup =  By.id("co.classplus.app.test:id/tv_done");
	
	private By reportConversation =  By.id("co.classplus.app.test:id/tv_option_7");
	
	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	
	private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
	
	private By backIcon =  By.id("co.classplus.app.test:id/iv_back");
	
	private By backIconInGroup =By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private By okayButton = By.id("co.classplus.app.test:id/tv_done");
	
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
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(FacultyInNewGroupPage.class.getName());
	
	public FacultyInNewGroupPage(AppiumDriver<MobileElement> driver) {
		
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
	
	public void clickOnNewGroupChat()
	{
		logger.info("Starting of clickOnNewGroupChat method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(newGroupChat).click();

		logger.info("Ending of clickOnNewGroupChat method");
	}
	
	public void clickOnAddParticipantCheckBox(String studentName1,String studentName2)
	{
		logger.info("Starting of clickOnaddParticipantCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).sendKeys(studentName1);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(addParticipantCheckBox).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).clear();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).sendKeys(studentName2);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(addParticipantCheckBox1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(searchStudent).clear();
		
		logger.info("Ending of clickOnaddParticipantCheckBox method");
	}
	
	public void clickOnNextButton()
	{
		logger.info("Starting of clickOnNextButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(nextButton).click();

		logger.info("Ending of clickOnNextButton method");
	}
	
	public void clickOnEnterGroupName(String newGroupName)
	{
		logger.info("Starting of clickOnGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(entergroupName).sendKeys(newGroupName);

		logger.info("Ending of clickOnGroupName method");
	}
	
	public void clickOnCreateGroup()
	{
		logger.info("Starting of clickOnCreateGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(createGroup).click();

		logger.info("Ending of clickOnCreateGroup method");
	}
	
	public void clickOnSendTextMessage(String message){
		logger.info("Starting of clickOnSendTextMessage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(textMsg).sendKeys(message);

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(sendButton).click();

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
	
	public void clickOnNewGroupChatCreatedByFaculty(){
		logger.info("Starting of clickOnNewGroupChatCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(groupChatName).click();

		logger.info("Ending of clickOnNewGroupChatCreatedByTutor method");
	}
	
	public void clickOnEditedNewGroupChatCreatedByFaculty()
	{
		logger.info("Starting of clickOnNewGroupChatNameCreatedByTutor method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(newGroupChatName).click();

		logger.info("Ending of clickOnNewGroupChatNameCreatedByTutor method");
	}
	
	public void clickOnCancelButton(){
		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(cancelButton).click();

		logger.info("Ending of clickOnCancelButton method");
	}
	
	
	public void clickOnBackIcon() {
		logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(backIcon).click();

		logger.info("Ending of clickAudioFile method");
	}
	
	public void clickOnBackIconInGroup() {
		
	logger.info("Starting of clickOnBackIcon method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(backIconInGroup).click();

		logger.info("Ending of clickAudioFile method");
	}
	public void clickOnTurnOffOnReplies(){ 
		 logger.info("Starting of clickOnTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(threeDotsIcon).click();
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		 driver.findElement(turnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnTurnOffOnReplies method");	
	}
	
	public void clickOnIndividualTurnOffOnReplies()
	{
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");
			
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 
		 driver.findElement(addParticipantCheckBox).click();
		
		 driver.findElement(turnOffOrOnReplies).click();
			
		 logger.info("Starting of clickOnIndividualTurnOffOnReplies method");	
	}

	public void clickOnMuteOrUnmuteConversation()
	{ 
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	
		driver.findElement(threeDotsIcon).click();
	
		driver.findElement(muteOrUnmuteConversation).click();
	
		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}
	public void clickOnClearConversation()
	{
		logger.info("Starting of clickOnClearConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(clearConversation).click();

		logger.info("Ending of clickOnClearConversation method");
	}
	public void clickOnGroupInformation()
	{
		logger.info("Starting of clickOnGroupInformation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(groupInformation).click();

		logger.info("Ending of clickOnGroupInformation method");
	}
	
	public void clickOnEditGroupName(String newGroupName)
	{
		
		logger.info("Starting of clickOnEditGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(editButton).click();
		driver.findElement(enterGroupName).sendKeys(newGroupName);
		driver.findElement(saveButton).click();
		
		logger.info("Ending of clickOnEditGroupName method");
		
	}
	
	public void clickOnSearchParticipant(String searchParticipant)
	{
		logger.info("Starting of clickOnSearchParticipant method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(searchStudent).sendKeys(searchParticipant);
				
		logger.info("Ending of clickOnSearchParticipant method");
	}
	public void clickOnDeleteGroup()
	{
		logger.info("Starting of clickOnDeleteGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(deleteGroup).click();
		driver.findElement(confirmationDeleteGroup).click();

		logger.info("Ending of clickOnDeleteGroup method");
	}
	
	public void clickOnReportConversation()
	{
		logger.info("Starting of clickOnMoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(reportConversation).click();
		driver.findElement(reportCheckBox).click();
		driver.findElement(reportSubmitButton).click();;

		logger.info("Ending of clickOnMoreOptionsIcon method");
	}

	public void clickOnDeleteConversation() {
		
		 logger.info("Starting of clickOnDeleteConversationStudentEnd method");
		 
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			
		 driver.findElement(okayButton).click();
			
		 logger.info("Ending of clickOnDeleteConversationStudentEnd method"); 
		
	}
	
}
