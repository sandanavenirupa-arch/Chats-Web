package com.classplusapp.mobile.chat.pages.tutor;

import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidTouchAction;
import io.appium.java_client.touch.LongPressOptions;

public class MultiBatchAnnouncementPage {
	
	private By chatsIcon = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");

	private By moreOptionsIcon = By.id("co.classplus.app.test:id/fabChat");

	private By multiBatchAnnocument = By.xpath("//android.widget.TextView[@text = 'Multi-Batch Announcement']");

	private By recipentIcon = By.id("co.classplus.app.test:id/iv_add_recipient");

	private By searchByName = By.id("co.classplus.app.test:id/et_search");

	private By specificBatchName = By.xpath("//android.widget.TextView[@text = 'Rupa Batch']");

	private By specificAddBatchName = By.xpath("//android.widget.TextView[@text = 'Organic']");

	private By doneButton = By.id("co.classplus.app.test:id/btn_create_batch_announcement");

	private By addAttachment = By.xpath("//android.widget.TextView[@text = 'Add Attachment']");

	private By selectDocument = By.id("co.classplus.app.test:id/tv_attach_doc");

	private By enablePermissionsAcceptButton = By.id("co.classplus.app.test:id/btn_accept");

	private By staggingClassplusAllowButton1 = By.id("com.android.permissioncontroller:id/permission_allow_button");

	private By selectPdf = By.xpath("//android.widget.TextView[@text = 'a7ed97cc-e8cf-4ea5-af5d-743c3919be39']");

	private By doneButton1 = By.xpath("//android.widget.TextView[@text = 'DONE']");
	
	private By selectImage = By.id("co.classplus.app.test:id/tv_attach_image");

	private By selectMedia = By.xpath("//android.widget.RelativeLayout[2]/android.widget.ImageView");

	private By selectimageFromMedia = By.xpath(
			"//android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.widget.RelativeLayout[1]/androidx.recyclerview.widget.RecyclerView[1]/android.widget.RelativeLayout[2]/android.widget.ImageView[1]");
	
	private By audioRecordButton = By.id("co.classplus.app.test:id/tv_attach_audio");

	private By recordButton = By.xpath("//android.widget.Button[@text = 'TAP AND HOLD TO RECORD']");

	private By textMsg = By.id("co.classplus.app.test:id/et_message");

	private By sendButton = By.xpath("//android.widget.TextView[@text = 'Send']");

	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(MultiBatchAnnouncementPage.class.getName());

	public MultiBatchAnnouncementPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;
	}

	public void clickOnChatsIcon() {
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(chatsIcon).click();

		logger.info("Ending of clickOnChatsIcon method");
	}

	public void clickOnMoreOptionsIcon() {
		logger.info("Starting of clickOnmoreOptionsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(moreOptionsIcon).click();

		logger.info("Ending of clickOnmoreOptionsIcon method");
	}

	public void clickOnmultiBatchAnnocument() {
		logger.info("Starting of clickOnmultiBatchAnnocument method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(multiBatchAnnocument).click();

		logger.info("Ending of clickOnmultiBatchAnnocument method");
	}

	public void clickOnSelectBatches(String batchName) {
		logger.info("Starting of clickOnSelectBatches method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(recipentIcon).click();

		driver.findElement(searchByName).sendKeys(batchName);

		driver.findElement(specificBatchName).click();

		driver.findElement(doneButton).click();

		logger.info("Ending of clickOnSelectBatches method");
	}

	public void clickOnSelectAddBatches(String batchName) {
		logger.info("Starting of clickOnSelectAddBatches method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(recipentIcon).click();

		driver.findElement(searchByName).sendKeys(batchName);

		driver.findElement(specificAddBatchName).click();

		driver.findElement(doneButton).click();

		logger.info("Ending of clickOnSelectAddBatches method");
	}

	public void clickOnAttachDocumentFile() {
		logger.info("Starting of clickOnaddAttachment method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(addAttachment).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectDocument).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(enablePermissionsAcceptButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(staggingClassplusAllowButton1).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

	//	driver.findElement(staggingClassplusAllowButton1).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectPdf).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(doneButton1).click();
		
		logger.info("Ending of clickOnaddAttachment method");
	}
	public void clickOnAttachImageFile() {
		logger.info("Starting of clickOnSelectImage method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(addAttachment).click();

      	driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectImage).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(selectimageFromMedia).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(sendButton).click();

		logger.info("Ending of clickOnSelectImage method");
	}

	public void clickOnAudioRecordButton() {
		logger.info("Starting of clickOnAudioRecordButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(addAttachment).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(audioRecordButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(enablePermissionsAcceptButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(staggingClassplusAllowButton1).click();

		WebElement holdElement = driver.findElement(recordButton)
;
		AndroidTouchAction t = new AndroidTouchAction(driver);

		t.longPress(LongPressOptions.longPressOptions().withElement(ElementOption.element(holdElement))
				.withDuration(Duration.ofMillis(5000))).release().perform();

		logger.info("Ending of clickOnAudioRecordButton method");
	}

	public void clickOnSendTextMsg(String name) {
		logger.info("Starting of clickOntextMsg method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		driver.findElement(textMsg).sendKeys(name);
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.findElement(sendButton).click();

		logger.info("Ending of clickOntextMsg method");
	}
	
}
