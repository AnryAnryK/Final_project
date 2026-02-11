package ui;

import org.junit.jupiter.api.Test;
import pojo.EnterPage;
import pojo.MainPage;
import pojo.PostingPage;
import static com.codeborne.selenide.Selenide.sleep;

public class UiTests extends UiBase {

	MainPage mainPage = new MainPage();
	PostingPage postingPage = new PostingPage();

	@Test
	public void uIAuthorization() {
		EnterPage enterPage = new EnterPage(registeredEmail, registeredPassword);
		enterPage.authorisationProcess();
	}

	@Test
	public void uIAddPosting() {
		EnterPage enterPage = new EnterPage(registeredEmail, registeredPassword);
		enterPage.authorisationProcess();
		enterPage.publishingProcess();

		mainPage.clickToFindString();

		postingPage.clickDropDownChooseCategoryProduct();
		postingPage.setDropDownChooseCategoryProduct();
		postingPage.clickDropDownChooseCity();
		postingPage.setDropDownChooseChooseCity();

		mainPage.clickToApplyButton();
		mainPage.checkToApplyButton();
	}

	@Test
	public void uIEditAddPosting() {
		EnterPage enterPage = new EnterPage(registeredEmail, registeredPassword);
		enterPage.authorisationProcess();
		enterPage.publishingProcess();

		mainPage.clickPersonalCabinetButton();
		mainPage.checkPersonalCabinetIsActive();
		mainPage.clickEditButtonFirstPostedNotificationButton();

		postingPage.clickNameString();
		postingPage.setEditNameString();
		postingPage.clickPublishButton();

		mainPage.clickToFindString();
		mainPage.clickToFindStringAfterEditNamePosting();
		mainPage.clickToApplyButton();
		mainPage.checkToApplyButtonAfterEditNamePosting();
	}
}
