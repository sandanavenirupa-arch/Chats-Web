package com.classplusapp.mobile.chat.tests.login;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.classplusapp.mobile.chat.pages.login.ChatsLogoutPage;


public class ChatsLogoutTest extends BaseMobileAutomationTest {

	private ChatsLogoutPage chatsLogoutPage = null;

	public static final Logger logger = Logger.getLogger(ChatsLogoutTest.class.getName());

	@BeforeClass
	@Parameters({ "deviceName", "udid", "platformName", "platformVersion" })
	public void initClass(String deviceName, String udid, String platformName, String platformVersion)
			throws Exception {

		logger.info("Starting of initClass method in ChatsLogoutTest");

		this.chatsLogoutPage = new ChatsLogoutPage(this.getMobileDriver(udid));

		logger.info("Ending of initClass method in ChatsLogoutTest");

	}

	@Parameters({ "deviceName", "udid" })
	@Test(priority = 1, description = "Menu Bar")
	public void clickOnMenuBar(String deviceName, String udid) {

		logger.info("Starting of clickOnMenuBar method");

		chatsLogoutPage.clickOnMenuBar(SCREEN_ID.MENU_BAR, deviceName);

		logger.info("Ending of clickOnMenuBar method");

	}

	@Parameters({ "password", "deviceName", "udid" })
	@Test(priority = 2, description = "Settings Page")
	public void settingsPage(String deviceName, String udid) throws InterruptedException {

		logger.info("Starting of settingsPage method");

		chatsLogoutPage.clickOnSettingsButton(SCREEN_ID.SETTINGS_PAGE, deviceName);

		logger.info("Ending of settingsPage method");
	}

	@Test(priority = 3, description = "Click On SignOut Button")
	public void clickOnSignOutButton(String deviceName, String udid) {

		logger.info("Starting of clickOnSignOutButton method");

		chatsLogoutPage.clickOnSignOutButton(SCREEN_ID.SIGNOUT_POPUP, deviceName);

		String actualTitle = "Sign out from Clasplus ?";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("signout.popup"));

		logger.info("Ending of clickOnSignOutButton method");
	}

	@Test(priority = 4, description = "Sign Out")
	public void signOut() {

		logger.info("Starting of signOut method");

		chatsLogoutPage.clickOnCancelButton();

		chatsLogoutPage.clickOnSignOutButton();

		String actualTitle = "Signing out...";
		Assert.assertEquals(actualTitle, expectedAssertionsProp.getProperty("signout.text"));

		logger.info("Ending of signOut method");
	}
}
