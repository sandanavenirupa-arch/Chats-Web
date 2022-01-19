package com.classplusapp.mobile.chat.pages.negative.scenarios;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;


public class ChatsPage {

	private By chatsIcon = By.xpath("//android.widget.FrameLayout[2]/android.widget.ImageView");
	
	private By searchEditBox1 = By.id("co.classplus.app.test:id/llHeader");

	private By searchElement = By.xpath("//android.widget.EditText");

	//String ballEmoji = "\u26BD",lblAssertClpStagingEnv 

	private AppiumDriver<MobileElement> driver = null;

	private static final Logger logger = Logger.getLogger(ChatsPage.class.getName());

	public ChatsPage(AppiumDriver<MobileElement> driver) {
		
		this.driver = driver;
	}

	public void clickOnChatsIcon(){
		logger.info("Starting of clickOnChatsIcon method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(chatsIcon).click();

		logger.info("Ending of clickOnChatsIcon method");
	}
	
	public void searchElementWithBlankSpace(){
		logger.info("Starting of searchElementWithBlankSpace method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBox1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchElement).sendKeys("       ");
		
		logger.info("Ending of searchElementWithBlankSpace method");
	}
	
	public void searchElementWithInvalidText(){
		logger.info("Starting of searchElementWithInvalidText method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBox1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchElement).sendKeys("hsgdhabsdhba");
	
		logger.info("Ending of searchElementWithInvalidText method");
	}
	
	public void searchElementWithInvalidNumber(){
		logger.info("Starting of searchElementWithInvalidNumber method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBox1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchElement).sendKeys("134567788747");
		

		logger.info("Ending of searchElementWithInvalidNumber method");
	}
	
	public void searchElementWithEmoji(){
		logger.info("Starting of searchElementWithEmoji method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBox1).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		//driver.findElement(searchElement).sendKeys(ballEmoji);
		
		logger.info("Ending of searchElementWithInvalidText method");
	}
	
	/*public void messageBoxWithBlankSpaces(){
		logger.info("Starting of messageBoxWithBlankSpaces method");

	
		logger.info("Ending of messageBoxWithBlankSpaces method");
	}
	
	public void attachFileWithOutDocument(){
		logger.info("Starting of attachFileWithOutDocument method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(selectDocument).click();


		logger.info("Ending of attachFileWithOutDocument method");
	}
	
	public void attachFileWithOutImage(){
		logger.info("Starting of attachFileWithOutImage method");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(attachFile).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(selectImage).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(selectMedia).click();

		logger.info("Ending of attachFileWithOutImage method");
	}
	
	public void attachFileWithOutAudio(){
		logger.info("Starting of attachFileWithOutAudio method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(audioRecordButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(enablePermissionsAcceptButton).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(whileUsingThisApp).click();

		logger.info("Ending of attachFileWithOutAudio method");
	}
	
	public void textLengthOfMessageBox(){
		logger.info("Starting of textLengthOfMessageBox method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBox).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBoxwithText).sendKeys("asdfghjkkfgh");

		logger.info("Ending of textLengthOfMessageBox method");
	}
	
	public void messageBoxWithOutInternetConnectivity(){
		logger.info("Starting of messageBoxWithOutInternetConnectivity method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBox).click();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(searchEditBoxwithText).sendKeys("asdfghjkkfgh");

		logger.info("Ending of messageBoxWithOutInternetConnectivity method");
	}
	
	*/
	
}
