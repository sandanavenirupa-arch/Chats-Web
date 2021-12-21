package com.classplusapp.mobile.chat.pages.login;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class ChatsLogoutPage {

	private By menuBar = By.xpath("//android.widget.ImageButton[@content-desc = 'open']");

	private By settingsButton = By.xpath("//android.widget.TextView[@text = 'Settings']");

	private By signOutButton = By.xpath("//android.widget.TextView[@text = 'Sign Out']");

	private By cancelButton = By.id("co.classplus.app.test:id/b_option_left");

	private By signOut = By.xpath("//android.widget.Button[@text = 'SIGN OUT']");

	private By element = By.xpath("//android.widget.ScrollView)");

	public MobileElement settingsEle = null;

	private AppiumDriver<MobileElement> driver = null;

	private VisualComparisionPage visualComparision = null;

	private static final Logger logger = Logger.getLogger(ChatsLogoutPage.class.getName());

	public ChatsLogoutPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;

		visualComparision = new VisualComparisionPage(driver);
	}

	public void clickOnMenuBar(Enum<?> SCREEN_ID, String pDeviceName) {

		logger.info("Starting of clickOnMenuBar method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.findElement(menuBar).click();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);

		logger.info("Ending of clickOnMenuBar method");

	}

	public void clickOnSettingsButton(Enum<?> SCREEN_ID, String pDeviceName) throws InterruptedException {

		logger.info("Starting of clickOnSettingsButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(settingsButton).click();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);

		logger.info("Ending of clickOnSettingsButton method");

	}

	public void clickOnSignOutButton(Enum<?> SCREEN_ID, String pDeviceName) {

		logger.info("Starting of clickOnSignOutButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(signOutButton).click();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		visualComparision.takeScreenShot(SCREEN_ID, pDeviceName);

		logger.info("Ending of clickOnSignOutButton method");

	}

	public void clickOnCancelButton() {

		logger.info("Starting of clickOnCancelButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(cancelButton).click();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

		logger.info("Ending of clickOnCancelButton method");

	}

	public void clickOnSignOutButton() {

		logger.info("Starting of clickOnSignOutButton method");

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(signOutButton).click();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(signOut).click();

		logger.info("Ending of signOut method");

	}
}
