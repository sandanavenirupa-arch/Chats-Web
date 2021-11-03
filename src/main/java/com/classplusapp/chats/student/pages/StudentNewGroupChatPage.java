package com.classplusapp.chats.student.pages;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class StudentNewGroupChatPage {

	
	private By chatsIcon =  By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By moreOptionsIcon =  By.id("co.classplus.app.test:id/fabChat");
	
	private By newGroupChat =  By.xpath("//android.widget.TextView[@text = 'New group chat']");
	
	private By addParticipant1CheckBox =  By.xpath("//android.widget.LinearLayout[1]/android.widget.LinearLayout/android.widget.CheckBox");

	private By addParticipant2CheckBox = By.xpath("//android.widget.LinearLayout[2]/android.widget.LinearLayout/android.widget.CheckBox");

	private By addParticipant3CheckBox = By.xpath("//android.widget.LinearLayout[3]//android.widget.CheckBox");
	
	private By nextButton =  By.xpath("//android.widget.Button[@text = 'Next']");
	
	private By entergroupName =  By.xpath("//android.widget.EditText[@text = 'Enter group name (required)']");
	
	private By createGroup =  By.id("co.classplus.app.test:id/btn_done");
	
	private By threeDotsIcon = By.id("co.classplus.app.test:id/imageViewInfo");
	
	private By turnOffOrOnReplies =  By.id("co.classplus.app.test:id/tv_option_1");
	
	private By muteOrUnmuteConversation =  By.id("co.classplus.app.test:id/tv_option_2");
	
	private By clearConversation =  By.id("co.classplus.app.test:id/tv_option_3");
	
	private By groupInformation =  By.id("co.classplus.app.test:id/tv_option_5");
	
	private By deleteGroup =  By.id("co.classplus.app.test:id/tv_option_6");
	
	private By confirmationDeleteGroup =  By.id("co.classplus.app.test:id/tv_done");
	
	private By reportConversation =  By.id("co.classplus.app.test:id/tv_option_7");
	
	private By reportCheckBox = By.xpath("//android.view.ViewGroup[1]/android.widget.CheckBox");
	
	private By reportSubmitButton = By.id("co.classplus.app.test:id/btn_submit");
	
	private By backIcon =  By.xpath("//android.widget.ImageButton[@content-desc = 'Navigate up']");
	
	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(StudentNewGroupChatPage.class.getName());
	
	public StudentNewGroupChatPage(AppiumDriver<MobileElement> driver) {
		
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
	
	public void clickOnAddParticipantCheckBox()
	{
		logger.info("Starting of clickOnaddParticipantCheckBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(addParticipant1CheckBox).click();
		driver.findElement(addParticipant2CheckBox).click();
		driver.findElement(addParticipant3CheckBox).click();
		
		logger.info("Ending of clickOnaddParticipantCheckBox method");
	}
	
	public void clickOnNextButton()
	{
		logger.info("Starting of clickOnNextButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(nextButton).click();

		logger.info("Ending of clickOnNextButton method");
	}
	
	public void clickOnEnterGroupName()
	{
		logger.info("Starting of clickOnGroupName method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(entergroupName).sendKeys("abcdef");

		logger.info("Ending of clickOnGroupName method");
	}
	
	public void clickOnCreateGroup()
	{
		logger.info("Starting of clickOnCreateGroup method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(createGroup).click();

		logger.info("Ending of clickOnCreateGroup method");
	}
	
	public void clickOnTurnOffOrOnReplies()
	{
		logger.info("Starting of clickOnTurnOffOrOnReplies method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(turnOffOrOnReplies).click();
		driver.findElement(threeDotsIcon).click();
		driver.findElement(turnOffOrOnReplies).click();
		
		logger.info("Ending of clickOnTurnOffOrOnReplies method");
	}
	public void clickOnMuteOrUnmuteConversation()
	{
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(threeDotsIcon).click();
		driver.findElement(muteOrUnmuteConversation).click();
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
		driver.findElement(backIcon).click();

		logger.info("Ending of clickOnGroupInformation method");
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
}
