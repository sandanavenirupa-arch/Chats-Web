package com.classplusapp.web.pages;

import java.awt.image.BufferedImage;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class ChatsPage extends BaseClassplusAutomationPage {

	@FindBy(xpath = "//img[@alt='close']")
	private WebElement imgClose;

	@FindBy(xpath = "//li[text()='Start a conversation']")
	private WebElement lblStartConversation;

	@FindBy(xpath = "//p[contains(text(),'Batches')]")
	private WebElement dashBoard;

	@FindBy(xpath = "//p[contains(text(),'Chats')]")
	private WebElement lblChatsTab;
	
	@FindBys({ @FindBy(xpath = "//div[@class='List_singleDigitUnreadCount__3IOvP']/parent::div/preceding-sibling::div") })
	private List<WebElement> lblListOfUsersUnreadCount;
	
	@FindBys({ @FindBy(xpath = "//div[@class='List_singleDigitUnreadCount__3IOvP']") })
	private List<WebElement> lblListUnreadCount;
	
	@FindBy(xpath = "//span[text()='Chats']")
	private WebElement lblChats;

	@FindBy(xpath = "//p[text()='Batches']")
	private WebElement lblBatchesTab;

	@FindBy(xpath = "//p[@class='batch-heading']")
	private WebElement lblBatch;

	@FindBy(xpath = "//input[@placeholder='Search for Batches']")
	private WebElement txtSearchBarInBatches;

	@FindBy(xpath = "//div[@class='tooltip']")
	private WebElement imgStudentGroupsToolTip;

	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']")
	private WebElement lblMessages;

	@FindBy(xpath = "//div[@class='Dropdown_ChatDropdown__34tKP ChatDropdown undefined']")
	private WebElement imgMoreOptions;

	@FindBy(xpath = "//li[text()='New group chat']")
	private WebElement lblNewGroupChat;

	@FindBy(xpath = "//span[text()='Filters']")
	private WebElement lblFiltersTxt;

	@FindBy(xpath = "//lable[text()='Students']")
	private WebElement lblStudentsTxt;

	@FindBy(xpath = "//lable[text()='Faculty']")
	private WebElement lblFacultyTxt;

	@FindBy(xpath = "//lable[text()='Parents']")
	private WebElement lblParentTxt;

	@FindBy(xpath = "//div[@class='Dropdown_Btn__3FGw8 ']")
	private WebElement imgFilters;

	@FindBy(xpath = "//span[contains(text(),'Apply')]")
	private WebElement btnApply;

	@FindBy(xpath = "//input[@placeholder='Search by name or number']")
	private WebElement txtSearchBar;

	@FindBy(xpath = "//span[text()='Gunjan Preprod']")
	private WebElement lblSenderName;

	@FindBy(xpath = "//span[text()='TutorCreatedGroup']")
	private WebElement lblTutorCreatedGroup;

	@FindBy(xpath = "//span[text()='FacultyCreatedGroup']")
	private WebElement lblFacultyCreatedGroup;

	@FindBy(xpath = "//div[@class='List_unseenHeader__RnECG']//following-sibling::div")
	private List<WebElement> lblListOfSenderNames;

	@FindBy(xpath = "//div[@class='Item_item__1PDSu  item undefined ']")
	private List<WebElement> lblListOfUsers;

	@FindBy(xpath = "//span[text()='Rupa Batch']")
	private WebElement lblBatchName;

	@FindBys({ @FindBy(xpath = "//div[@class='Dropdown_Btn__3FGw8 ']") })
	private List<WebElement> mnuThreeDottedVerticalIcon;

	@FindBys({ @FindBy(xpath = "//div[@class='Dropdown_Items__IR149  ']") })
	private List<WebElement> lblIndividualTurnOfRepllies;

	@FindBys({ @FindBy(xpath = "//li[text()='Turn' and contains(., 'off') and contains(., 'replies')]") })
	private List<WebElement> lblIndividualTurnOffrepllies;

	@FindBys({ @FindBy(xpath = "//li[text()='Turn' and contains(., 'on') and contains(., 'replies')]") })
	private List<WebElement> lblIndividualTurnOnrepllies;

	@FindBy(xpath = "//div[@class='CreateGroup_participants__23gXR']")
	private WebElement lblParticipantsInfo;

	@FindBys({ @FindBy(xpath = "//div[@class='Dropdown_Btn__3FGw8 ']") })
	private List<WebElement> lblListOfParticipantsCount;

	@FindBys({ @FindBy(xpath = "//div[@class='CreateGroup_senderName__anM05']") })
	private List<WebElement> lblListOfParticipantst;

	@FindBys({ @FindBy(xpath = "//div[@class='MsgItem_alignSelfRight__2ff7z']/div") })
	private List<WebElement> lblListMessageContainer;

	@FindBy(xpath = "//*[text()='Vijaya']")
	private WebElement lblFacultySenderName;

	@FindBy(xpath = "//div[contains(text(),'Raghuna ')]")
	private WebElement txtFacultyTwoSenderName;

	@FindBy(xpath = "//div[contains(text(),'Raghuna')]")
	private WebElement lblFacultyTwoSenderName;

	@FindBy(xpath = "//div[contains(text(),'Sathish')]")
	private WebElement lblFacultyThreeSenderName;

	@FindBy(xpath = "//div[text()='Vijaya']")
	private WebElement lblFacultyName;

	@FindBy(xpath = "//span[text()='Vijaya']")
	private WebElement lblFacultyNameInChatPage;

	@FindBy(xpath = "//span[text()='Gunjan Preprod']")
	private WebElement lblTutorName;

	@FindBy(xpath = "//span[text()='Parent']")
	private WebElement lblParentName;

	@FindBy(xpath = "//*[text()='Rupa']")
	private WebElement lblStudentName;

	@FindBy(xpath = "//span[text()='TutorCreatedGroup']")
	private WebElement lblTutorCreatedGroupName;

	@FindBy(xpath = "//span[text()='FacultyCreatedGroup']")
	private WebElement lblFacultyCreatedGroupName;

	@FindBy(xpath = "(//span[text()='Vijaya'])[2]")
	private WebElement lblFacultyHeaderName;

	@FindBy(xpath = "//span[text()='Rupa']")
	private WebElement lblStudentHeaderName;

	@FindBy(xpath = "//span[text()='Rupa Batch']")
	private WebElement lblBatchHeaderName;

	@FindBy(xpath = "//input[@placeholder='Enter group name (required)']")
	private WebElement txtGroupName;

	@FindBy(xpath = "//div[@class='profile-name-container']")
	private WebElement lblHeaderNameInInfo;

	@FindBy(xpath = "//div[@class='Header_nameContainer__3MWIq']/span/span")
	private WebElement lblHeaderName;

	@FindBy(xpath = "//span/span[text()='Parent']")
	private WebElement lblProfileHeaderName;

	@FindBy(xpath = "//li[text()='Leave Group']")
	private WebElement lblLeaveGroup;

	@FindBy(xpath = "//button[text()='Leave']")
	private WebElement btnLeave;

	@FindBy(xpath = "//div[text()='Successfully left the group']")
	private WebElement msgLeftGroup;

	@FindBy(xpath = "//div[@class='Header_deleteConfirmation__2zeIV']")
	private WebElement lblHeaderConfirmationTxt;

	@FindBy(xpath = "//button[@class='CreateGroup_done__2AIZr']")
	private WebElement btnCreateGroup;

	@FindBy(xpath = "//lable[text()='Students']/parent::div/child::input")
	private WebElement chkStudentRecipient;

	@FindBy(xpath = "//lable[text()='Faculty']/parent::div/child::input")
	private WebElement chkFacultyRecipient;

	@FindBy(xpath = "//lable[text()='Parents']/parent::div/child::input")
	private WebElement chkParentRecipient;

	@FindBy(xpath = "//span[text()='Select recipient(s)']")
	private WebElement lblSelectRecipients;

	@FindBy(xpath = "//span[text()='Add recipient(s)']")
	private WebElement lblAddRecipients;

	@FindBy(xpath = "//img[@class='input_left__2FOuN input_attachmentImg__3M88i']")
	private WebElement imgAttachment;

	@FindBy(xpath = "//input[@type='file']")
	private WebElement etInputFile;

	@FindBys({ @FindBy(xpath = "//div[@class='DateTime_time__2LwRn List_marginZero__39KOC']") })
	private List<WebElement> lblDateOrTimeTxt;

	@FindBy(xpath = "//span[@class='Attachment_attachmentNumb__32aOs']")
	private WebElement lblAttachmentNumber;

	@FindBy(xpath = "//div[@class='MsgItem_msg__3H9D2 MsgItem_sent__2L--y']/div/a")
	private WebElement lblImages;

	@FindBy(xpath = "(//li[text()='Remove participant'])[last()]")
	private WebElement lblRemoveParticipant;

	@FindBy(xpath = "//div[@class='CreateGroup_deleteConfirmation__1jIf4']")
	private WebElement lblRemoveParticipantHeader;

	@FindBy(xpath = "//button[text()='Remove']")
	private WebElement btnRemoveParticipant;

	@FindBy(xpath = "(//div[@class='Dropdown_Btn__3FGw8 '])[last()]")
	private WebElement imgThreeDottedVerticalIcon;

	@FindBy(xpath = "//div[text()='Removed the participant']")
	private WebElement msgRemoveParticipant;

	@FindBys({ @FindBy(xpath = "//div[@class='CreateGroup_senderName__anM05']") })
	private List<WebElement> lblListOfSenderName;

	@FindBy(xpath = "//li[text()='Documents']")
	private WebElement lblDocument;

	@FindBy(xpath = "//li[text()='Images']")
	private WebElement lblImage;

	@FindBy(xpath = "//span[@class='Attachment_attachmentNumb__32aOs']/following-sibling::img")
	private WebElement imgSendButton;

	@FindBy(xpath = "//textarea[@type='text']")
	private WebElement txtWriteSomethingHere;

	@FindBy(xpath = "//img[@src='data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAwAAAAMCAYAAABWdVznAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAABySURBVHgBlZHRDYAgDERPXYARHI1NdAUnQifQDZjDLzwIKAFD6DUv/blLmxZIclBkIYakOolGJYeZ2MxYlg2eLNAy5yE1xZE/YyspciPu2VtmCE2gEUL5wC7wXz5wCAJbeljfWV+JH/cFdXFmQ9awRdQDI96DZkVQ9CYAAAAASUVORK5CYII=']")
	private WebElement imgGreenColor;

	@FindBy(xpath = "//div[@class='Header_alertMsg__1XXpq']")
	private WebElement lblHeaderAlertMsg;

	@FindBys({ @FindBy(xpath = "//span[@class='Item_activeDot__2lLDe']") })
	private List<WebElement> lblItemActiveDot;

	@FindBy(xpath = "(//img[@src='/static/media/attachmentDownload.968d66c8.svg'])[last()]")
	private WebElement btnDownload;

	@FindBy(xpath = "//img[@class='input_right__2Z46_']")
	private WebElement btnSend;

	@FindBy(xpath = "//span[@class='Header_verticalText__2JxzK']")
	private WebElement mnuThreeDotVerticalIcon;

	@FindBy(xpath = "//li[text()='Turn' and contains(., 'On') and contains(., 'replies')]")
	private WebElement lblTurnOnReplies;

	@FindBy(xpath = "//li[text()='Turn' ]")
	private WebElement lblTurnOfReplies;
	
	//li[text()='Turn' and contains(., 'Off') and contains(., 'replies')]

	@FindBy(xpath = "//img[@src='/newApp/static/media/turnOffReplies.954f5a78.svg']")
	private WebElement imgTurnOfReplies;
	
	//img[@src='/static/media/turnOffReplies.954f5a78.svg'] without newapp
	
	@FindBy(xpath = "//li[text()='Mute' and contains(., 'Conversation')]")
	private WebElement lblMuteConversation;

	@FindBy(xpath = "//li[text()='Unmute' and contains(., 'Conversation')]")
	private WebElement lblUnmuteConversation;

	@FindBy(xpath = "//li[text()='Batch' and contains(., 'Information')]")
	private WebElement imgBatchInformation;

	@FindBy(xpath = "//img[@src='/newApp/static/media/mute.ceb7bca9.svg']")
	private WebElement imgMuteConversation;
	
	//img[@src='/static/media/mute.ceb7bca9.svg'](without newapp)

	@FindBy(xpath = "//img[@src='/static/media/unmute.1911ac56.svg']")
	private WebElement imgUnMuteConversation;

	// @FindBy(xpath = "(//li[@class='Header_listItems__8Wkki'])[2]")
	@FindBy(xpath = "//li[text()='Clear conversation']")
	private WebElement lblClearConversation;

	@FindBy(xpath = "//li[text()='Report Conversation']")
	private WebElement lblReportConversation;

	@FindBy(xpath = "//li[text()='Delete']")
	private WebElement lblDeleteConversation;

	@FindBy(xpath = "//div[text()='Conversation cleared successfully']")
	private WebElement msgClearConversation;

	@FindBy(xpath = "//span[text()='addDocument.pdf']")
	private WebElement lblAddDocument;

	@FindBy(xpath = "//span[text()='addImage.png']")
	private WebElement lblAddImage;

	@FindBy(xpath = "(//div[@class='MsgItem_msg__3H9D2 MsgItem_sent__2L--y']/span[not(contains(@class,'MsgItem_timeStamp__2Wifz'))])[last()]")
	private WebElement lblSentMessage;

	@FindBy(xpath = "(//div[@class='MsgItem_msg__3H9D2 MsgItem_received__2LcB0']/span[not(contains(@class,'MsgItem_timeStamp__2Wifz'))])[last()]")
	private WebElement lblRecieveddMessage;

	@FindBy(xpath = "//div[@class='Header_header__1V2oq']/following-sibling::img")
	private WebElement imgHello;

	@FindBy(xpath = "//div[@class='Report-Modal-Header']")
	private WebElement lblRepportHeaderName;

	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[1]")
	private WebElement chkAbusiveContent;

	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[2]")
	private WebElement chkIncludeHarassment;

	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[3]")
	private WebElement chkIrrelevantConversation;

	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[4]")
	private WebElement chkIrrelevantInfo;

	@FindBy(xpath = "(//div[contains(@class,'ui fitted')]/following-sibling::div)[5]")
	private WebElement chkInappropraiteBehaviour;

	@FindBy(xpath = "//button[contains(@class,'ui large')]")
	private WebElement btnSubmit;

	@FindBy(xpath = "//div[text()='Report submitted successfully. Relevant action will be taken soon!']")
	private WebElement msgReportConversation;

	@FindBy(xpath = "//div[@class='Header_alertMsg__1XXpq']")
	private WebElement txtTurnedOffReplies;

	@FindBy(xpath = "//div[text()='More than 20 files cannot be uploaded .']")
	private WebElement lblCannotUpload;

	@FindBy(xpath = "//div[text()='Replies turned  Off']")
	private WebElement msgTurnedOffReplies;

	@FindBy(xpath = "//div[text()='success']")
	private WebElement msgTurnedOffRepliesInBatchGroup;

	@FindBy(xpath = "//div[text()='Replies turned  On']")
	private WebElement msgTurnedOnReplies;

	@FindBy(xpath = "//div[text()='Conversation unmuted']")
	private WebElement msgUnmuteConversation;

	@FindBy(xpath = "//div[text()='Conversation muted']")
	private WebElement msgMuteConversation;

	@FindBy(xpath = "//div[text()='Successfully deleted the conversation']")
	private WebElement msgDeleteConversation;

	@FindBy(xpath = "//img[@alt='mute']")
	private WebElement imgMuteIcon;
	// div[@class='List_senderName__UvVhm']/span[text()='Rupa']/parent::div/following-sibling::div/img

	@FindBy(xpath = "//img[@class='List_muteIcon__1y1rn']")
	private List<WebElement> imgMuteIconInList;

	@FindBy(xpath = "//div[text()='No conversations found']")
	private WebElement msgNoConversation;

	@FindBy(xpath = "//div[text()='error in fetching conversation list']")
	private WebElement msgErrorFetchingInConversation;

	@FindBy(xpath = "//div[text()='It’s empty out here']")
	private WebElement msgitsEmptyOutHere;

	@FindBy(xpath = "//div[text()='No matches Found']")
	private WebElement msgNoMatchesFound;

	@FindBy(xpath = "//div[text()='No conversations found']")
	private WebElement msgNoConversationFouond;

	@FindBy(xpath = "(//div[@class='Dropdown_ChatDropdown__34tKP ChatDropdown undefined'])[3]  ")
	private WebElement btnDropDown;

	@FindBys({ @FindBy(xpath = "//li[text()='Delete message']") })
	private List<WebElement> lblDeleteMessage;

	@FindBys({ @FindBy(xpath = "//div[@class='MsgItem_msg__3H9D2 MsgItem_sent__2L--y']") })
	private List<WebElement> lblDeletedMessage;

	/*
	 * @FindBys({ @FindBy(xpath = "//li[text()='Copy message ']") }) private
	 * List<WebElement> lblCopyMessage;
	 */

	@FindBy(xpath = "(//li[text()='Copy message '])[last()]")
	private WebElement lblCopyMessage;

	@FindBy(xpath = "//div[text()='Message copied successfully']")
	private WebElement txtCopyMessage;

	@FindBy(xpath = "//div[text()='Message deleted successfully']")
	private WebElement txtDeleteMessage;

	@FindBy(xpath = "//div[text()='A group is created !']")
	private WebElement msgGroupCreated;

	@FindBy(xpath = "//li[text()='Group' and contains(., 'Information')]")
	private WebElement imgGroupInformation;

	@FindBy(xpath = "//div[text()='Successfully updated conversation']")
	private WebElement msgUpdatedGroupName;

	@FindBy(xpath = "//span[text()='Gunjan Preprod added Java Tutorial For Beginners [2022] | Java Full Course In 11 Hours | Java Programming | Simplilearn in the batch. Watch the video now']")
	private WebElement lblVideoAddedInBatches;

	@FindBy(xpath = "//span[@class='Header_backButton__2L_EF']")
	private WebElement btnBackInGroupInformation;

	@FindBy(xpath = "//li[text()='Delete' and contains(., 'Group')]")
	private WebElement lblDeleteGroup;

	@FindBy(xpath = "//div[text()='Successfully deleted the group']")
	private WebElement msgDeleteGroup;

	@FindBy(xpath = "//div[@class='Header_deleteConfirmation__2zeIV']")
	private WebElement lblHeaderDeleteConfirmation;

	@FindBy(xpath = "//button[text()='Delete']")
	private WebElement btnDelete;

	@FindBy(xpath = "(//span[@class='MsgItem_timeStamp__2Wifz'])[last()]")
	private WebElement lblMsgUpdatedTime;

	@FindBy(xpath = "//div[@class='DateTime_time__2LwRn undefined']")
	private WebElement lblDay;

	@FindBy(xpath = "//div[text()='We need atleast two participants in this group!']")
	private WebElement lblWeNeedParticipantsTxt;

	@FindBys({ @FindBy(xpath = "//div[@class='List_senderName__UvVhm']") })
	private List<WebElement> lblActiveUserName;

	@FindBys({ @FindBy(xpath = "	//div[@class='DateTime_time__2LwRn List_marginZero__39KOC']") })
	private List<WebElement> lblDate;

	@FindBys({
			@FindBy(xpath = "//div[@class='List_senderName__UvVhm']/child::span/following-sibling::span/child::div") })
	private List<WebElement> lblLHSTimeStamp;

	@FindBys({ @FindBy(xpath = "//div[@class='DateTime_time__2LwRn undefined']") })
	private List<WebElement> lblDateAndDay;

	@FindBy(xpath = "(//li[text()='Copy message '])[last()]")
	private WebElement lblCopyMessageInParent;

	@FindBy(xpath = "(//i[@class='dropdown icon'])[last()]")
	private WebElement lblUerProfile;

	@FindBy(xpath = "//p[text()='Profile']")
	private WebElement lblProfile;

	@FindBy(xpath = "//img[@src='data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABgAAAAYCAYAAADgdz34AAAACXBIWXMAAAsTAAALEwEAmpwYAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAHcSURBVHgBtZVPTsJQEMa/KfgnUSMmJkY3lo1r0QPAAUzkBsJCjSvwBJQbsDPiAk5g8ATAAVTWbigbXaE1EhP593zTgqC02Er9raDvzff1debNEKZRqIfQVVKAiEFAlU/UwYoBQg19cYM+SjgL604SZPv0oq4iSAUpGoMrqIheP2tnpEzszTdSCNC9e3FGJMyYy3p6wvrbv6tGBkJomAUiDcfb2UkDfnOIHPxAiHOchnMjA/7mfEQgBH8w0BMRzomVg4CS8VEcplZAFgn4BNbb1+GRxM4SKo8f0Ftd501zYk2RdRSHR2KbiyhE11E+2IC6HHTe2EZaGtAhPJDZCyG6tYDs7SvUlSB21+edNxNFg7Led+ESFtf2V83f2p2ByPUTas32tBCVk+wquePiTOOt95v4l4Fn8WS1ieJDy02o2Sr0/xKXGFMNuBRnEOdLUFPkta46rY+XoGdxRrZzMnt+h17s1rneY5sLqD13UNLf4ZmeCFu9KK+XWQ++ImfEyXZSGTglwQ3KPwxzAGE4cHgSCZGFX7DWYLqN7gH3bz9MWGMwC5jJmcxjj+gv7dv4KW5vwHALV6BJoyO4gVBBV+bRZujT1EDLKG52XKspDk+ly0hd1nkV88ghGXYskE/Bh7Jkw6pdFAAAAABJRU5ErkJggg==']")
	private WebElement btnEdit;

	@FindBy(xpath = "//div[@class='menu-item']")
	private WebElement lblUploadPhoto;

	@FindBy(xpath = "(//img[@class='Item_img__2HaKx'])[1]")
	private WebElement imgProfile;

	@FindBy(xpath = "//span[text()='Announcements']")
	private WebElement lblAnnouncemets;

	String greenColor = "/../..//span//span[@class='Item_activeDot__2lLDe']";

	String getText;
	WebElement lastElement;

	public ChatsPage(WebDriver driver) {
		super(driver);
		logger.info("Starting of ChatsPage method");

		PageFactory.initElements(driver, this);

		logger.info("Starting of ChatsPage method");
	}

	public boolean getProfileHeaderNameTxt() {
		logger.info("Starting of getProfileHeaderNameTxt method");
		logger.info("Ending of getProfileHeaderNameTxt method");

		return lblHeaderName.isSelected();
	}

	public void clickOnProfileHeaderNameTxt() {
		logger.info("Starting of clickOnProfileHeaderNameTxt method");

		this.lblProfileHeaderName.click();

		logger.info("Ending of clickOnProfileHeaderNameTxt method");
	}

	public String getHeaderNameInInfoTxt() {
		logger.info("Starting of getHeaderNameInInfoTxt method");
		logger.info("Ending of getHeaderNameInInfoTxt method");

		return lblHeaderNameInInfo.getText();
	}

	public void clickOnLeaveGroup() {
		logger.info("Starting of clickOnLeaveGroup method");

		this.lblLeaveGroup.click();

		logger.info("Ending of clickOnLeaveGroup method");
	}

	public String getHeaderConfirmationTxt() {
		logger.info("Starting of getHeaderConfirmationTxt method");

		this.explicitWait(lblHeaderConfirmationTxt);
		logger.info("Ending of getHeaderConfirmationTxt method");

		return lblHeaderConfirmationTxt.getText();
	}

	public void clickOnLeaveButton() {
		logger.info("Starting of clickOnLeaveButton method");

		this.btnLeave.click();

		logger.info("Ending of clickOnLeaveButton method");
	}

	public String getLeftGroupTxt() {
		logger.info("Starting of getLeftGroupTxt method");

		this.explicitWait(msgLeftGroup);

		logger.info("Ending of getLeftGroupTxt method");

		return msgLeftGroup.getText();
	}

	public String getCopyMessageInParent() {
		logger.info("Starting of getCopyMessageInParent method");
		logger.info("Ending of getCopyMessageInParent method");

		return lblCopyMessageInParent.getText();
	}

	public void refresh() {
		logger.info("Starting of refresh method");

		driver.navigate().refresh();

		logger.info("Ending of refresh method");
	}

	public void clickOnCloseAddPopup() {
		logger.info("Starting of clickOnCloseAddPopup method");

		this.clickOnWebElement(imgClose);

		logger.info("Ending of clickOnCloseAddPopup method");
	}

	public void clickOnChatsTab() {
		logger.info("Starting of clickOnChatsTab method");

		try {
			this.lblChatsTab.click();

		} catch (StaleElementReferenceException e) {
			this.lblChatsTab.click();
		}

		logger.info("Ending of clickOnChatsTab method");
	}

	public void clickOnBatchsTab() {
		logger.info("Starting of clickOnBatchsTab method");

		// this.driver.navigate().refresh();
		this.implicitWait(Duration.ofMinutes(2L));
		// this.explicitWait(lblBatch);
		try {
			this.lblBatchesTab.click();
		} catch (Exception e) {
			this.clickOnWebElement(lblBatchesTab);
		}

		logger.info("Ending of clickOnBatchsTab method");
	}
	
	public void getUnreadMessageCount() {
		
		for(int i=0;i<lblListOfUsersUnreadCount.size();i++) {
	
			logger.debug(lblListOfUsersUnreadCount.get(i).getText());
			logger.debug(lblListUnreadCount.get(i).getText());
		}
	}

	public void clickOnBatch() {
		logger.info("Starting of clickOnBatch method");

		this.lblBatch.click();

		logger.info("Ending of clickOnBatch method");
	}

	public void setSearchBar(String strBatchName) {
		logger.info("Starting setSearchBar method");

		this.explicitWait(txtSearchBarInBatches);
		this.txtSearchBarInBatches.click();
		this.txtSearchBarInBatches.sendKeys(strBatchName);

		logger.info("Ending setSearchBar method");
	}

	public void clickOnImgMoreOptions() {
		logger.info("Starting of clickOnImgMoreOptions method");

		this.clickOnWebElement(imgMoreOptions);

		logger.info("Ending of clickOnImgMoreOptions method");
	}

	public void clickOnStartConversation() {
		logger.info("Starting of clickOnStartConversation method");

		this.clickOnWebElement(lblStartConversation);

		logger.info("Ending of clickOnStartConversation method");
	}

	public void clickOnNewGroupChat() {
		logger.info("Starting of clickOnNewGroupChat method");

		this.clickOnWebElement(lblNewGroupChat);

		logger.info("Ending of clickOnNewGroupChat method");
	}

	public void clickOnRemoveParticipant() {
		logger.info("Starting of clickOnRemoveParticipant method");

		this.lblRemoveParticipant.click();

		logger.info("Ending of clickOnRemoveParticipant method");
	}

	public void clickOnRemoveButton() {
		logger.info("Starting of clickOnRemoveButton method");

		this.btnRemoveParticipant.click();

		logger.info("Ending of clickOnRemoveButton method");
	}

	public String getRemoveButtonTxt() {
		logger.info("Starting of getRemoveButtonTxt method");
		logger.info("Starting of getRemoveButtonTxt method");

		return btnRemoveParticipant.getText();
	}

	public String getRemoveParticipantTxt() {
		logger.info("Starting of getRemoveParticipantTxt method");

		this.explicitWait(msgRemoveParticipant);

		logger.info("Starting of getRemoveParticipantTxt method");

		return msgRemoveParticipant.getText();
	}

	public String getRemoveConfirmationHeaderTxt() {
		logger.info("Starting of getRemoveParticipantHeaderTxt method");

		this.explicitWait(lblRemoveParticipantHeader);
		logger.info("Starting of getRemoveParticipantHeaderTxt method");

		return lblRemoveParticipantHeader.getText();
	}

	public boolean getistOfSenderNameTxt() {

		for (WebElement senderName : lblListOfSenderName) {

			if (senderName.getText().equals("Kumar"))
				return true;
		}
		return false;
	}

	public BufferedImage getImagesTxt() {

		BufferedImage exBufferedImage = null;
		String data = lblImages.getAttribute("href");
		URL url = null;
		try {
			url = new URL(data);
		} catch (MalformedURLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		System.out.println("Image got " + data);

		try {
			InputStream in = new URL(data).openStream();
		} catch (MalformedURLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		// Files.copy(in, Paths.get(FILE_NAME), StandardCopyOption.REPLACE_EXISTING);

		try {
			try {
				exBufferedImage = ImageIO.read(new File(url.toURI().getPath()));
			} catch (URISyntaxException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Image got " + exBufferedImage);

		return exBufferedImage;
	}

	public void clickOnThreeDottedMenu() {
		logger.info("Starting of clickOnThreeDottedMenu method");

		this.imgThreeDottedVerticalIcon.click();

		logger.info("Ending of clickOnThreeDottedMenu method");
	}

	public void clickOnFilters() {
		logger.info("Starting of clickOnFilters method");

		try {
			this.explicitWait(imgFilters);
			this.imgFilters.click();

		} catch (Exception e) {
			this.explicitWait(imgFilters);
			this.clickOnWebElement(imgFilters);
		}

		logger.info("Ending of clickOnFilters method");
	}

	public boolean getImgFilter() {
		logger.info("Starting of getImgFilter method");
		logger.info("Ending of getImgFilter method");

		try {
			return imgFilters.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public void clickOnStudentRecipient() {
		logger.info("Starting of clickOnStudentRecipient method");

		this.explicitWait(chkStudentRecipient);
		this.clickOnWebElement(chkStudentRecipient);

		logger.info("Ending of clickOnStudentRecipient method");
	}

	public void clickOnFacultyRecipient() {
		logger.info("Starting of clickOnFacultyRecipient method");

		this.explicitWait(chkFacultyRecipient);
		this.clickOnWebElement(chkFacultyRecipient);

		logger.info("Ending of clickOnFacultyRecipient method");
	}

	public void clickOnParentRecipient() {
		logger.info("Starting of clickOnParentRecipient method");

		this.explicitWait(chkParentRecipient);
		this.clickOnWebElement(chkParentRecipient);

		logger.info("Ending of clickOnParentRecipient method");
	}

	public void clickOnApplyButton() {
		logger.info("Starting of clickOnApplyButton method");

		this.btnApply.click();

		logger.info("Ending of clickOnApplyButton method");
	}

	public void clickOnSearchRecipients(String userName) {
		logger.info("Starting of clickOnSearchRecipients method");

		 this.txtSearchBar.click();
		//this.clickOnWebElement(txtSearchBar);
		// this.txtSearchBar.clear();
		this.txtSearchBar.sendKeys(userName);

		logger.info("Ending of clickOnSearchRecipients method");
	}

	public void clickOnRecipients(String userName) {
		logger.info("Starting of clickOnRecipients method");

		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.explicitWait(lblSenderName);
		this.lblSenderName.click();

		logger.info("Starting of clickOnRecipients method");
	}

	public void clickOnTutorCreatedGroup(String userName) {
		logger.info("Starting of clickOnRecipients method");

		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.explicitWait(lblTutorCreatedGroup);
		this.lblTutorCreatedGroup.click();

		logger.info("Starting of clickOnRecipients method");
	}

	public void clickOnFacultyCreatedGroup(String userName) {
		logger.info("Starting of clickOnRecipients method");

		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.explicitWait(lblFacultyCreatedGroup);
		this.lblFacultyCreatedGroup.click();

		logger.info("Starting of clickOnRecipients method");
	}

	public void setGroupName(String groupName) {
		logger.info("Starting of setGroupName method");

		this.txtGroupName.click();
		this.txtGroupName.clear();
		this.txtGroupName.sendKeys(groupName);

		logger.info("Ending of setGroupName method");
	}

	public void clearQueryInSettingGroupName() {
		logger.info("Starting of clearQueryInSettingGroupName method");

		this.txtGroupName.clear();

		logger.info("Ending of clearQueryInSettingGroupName method");
	}

	public void clickOnCreateGroupButton() {
		logger.info("Starting of clickOnCreateGroupButton method");

		this.btnCreateGroup.click();

		logger.info("Ending of clickOnCreateGroupButton method");
	}

	public boolean getHeaderNameTxt() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Ending of getLblSenderNameTxt method");

		this.explicitWait(lblHeaderName);

		return lblHeaderName.isDisplayed();
	}

	public String getHeaderName() {
		logger.info("Starting of getLblSenderNameTxt method");
		logger.info("Ending of getLblSenderNameTxt method");

		this.explicitWait(lblHeaderName);

		return lblHeaderName.getText();
	}

	public String getGroupName() {
		logger.info("Starting of getGroupName method");
		logger.info("Ending of getGroupName method");

		this.implicitWait(Duration.ofSeconds(5L));

		return lblHeaderName.getText();
	}

	public boolean getGroupNameTxt() {
		logger.info("Starting of getGroupNameTxt method");
		logger.info("Ending of getGroupNameTxt method");

		return txtGroupName.isDisplayed();
	}

	public void clickOnClearQueryInGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		this.txtGroupName.clear();

		logger.info("Ending of clickOnGroupInformation method");
	}

	public void clickOnClearQuery() {
		logger.info("Starting of clickOnClearQuery method");

		this.txtSearchBar.clear();
		// txtSearchBar.sendKeys(Keys.BACK_SPACE);

		logger.info("Starting of clickOnClearQuery method");
	}

	public void clickOnImgAttachment() {
		logger.info("Starting of clickOnDocumentLabel method");

		this.clickOnWebElement(imgAttachment);

		logger.info("Ending of clickOnDocumentLabel method");
	}

	public void clickOnDocumentLabel(String filePath) {
		logger.info("Starting of clickOnDocumentLabel method");

		lblDocument.click();
		etInputFile.sendKeys(filePath);
		this.closeOSWindow();

		logger.info("Ending of clickOnDocumentLabel method");
	}

	public void cllickOnImageLabel() {
		logger.info("Starting of cllickOnImageLabel method");

		lblImage.click();

		logger.info("Ending of cllickOnImageLabel method");
	}

	public void cllickOnSelectImages(String filePath) {
		logger.info("Starting of cllickOnImageLabel method");

		etInputFile.sendKeys(filePath);

		logger.info("Ending of cllickOnImageLabel method");
	}

	public void clickOnSendAttachments() {
		imgSendButton.click();
		this.closeOSWindow();

	}

	public void clickOnWriteSomeThingHereLabel(String sendMessage) {
		logger.info("Starting of clickOnWriteSomeThingHereLabel method");

		
		this.txtWriteSomethingHere.click();
		this.txtWriteSomethingHere.clear();
		this.txtWriteSomethingHere.sendKeys(sendMessage);

		logger.info("Ending of clickOnWriteSomeThingHereLabel method");
	}

	public void setEmoticons(String text) {
		String script = "arguments[0].value=' " + text + "';";
		((JavascriptExecutor) driver).executeScript(script, txtWriteSomethingHere);
		txtWriteSomethingHere.sendKeys(Keys.ENTER);
	}

	public int getNoOfCharacters(String sendMessage) {

		int noOfCharacters = sendMessage.length();
		return noOfCharacters;
	}

	public void setBlankMesssage() {
		logger.info("Starting of setBlankMesssage method");

		driver.manage().deleteAllCookies();
		this.txtWriteSomethingHere.click();
		this.txtWriteSomethingHere.sendKeys("     ");

		logger.info("Ending of setBlankMesssage method");
	}

	public void clickOnEnterKeyUsingKeyBoard() {
		logger.info("Starting of clickOnEnterKeyUsingKeyBoard method");

		this.txtWriteSomethingHere.sendKeys(Keys.ENTER);

		logger.info("Ending of clickOnEnterKeyUsingKeyBoard method");
	}

	public String getGroupInformationTxt() {
		logger.info("Starting of getGroupInformationTxt method");
		logger.info("Ending of getGroupInformationTxt method");

		return imgGroupInformation.getText();
	}

	public boolean getGroupInformationText() {
		logger.info("Starting of getGroupInformationText method");
		logger.info("Ending of getGroupInformationText method");

		try {
			return imgGroupInformation.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public void clickOnSendButton() {
		logger.info("Starting of clickOnSendButton method");

		this.btnSend.click();

		logger.info("Ending of clickOnSendButton method");
	}

	public void scrollup() {
		logger.info("Starting of clickOnSendButton method");

		this.scrollDown(500);

		logger.info("Ending of clickOnSendButton method");
	}

	public void scrolldown() {
		logger.info("Starting of clickOnSendButton method");

		this.scrollDown(-200);

		logger.info("Ending of clickOnSendButton method");
	}

	public void clickOnMenuVerticalIcon() {
		logger.info("Starting of clickOnMenuVerticalIcon method");

		try {
			this.mnuThreeDotVerticalIcon.click();

		} catch (Exception e) {

			this.clickOnWebElement(mnuThreeDotVerticalIcon);
		}

		logger.info("Ending of clickOnMenuVerticalIcon method");
	}

	public void clickOnTurnOnReplies() {
		logger.info("Starting of clickOnTurnOnReplies method");

		// this.lblTurnOnReplies.click();
		try {
			this.lblTurnOnReplies.click();
		} catch (Exception e) {
			this.clickOnWebElement(lblTurnOnReplies);

		}

		logger.info("Ending of clickOnTurnOnReplies method");
	}

	public void clickOnTurnOffReplies() {
		logger.info("Starting of clickOnTurnOfReplies method");

		// this.lblTurnOfReplies.click();

		try {
			this.lblTurnOfReplies.click();
		} catch (Exception e) {
			this.clickOnWebElement(lblTurnOfReplies);

		}

		logger.info("Ending of clickOnTurnOfReplies method");
	}

	public void clickOnMuteConversation() {
		logger.info("Starting of clickOnMuteConversation method");

		this.lblMuteConversation.click();

		logger.info("Ending of clickOnMuteConversation method");
	}

	public void clickOnUnmuteConversation() {
		logger.info("Starting of clickOnMuteOrUnmuteConversation method");

		this.explicitWait(lblUnmuteConversation);
		this.lblUnmuteConversation.click();

		logger.info("Ending of clickOnMuteOrUnmuteConversation method");
	}

	public void clickOnClearConversation() {
		logger.info("Starting of clickOnClearConversation method");

		try {
			this.lblClearConversation.click();
		} catch (Exception e) {
			this.clickOnWebElement(lblClearConversation);
		}

		logger.info("Ending of clickOnClearConversation method");
	}

	public void clickOnReportConversation() {
		logger.info("Starting of clickOnReportConversation method");

		this.lblReportConversation.click();

		logger.info("Ending of clickOnReportConversation method");
	}

	public String getReportConversationLabel() {
		logger.info("Starting of getReportConversationLabel method");
		logger.info("Ending of getReportConversationLabel method");

		return lblReportConversation.getText();
	}

	public String getClearConversationLabel() {
		logger.info("Starting of getClearConversationLabel method");

		this.implicitWait(Duration.ofMinutes(5L));

		logger.info("Ending of getClearConversationLabel method");

		return lblClearConversation.getText();
	}

	public String getMuteConversationLabel() {
		logger.info("Starting of getMuteConversationLabel method");
		logger.info("Ending of getMuteConversationLabel method");

		return lblMuteConversation.getText();
	}

	public String getTurnOnRepliesLabel() {
		logger.info("Starting of getTurnOnRepliesLabel method");
		logger.info("Ending of getTurnOnRepliesLabel method");

		return lblTurnOnReplies.getText();
	}

	public String getTurnOffRepliesLabel() {
		logger.info("Starting of getTurnOffRepliesLabel method");
		logger.info("Ending of getTurnOffRepliesLabel method");

		return lblTurnOfReplies.getText();
	}

	public String getUnmuteConversationLabel() {
		logger.info("Starting of getUnmuteConversationLabel method");
		logger.info("Ending of getUnmuteConversationLabel method");

		return lblUnmuteConversation.getText();
	}

	public String getBatchInformationTxt() {
		logger.info("Starting of getBatchInformationTxt method");
		logger.info("Ending of getBatchInformationTxt method");

		return imgBatchInformation.getText();
	}

	public void clickOnDeleteConversation() {
		logger.info("Starting of clickOnDeleteConversation method");

		this.lblDeleteConversation.click();

		logger.info("Ending of clickOnDeleteConversation method");
	}

	public void clickOnAbusiveContentCheckBox() {
		logger.info("Starting of clickOnAbusiveContentCheckBox method");

		this.chkAbusiveContent.click();

		logger.info("Starting of clickOnAbusiveContentCheckBox method");
	}

	public void clickOnSubmitButton() {
		logger.info("Starting of clickOnSubmitButton method");

		this.btnSubmit.click();

		logger.info("Starting of clickOnSubmitButton method");
	}

	public void clickOnDropDownButton() {
		logger.info("Starting of clickOnDropDownButton method");

		// this.btnDropDown.click();
		WebElement lastElement = lblListMessageContainer.get(lblListMessageContainer.size() - 1);
		lastElement.click();

		logger.info("Ending of clickOnDropDownButton method");
	}

	public void clickOnDeleteMessage() {
		logger.info("Starting of clickOnDeleteMessage method");

		WebElement lastElement = lblDeleteMessage.get(lblDeleteMessage.size() - 1);

		try {
			lastElement.click();
		} catch (Exception e) {
			this.clickOnWebElement(lastElement);
		}

		logger.info("Ending of clickOnDeleteMessage method");
	}

	public String getLastElementText() {
		logger.info("Starting of getLastElementText method");

		WebElement lastElement = lblDeletedMessage.get(lblDeletedMessage.size() - 1);
		System.out.println(lastElement.getText() + "Last element text");
		logger.info("Starting of getLastElementText method");

		return lastElement.getText();
	}

	public void clickOnCopyMessage() {
		logger.info("Starting of clickOnCopyMessage method");

		// WebElement lastElement = lblCopyMessage.get(lblCopyMessage.size() - 1);
		try {
			lastElement.click();
		} catch (Exception e) {
			this.clickOnWebElement(lastElement);
		}

		logger.info("Ending of clickOnCopyMessage method");
	}

	public void clickOnFacultyRecipient(String userName) {
		logger.info("Starting of clickOnFacultyRecipient method");

		//this.pickFromWebElemetList(lblListOfSenderNames, userName);
		
		try {
			this.explicitWait(lblFacultySenderName);
			this.lblFacultySenderName.click();
		} catch (Exception e) {
			this.explicitWait(lblFacultySenderName);
			this.clickOnWebElement(lblFacultySenderName);
		}

		logger.info("Ending of clickOnFacultyRecipient method");
	}

	public void clickOnFacultyRecipientInChatPage(String userName) {
		logger.info("Starting of clickOnFacultyRecipient method");

		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.lblFacultyNameInChatPage.click();

		logger.info("Ending of clickOnFacultyRecipient method");
	}

	public void clickOnFacultyTwoRecipient(String userName) {
		logger.info("Starting of clickOnFacultyRecipient method");

	//	this.explicitWait(lblListOfSenderNames);
		//this.pickFromWebElemetList(lblListOfSenderNames, userName);
		//this.explicitWait(lblFacultyTwoSenderName);
		this.lblFacultyTwoSenderName.click();

		logger.info("Ending of clickOnFacultyRecipient method");
	}

	public void clickOnFacultyThreeRecipient(String userName) {
		logger.info("Starting of clickOnFacultyRecipient method");

		this.explicitWait(lblListOfSenderNames);
		this.pickFromWebElemetList(lblListOfSenderNames, userName);
		this.explicitWait(lblFacultyThreeSenderName);
		this.lblFacultyThreeSenderName.click();

		logger.info("Ending of clickOnFacultyRecipient method");
	}

	public void clickOnGroupInformation() {
		logger.info("Starting of clickOnGroupInformation method");

		this.imgGroupInformation.click();

		logger.info("Ending of clickOnGroupInformation method");
	}

	public String getUpdatedGroupNameTxt() {
		logger.info("Starting of getUpdatedGroupNameTxt method");
		logger.info("Ending of getUpdatedGroupNameTxt method");

		return msgUpdatedGroupName.getText();
	}

	// Assertions for Home Page
	public String getDashBoardText() {
		logger.info("Starting of getDashBoardText method");
		logger.info("Ending of getDashBoardText method");

		return dashBoard.getText();
	}

	public String getChatsTabTxt() {
		logger.info("Starting of getLblChatsTabTxt method");
		logger.info("Ending of getLblChatsTabTxt method");

		return lblChatsTab.getText();
	}

	public boolean getStudentGroupsToolTip() {
		logger.info("Starting of clickOnStudentGroupsToolTip method");
		logger.info("Ending of clickOnStudentGroupsToolTip method");

		return imgStudentGroupsToolTip.isDisplayed();
	}

	public String getMessageTxt() {
		logger.info("Starting of getMessageTxt method");
		logger.info("Ending of getMessageTxt method");

		return lblMessages.getText();
	}

	public boolean getStartConversationTxt() {
		logger.info("Starting of getLblStartConversationTxt method");
		logger.info("Ending of getLblStartConversationTxt method");

		this.explicitWait(lblStartConversation);

		return lblStartConversation.isDisplayed();
	}

	public BufferedImage getProfileImage() {
		BufferedImage img = null;

		URL url;
		try {
			url = new URL(imgProfile.getAttribute("src"));
			System.out.println("src file " + url);
			img = ImageIO.read(url);
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		return img;
	}

	public String getChatsTxt() {
		logger.info("Starting of getLblChatsTxt method");

		this.fluentWait(lblChats);

		logger.info("Ending of getLblChatsTxt method");

		return lblChats.getText();
	}

	public boolean getTxtSearchBar() {
		logger.info("Starting of getTxtSearchBar method");
		logger.info("Ending of getTxtSearchBar method");

		return txtSearchBar.isDisplayed();
	}

	public String getFacultyName() {
		logger.info("Starting of getFacultyName method");
		logger.info("Ending of getFacultyName method");

		return lblFacultyName.getText();
	}

	public String getFacultyNameInChatPage() {
		logger.info("Starting of getFacultyNameInChatPage method");
		logger.info("Ending of getFacultyNameInChatPage method");

		return lblFacultyNameInChatPage.getText();
	}

	public String getFacultyTwoName() {
		logger.info("Starting of getFacultyTwoName method");
		logger.info("Ending of getFacultyTwoName method");

		return txtFacultyTwoSenderName.getText();
	}

	public String getTutorName() {
		logger.info("Starting of getTutorName method");
		logger.info("Ending of getTutorName method");

		return lblTutorName.getText();
	}

	public String getParentName() {
		logger.info("Starting of getParentName method");
		logger.info("Ending of getParentName method");

		System.out.println(lblParentName.getText());

		return lblParentName.getText();
	}

	public String getStudentName(String userName) {
		logger.info("Starting of getStudentName method");

		//this.pickFromWebElemetList(lblListOfSenderNames, userName);
		//this.fluentWait(lblStudentName);
		this.implicitWait(Duration.ofSeconds(10000));
		
		logger.info("Ending of getStudentName method");

		return lblStudentName.getText();
	}

	public String getTutorCreatedGroupName(String userName) {
		logger.info("Starting of getTutorCreatedGroupName method");

		this.pickFromWebElemetList(lblListOfSenderNames, userName);

		logger.info("Ending of getTutorCreatedGroupName method");

		return lblTutorCreatedGroupName.getText();
	}

	public String getFacultyCreatedGroupName(String userName) {
		logger.info("Starting of getTutorCreatedGroupName method");

		this.pickFromWebElemetList(lblListOfSenderNames, userName);

		logger.info("Ending of getTutorCreatedGroupName method");

		return lblFacultyCreatedGroupName.getText();
	}

	public String getFacultyHeaderNameTxt() {
		logger.info("Starting of getFacultyHeaderNameTxt method");
		logger.info("Ending of getFacultyHeaderNameTxt method");

		return lblFacultyHeaderName.getText();
	}

	public String getStudentHeaderNameTxt() {
		logger.info("Starting of getStudentHeaderNameTxt method");
		logger.info("Ending of getStudentHeaderNameTxt method");

		return lblStudentHeaderName.getText();
	}

	public String getBatchGroupHeaderNameTxt() {
		logger.info("Starting of getBatchGroupHeaderNameTxt method");
		logger.info("Ending of getBatchGroupHeaderNameTxt method");

		return lblBatchHeaderName.getText();
	}

	public boolean getImgMoreOptions() {
		logger.info("Starting of getImgMoreOptions method");
		logger.info("Ending of getImgMoreOptions method");

		return imgMoreOptions.isDisplayed();
	}

	public boolean getNewGroupChatTxt() {
		logger.info("Starting of getNewGroupChatTxt method");
		logger.info("Ending of getNewGroupChatTxt method");

		return lblNewGroupChat.isDisplayed();
	}

	public String getLblFiltersTxt() {
		logger.info("Starting of getLblFiltersTxt method");
		logger.info("Ending of getLblFiltersTxt method");

		return lblFiltersTxt.getText();
	}

	public String getLblStudentsTxt() {
		logger.info("Starting of getLblStudentsTxt method");
		logger.info("Ending of getLblStudentsTxt method");

		this.explicitWait(lblStudentsTxt);

		return lblStudentsTxt.getText();
	}

	public String getLblFacultyTxt() {
		logger.info("Starting of getLblFacultyTxt method");
		logger.info("Ending of getLblFacultyTxt method");

		this.explicitWait(lblFacultyTxt);

		return lblFacultyTxt.getText();
	}

	public String getLblParentTxt() {
		logger.info("Starting of getLblParentTxt method");
		logger.info("Ending of getLblParentTxt method");

		this.explicitWait(lblParentTxt);

		return lblParentTxt.getText();
	}

	public String getLblSelectRecipientsTxt() {
		logger.info("Starting of getLblSelectRecipientsText method");
		logger.info("Ending of getLblSelectRecipientsText method");

		return lblSelectRecipients.getText();
	}

	public boolean getImgFilters() {
		logger.info("Starting of getImgFilters method");
		logger.info("Ending of getImgFilters method");

		this.explicitWait(imgFilters);

		return imgFilters.isDisplayed();
	}

	public boolean getBtnApply() {
		logger.info("Starting of getBtnApply method");
		logger.info("Ending of getBtnApply method");

		return btnApply.isDisplayed();
	}

	public boolean getWriteSomethingHereTxt() {
		logger.info("Starting of getWriteSomethingHereTxt method");

		this.explicitWait(txtWriteSomethingHere);

		logger.info("Ending of getWriteSomethingHereTxt method");

		return txtWriteSomethingHere.isDisplayed();
	}

	public void clickOnClearQueryInWriteSomethingHere() {
		logger.info("Starting of clickOnClearQueryInWriteSomethingHere method");

		this.txtWriteSomethingHere.clear();

		logger.info("Ending of clickOnClearQueryInWriteSomethingHere method");
	}

	public String getAddDocumentTxt() {
		logger.info("Starting of getAddDocumentTxt method");

		System.out.println(lblAddDocument.getText());

		logger.info("Ending of getAddDocumentTxt method");

		return lblAddDocument.getText();
	}

	public boolean getLblAddImage() {
		logger.info("Starting of getLblAddImage method");
		logger.info("Ending of getLblAddImage method");

		return lblAddImage.isDisplayed();
	}

	public String getSendMessageTxt() {
		logger.info("Starting of getLblSendMessage method");

		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logger.info("Ending of getLblSendMessage method");

		return lblSentMessage.getText();
	}

	public String getReceivedMessageTxt() {
		logger.info("Starting of getReceivedMessageTxt method");
		logger.info("Ending of getReceivedMessageTxt method");

		this.fluentWait(lblRecieveddMessage);

		return lblRecieveddMessage.getText();
	}

	public String getClearConversationTxt() {
		logger.info("Starting of getClearConversationTxt method");
		logger.info("Ending of getClearConversationTxt method");

		this.explicitWait(msgClearConversation);

		return msgClearConversation.getText();
	}

	public boolean getImgHello() {
		logger.info("Starting of getImgHello method");
		logger.info("Ending of getImgHello method");

		return imgHello.isDisplayed();
	}

	public boolean getLblRepportHeaderName() {
		logger.info("Starting of getLblRepportHeaderName method");
		logger.info("Ending of getLblRepportHeaderName method");

		return lblRepportHeaderName.isDisplayed();
	}

	public String getReportConversationTxt() {
		logger.info("Starting of getReportConversationTxt method");
		logger.info("Ending of getReportConversationTxt method");

		this.waitForElementVisibilty(msgReportConversation);

		return msgReportConversation.getText();
	}

	public String getTurnedOffRepliesInfoTxt() {
		logger.info("Starting of getTurnedOffRepliesInfoTxt method");
		logger.info("Ending of getTurnedOffRepliesInfoTxt method");
		
		this.explicitWait(txtTurnedOffReplies);

		return txtTurnedOffReplies.getText();
	}

	public String getCannotUploadMoreImagesTxt() {
		logger.info("Starting of CannotUploadMoreImagesTxt method");
		logger.info("Ending of CannotUploadMoreImagesTxt method");

		return lblCannotUpload.getText();
	}

	public String getTurnedOffRepliesTxt() {
		logger.info("Starting of getTurnedOffRepliesTxt method");
		logger.info("Ending of getTurnedOffRepliesTxt method");
		
		this.explicitWait(msgTurnedOffReplies);

		return msgTurnedOffReplies.getText();
	}

	public String getIndividualTurnedOnOffRepliesTxt() {
		logger.info("Starting of getIndividualTurnedOnOffRepliesTxt method");

		this.explicitWait(msgTurnedOffRepliesInBatchGroup);

		logger.info("Ending of getIndividualTurnedOnOffRepliesTxt method");

		return msgTurnedOffRepliesInBatchGroup.getText();
	}

	public String getTurnedOnRepliesTxt() {
		logger.info("Starting of getTurnedOnRepliesTxt method");
		logger.info("Ending of getTurnedOnRepliesTxt method");
		
		return msgTurnedOnReplies.getText();
	}

	public String getUnmuteConversationTxt() {
		logger.info("Starting of getUnmuteConversationTxt method");
		logger.info("Ending of getUnmuteConversationTxt method");

		this.explicitWait(msgUnmuteConversation);

		return msgUnmuteConversation.getText();
	}

	public String getMuteConversationTxt() {
		logger.info("Starting of getMuteConversationTxt method");

		this.explicitWait(msgMuteConversation);

		logger.info("Ending of getMuteConversationTxt method");

		return msgMuteConversation.getText();
	}

	public String getDeleteConversationTxt() {
		logger.info("Starting of getDeleteConversationTxt method");
		logger.info("Ending of getDeleteConversationTxt method");

		return msgDeleteConversation.getText();
	}

	public String getNoConversationTxt() {
		logger.info("Starting of getNoConversationTxt method");
		logger.info("Ending of getNoConversationTxt method");

		return msgNoConversation.getText();
	}

	public String getErrorFetchingConversationTxt() {
		logger.info("Starting of getErrorFetchingConversationTxt method");

		this.explicitWait(msgErrorFetchingInConversation);

		logger.info("Ending of getErrorFetchingConversationTxt method");

		return msgErrorFetchingInConversation.getText();
	}

	public String getItsEmptyOutHereTxt() {
		logger.info("Starting of getItsEmptyOutHereTxt method");
		logger.info("Ending of getItsEmptyOutHereTxt method");

		return msgitsEmptyOutHere.getText();
	}

	public String getNoConversationFoundTxt() {
		logger.info("Starting of getNoConversationFoundTxt method");
		logger.info("Ending of getNoConversationFoundTxt method");

		return msgNoConversationFouond.getText();
	}

	public String getNoMatchesFoundTxt() {
		logger.info("Starting of getNoMatchesFoundTxt method");
		logger.info("Ending of getNoMatchesFoundTxt method");

		return msgNoMatchesFound.getText();
	}

	public boolean getImgMuteIcon(String containsText) {
		logger.info("Starting of getImgMuteIcon method");

		for (WebElement webElement : imgMuteIconInList) {
			if (webElement.getText().contains(containsText)) {
				this.explicitWait(imgMuteIcon);
			}
		}
		logger.info("Ending of getImgMuteIcon method");

		return imgMuteIcon.isDisplayed();
	}

	public boolean isDisplayedImageMute() {
		return imgMuteConversation.isDisplayed();
	}

	public boolean isDisplayedImageUnMute() {
		return imgUnMuteConversation.isDisplayed();
	}

	public boolean getLblUnmuteConversation() {
		logger.info("Starting of getLblUnmuteConversation method");
		logger.info("Ending of getLblUnmuteConversation method");

		this.explicitWait(lblUnmuteConversation);
		return lblUnmuteConversation.isDisplayed();
	}

	public boolean isDisplayedImgTurnOffReplies() {
		logger.info("Starting of isDisplayedImgTurnOffReplies method");
		logger.info("Ending of isDisplayedImgTurnOffReplies method");

		return imgTurnOfReplies.isDisplayed();
	}

	public String getImgTurnOfReplies() {
		logger.info("Starting of getImgTurnOfReplies method");
		logger.info("Ending of getImgTurnOfReplies method");

		System.out.println(imgTurnOfReplies.getText());

		return imgTurnOfReplies.getText();
	}

	public String getCopyMessageTxt() {
		logger.info("Starting of getCopyMessageTxt method");

		this.explicitWait(txtCopyMessage);

		logger.info("Ending of getCopyMessageTxt method");

		return txtCopyMessage.getText();
	}

	public String getAddRecipientsTxt() {
		logger.info("Starting of getAddRecipientsTxt method");
		logger.info("Ending of getAddRecipientsTxt method");

		this.explicitWait(lblAddRecipients);

		return lblAddRecipients.getText();
	}

	public String getDeleteMessageTxt() {
		logger.info("Starting of getDeleteMessageTxt method");

		this.explicitWait(txtDeleteMessage);
		logger.info("Ending of getDeleteMessageTxt method");

		return txtDeleteMessage.getText();
	}

	public boolean getCreateGroupButton() {
		logger.info("Starting of getCreateGroupButton method");
		logger.info("Ending of getCreateGroupButton method");

		return btnCreateGroup.isDisplayed();
	}

	public String getGroupCreatedTxt() {
		logger.info("Starting of getGroupCreatedTxt method");

		this.explicitWait(msgGroupCreated);

		logger.info("Ending of getGroupCreatedTxt method");

		return msgGroupCreated.getText();
	}

	public void clickOnBatchChatGroup(String userName) {
		logger.info("Starting of clickOnBatchChatGroup method");
		
		this.explicitWait(lblBatchName);
		this.lblBatchName.click();

		logger.info("Ending of clickOnBatchChatGroup method");
	}

	public void clickOnAnnouncementTab() {
		logger.info("Starting of clickOnAnnouncementTab method");

		this.lblAnnouncemets.click();

		logger.info("Ending of clickOnAnnouncementTab method");
	}

	public void clickOnIndividualMenuVerticalIcon(String userName) {
		logger.info("Starting of clickOnIndividualMenuVerticalIcon method");

		WebElement lastElement = lblListOfParticipantsCount.get(lblListOfParticipantsCount.size() - 1);
		lastElement.click();

		logger.info("Ending of clickOnIndividualMenuVerticalIcon method");
	}

	public void clickOnIndividualTurnOffReplies() {
		logger.info("Starting of clickOnIndividualTurnOffReplies method");

		WebElement lastElement = lblIndividualTurnOffrepllies.get(lblIndividualTurnOffrepllies.size() - 1);
		lastElement.click();

		logger.info("Ending of clickOnIndividualTurnOffReplies method");
	}

	public void clickOnIndividualTurnOnReplies() {
		logger.info("Starting of clickOnIndividualTurnOnReplies method");

		WebElement lastElement = lblIndividualTurnOffrepllies.get(lblIndividualTurnOffrepllies.size() - 1);
		lastElement.click();

		logger.info("Ending of clickOnIndividualTurnOnReplies method");
	}

	public void clickOnIndividualTurnOnOffReplies() {
		logger.info("Starting of clickOnIndividualTurnOnOffReplies method");

		WebElement lastElement = lblIndividualTurnOfRepllies.get(lblIndividualTurnOfRepllies.size() - 1);
		System.out.println(lastElement.getText() + "returned text");
		lastElement.click();

		logger.info("Ending of clickOnIndividualTurnOnOffReplies method");
	}

	public String getTurnOffRepliesTxt() {
		logger.info("Starting of getTurnOffRepliesTxt method");

		WebElement lastElement = lblIndividualTurnOfRepllies.get(lblIndividualTurnOfRepllies.size() - 1);
		System.out.println(lastElement.getText() + "returned text");
		logger.info("Ending of getTurnOffRepliesTxt method");
		return lastElement.getText();
	}

	public int getParticipantCountTxt() {
		logger.info("Starting of getParticipantCount method");

		/*
		 * try { Thread.sleep(5000); } catch (InterruptedException e) { // TODO
		 * Auto-generated catch block e.printStackTrace(); }
		 */
		int participantsInfo = this.getCountText(lblParticipantsInfo);

		logger.info("Ending of getParticipantCount method");

		return participantsInfo;
	}

	public int getListOfParticipantsCountTxt() {
		logger.info("Starting of getListOfParticipantsCount method");
		logger.info("Ending of getListOfParticipantsCount method");

		return this.lblListOfParticipantst.size()-1;
		//return this.lblListOfParticipantst.size();
	}

	public String getVideoAddedInBatchesTxt() {
		logger.info("Starting of getVideoAddedInBatchesTxt method");
		logger.info("Ending of getVideoAddedInBatchesTxt method");

		return lblVideoAddedInBatches.getText();
	}

	public void clickOnBackInGroupInformation() {
		logger.info("Starting of clickOnBackInGroupInformation method");

		this.clickOnWebElement(btnBackInGroupInformation);

		logger.info("Ending of clickOnBackInGroupInformation method");
	}

	public void clickOnDeleteGroup() {
		logger.info("Starting of clickOnDeleteGroup method");

		try {
			this.lblDeleteGroup.click();
		} catch (Exception e) {
			this.clickOnWebElement(lblDeleteGroup);
		}

		logger.info("Ending of clickOnDeleteGroup method");
	}

	public String getDeleteGroupLabel() {
		logger.info("Starting of getDeleteGroupLabel method");
		logger.info("Ending of getDeleteGroupLabel method");

		return lblDeleteGroup.getText();
	}

	public String getDeleteGroupTxt() {
		logger.info("Starting of getDeleteGroupTxt method");

		this.explicitWait(msgDeleteGroup);

		logger.info("Ending of getDeleteGroupTxt method");

		return msgDeleteGroup.getText();
	}

	public String getHeaderDeleteConfirmationTxt() {
		logger.info("Starting of getHeaderDeleteConfirmationTxt method");
		logger.info("Ending of getHeaderDeleteConfirmationTxt method");

		this.explicitWait(lblHeaderDeleteConfirmation);

		return lblHeaderDeleteConfirmation.getText();
	}

	public void clickOnDeleteButton() {
		logger.info("Starting of clickOnDeleteButton method");

		this.btnDelete.click();

		logger.info("Ending of clickOnDeleteButton method");
	}

	public String getMessageTimeStampTxt() {
		logger.info("Starting of getLblMsgUpdatedTime method");

		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logger.info("Ending of getLblMsgUpdatedTime method");

		return lblMsgUpdatedTime.getText();
	}

	public String getDayTxt() {
		logger.info("Starting of getTodayTxt method");

		this.implicitWait(Duration.ofMinutes(10L));

		logger.info("Ending of getTodayTxt method");

		return lblDay.getText();
	}

	public boolean getChatHistoryTxt() {
		logger.info("Starting of getChatHistoryTxt method");

		this.implicitWait(Duration.ofMinutes(10L));
		logger.debug(lblDay.getText());

		logger.info("Ending of getChatHistoryTxt method");

		return lblDay.isDisplayed();
	}

	public void getYesterdayTxt() {
		logger.info("Starting of String getYesterdayTxt method");

		this.implicitWait(Duration.ofMinutes(5L));

		System.out.println("size" + lblActiveUserName.size());

		for (int i = 0; i < (lblActiveUserName.size()); i++) {
			System.out.println(lblActiveUserName.get(i).getText());
			if (lblActiveUserName.get(i).getText().contains("YESTERDAY")) {
				lblActiveUserName.get(i).click();
				break;
			} else {
				logger.debug("There are no yesterday conversation");
			}
		}
		logger.info("Starting of String getYesterdayTxt method");
	}

	public void clickOnRecepientLHSDateTxt() {
		logger.info("Starting of String getLHSDateTxt method");

		this.implicitWait(Duration.ofMinutes(5L));

		for (int i = 0; i < (lblDate.size()); i++) {
			System.out.println(lblDate.get(i).getText());
			if (lblDate.get(i).getText().matches("([0-9]{4})/([0-9]{2})/([0-9]{2})")) {
				lblDate.get(i).click();
				break;

			} else {
				logger.debug("There are no long days back chat");
			}
		}
		logger.info("Starting of String getLHSDateTxt method");
	}

	public String getLHSTimestamp(String userName) {
		logger.info("Starting of String lhsTimeStamp method");

		System.out.println("size" + lblActiveUserName.size());
		String lhsTimeStamp = null;
		for (int i = 0; i < (lblActiveUserName.size()); i++) {
			System.out.println(lblActiveUserName.get(i).getText());
			if (lblActiveUserName.get(i).getText().contains(userName)) {
				// this.clickOnWebElement(webElement);
				System.out.println("in if------------" + lblActiveUserName.get(i).getText());
				logger.debug("in if------------" + lblActiveUserName.get(i).getText());

				System.out.println(lblLHSTimeStamp.get(i).getText());
				lhsTimeStamp = lblLHSTimeStamp.get(i).getText();

			}
		}

		logger.info("Starting of String lhsTimeStamp method");
		return lhsTimeStamp;
	}

	public BufferedImage getImgGreenColor() {
		BufferedImage img = null;

		String data = imgGreenColor.getAttribute("src");

		String base64Image = data.split(",")[1];
		byte[] imageBytes = javax.xml.bind.DatatypeConverter.parseBase64Binary(base64Image);

		try {
			img = ImageIO.read(new ByteArrayInputStream(imageBytes));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return img;
	}

	public String getHeaderAlertMsg() {
		logger.info("Starting of getHeaderAlertMsg method");
		logger.info("Ending of getHeaderAlertMsg method");

		return lblHeaderAlertMsg.getText();
	}

	public boolean getActiveChatColor() {
		logger.info("Starting of getActiveChatColor method");
		logger.info("Ending of getActiveChatColor method");

		return imgGreenColor.isDisplayed();
	}

	/*
	 * public String getGreenColorDisplayed(String activeUserName) {
	 * logger.info("Starting of getGreenColorDisplayed method");
	 * 
	 * /* String hex = ""; for (WebElement webElement : lblListOfSenderNames) { if
	 * (webElement.getText().contains(activeUserName)) { String colorString =
	 * webElement.getCssValue("background-color"); hex =
	 * Color.fromString(colorString).asHex();
	 * System.out.println("**********************************************" + hex);
	 * break; } }
	 *
	 * 
	 * String hex = " "; WebElement webElement = null; WebElement textWebElement =
	 * null; Object[] webElementsArray = lblListOfSenderNames.toArray(); Object[]
	 * xPathArray = lblItemActiveDot.toArray();
	 * 
	 * for (int i = 0; i < lblListOfSenderNames.size(); i++) { webElement =
	 * (WebElement) webElementsArray[i]; textWebElement = (WebElement)
	 * xPathArray[i]; if (textWebElement.getText().contains(activeUserName)) {
	 * String colorString = textWebElement.getCssValue("background-color"); hex =
	 * Color.fromString(colorString).asHex();
	 * System.out.println("**********************************************" + hex);
	 * break;
	 * 
	 * }
	 * 
	 * logger.info("Starting of getGreenColorDisplayed method"); } return hex; }
	 */

	public boolean getListOfUsers() {
		logger.info("Starting of getListOfUsers method");

		boolean flag = true;
		for (WebElement user : lblListOfUsers) {

			if (user.isDisplayed() != true)
				flag = false;
		}

		logger.info("Ending of getListOfUsers method");

		return flag;
	}

	public boolean getGreenColorDisplayed(String activeUserName) {
		logger.info("Starting of getGreenColorDisplayed method");

		this.implicitWait(Duration.ofMinutes(5L));
		System.out.println("size" + lblActiveUserName.size());
		for (int i = 0; i < (lblActiveUserName.size()); i++) {

			System.out.println(lblActiveUserName.get(i).getText());
			if (lblActiveUserName.get(i).getText().contains(activeUserName)) {

				System.out.println("in if------------" + lblActiveUserName.get(i).getText());
				logger.debug("in if------------" + lblActiveUserName.get(i).getText());
				if ((lblActiveUserName.get(i) + "/../..//span//span[@class='Item_activeDot__2lLDe']") != null) {
					System.out.println("Green appear");

					return true;
				}
			}
			System.out.println("No Data found");
		}

		logger.info("Starting of getGreenColorDisplayed method");

		return false;
	}

	public boolean getNoGreenColorDisplayed() {
		logger.info("Starting of getNoGreenColorDisplayed method");

		for (int i = 0; i < (lblActiveUserName.size()); i++) {

			if ((lblActiveUserName.get(i) + greenColor) != null) {

				return true;
			}
		}

		logger.info("Starting of getNoGreenColorDisplayed method");

		return false;
	}

	public void clickOnDownloadButton() {
		logger.info("Starting of clickOnDownloadButton method");

		this.btnDownload.click();

		logger.info("Ending of clickOnDownloadButton method");
	}

	public boolean getDownloadButtonImage() {
		logger.info("Starting of getDownloadButtonImage method");
		logger.info("Ending of getDownloadButtonImage method");

		return btnDownload.isDisplayed();
	}

	public String getWeNeedParticipantsTxt() {
		logger.info("Starting of getWeNeedParticipantsTxt method");

		this.explicitWait(lblWeNeedParticipantsTxt);

		logger.info("Ending of getWeNeedParticipantsTxt method");

		return lblWeNeedParticipantsTxt.getText();
	}

	public void closeTab() {
		logger.info("Starting of closeTab method");

		ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());

		if (tabs.size() > 1) {
			driver.switchTo().window(tabs.get(1));
			driver.close();
			driver.switchTo().window(tabs.get(0));
		}

		logger.info("Ending of closeTab method");
	}

	public int geAttachmentNumberTxt() {
		logger.info("Starting of geAttachmentNumberTxt method");

		System.out.println(lblAttachmentNumber.getText());

		logger.info("Ending of geAttachmentNumberTxt method");
		int attachmentCount = Integer.parseInt(lblAttachmentNumber.getText());
		return attachmentCount;
	}

	public String getLongChatDay() {
		logger.info("Starting of getLongChatDay method");

		String longChatDay = lblDateAndDay.get(0).getText();

		logger.info("Ending of getLongChatDay method");

		return longChatDay;
	}

	public void clickOnProfile() {
		logger.info("Starting of clickOnProfile method");

		this.clickOnWebElement(lblUerProfile);
		this.lblProfile.click();

		logger.info("Ending of clickOnProfile method");
	}

	public void clickOnEditButton() {
		logger.info("Starting of clickOnEditButton method");

		this.clickOnWebElement(btnEdit);
		// this.btnEdit.click();

		logger.info("Ending of clickOnEditButton method");
	}

	public void setProfilePhote(String filePath) {
		logger.info("Starting of setProfilePhote method");

		this.lblUploadPhoto.click();
		this.etInputFile.sendKeys(filePath);
		this.closeOSWindow();

		logger.info("Starting of setProfilePhote method");

	}

	public List getDescendingOrder() {
		logger.info("Starting of getDescendingOrderOfLHSDayStatus method");

		List<String> listOfLHSDayStatus = new ArrayList<String>();
		List<String> strListTimeam = new ArrayList<String>();
		List<String> strListTimepm = new ArrayList<String>();
		List<String> strListYesterday = new ArrayList<String>();
		List<String> strListDate = new ArrayList<String>();

		// Condition for Different set of status of day chats

		for (int i = 1; i < lblDateOrTimeTxt.size(); i++) {
			if (lblDateOrTimeTxt.get(i).getText().endsWith("am"))
				strListTimeam.add(lblDateOrTimeTxt.get(i).getText());
			else if (lblDateOrTimeTxt.get(i).getText().endsWith("pm"))
				strListTimepm.add(lblDateOrTimeTxt.get(i).getText());
			else if (lblDateOrTimeTxt.get(i).getText().endsWith("DAY"))
				strListYesterday.add(lblDateOrTimeTxt.get(i).getText());
			else {
				strListDate.add(lblDateOrTimeTxt.get(i).getText().replace("/", "-"));

			}
		}

		// date formate which is in string
		LocalDate[] date = new LocalDate[strListDate.size()];
		Date[] dat = new Date[strListDate.size()];
		for (int i = 0; i < strListDate.size(); i++) {
			try {
				date[i] = LocalDate.parse(strListDate.get(i));
				dat[i] = Date.from(date[i].atStartOfDay(ZoneId.systemDefault()).toInstant());

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		// Descending order using sorting
		Collections.sort(strListTimeam, Collections.reverseOrder());
		Collections.sort(strListTimepm, Collections.reverseOrder());
		Collections.sort(strListYesterday);
		Arrays.sort(date, Collections.reverseOrder());

		// Adding to the list foor asserting the value
		for (String str : strListTimeam) {
			listOfLHSDayStatus.add(str);
		}

		for (String str : strListTimepm) {
			listOfLHSDayStatus.add(str);
		}

		for (String str : strListYesterday) {
			listOfLHSDayStatus.add(str);
		}

		for (Date str : dat) {
			// System.out.println(str.getYear()+"/"+str.getMonthValue()+"/"+str.getDayOfMonth());
			SimpleDateFormat dateTimeFormatter = new SimpleDateFormat("YYYY/MM/dd");
			dateTimeFormatter.format(str);

			listOfLHSDayStatus.add(dateTimeFormatter.format(str));
		}
		logger.info("Ending of getDescendingOrderOfLHSDayStatus method");

		return listOfLHSDayStatus;

	}

	public List getDescendingOrderDayStatusOfLHS() {
		logger.info("Starting of getDescendingOrderDayStatusOfLHS method");

		List<String> listOfLHSDayStatus = new ArrayList<String>();

		for (int i = 1; i < lblDateOrTimeTxt.size(); i++) {
			listOfLHSDayStatus.add(lblDateOrTimeTxt.get(i).getText());
		}

		logger.info("Ending of getDescendingOrderDayStatusOfLHS method");

		return listOfLHSDayStatus;
	}

}
