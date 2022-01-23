package com.classplusapp.mobile.chat.pages.login;

import java.util.Random;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;

public class BaseAutomationPage {

	protected AppiumDriver<MobileElement> driver = null;

	static final Logger logger = Logger.getLogger(BaseAutomationPage.class);

	public BaseAutomationPage(AppiumDriver<MobileElement> driver) {

		this.driver = driver;
		
	}

	public String getUniqueMail(String value) {

		logger.info("Starting of getUniqueMail method");
		logger.info("Ending of getUniqueMail method");

		Random rand = new Random();
		// Generate random integers in range 0 to 99
		int rand_int1 = rand.nextInt(100);
		return value + rand_int1 + "@gmail.com";
	}

	public String getUniqueNumber(String value) {

		logger.info("Starting of getUniqueNumber method");
		logger.info("Ending of getUniqueNumber method");

		Random rand = new Random();
		// Generate random integers in range 0 to 9
		int rand_int1 = rand.nextInt(10);

		return value + rand_int1;
	}

}
