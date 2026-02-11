package pojo;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class EnterPage {

	public String email;
	public String password;

	PostingPage postingPage = new PostingPage();

	public EnterPage(String email, String password) {
		this.email = email;
		this.password = password;
	}

	// локатор строки Введите Email
	private By emailStringForEnter = By.xpath(".//*[@placeholder='Введите Email']");

	// локатор строки Пароль
	private By passwordStringForEnter = By.xpath(".//*[@placeholder='Пароль']");

	// локатор кнопки Войти
	private By enterButton = By.xpath(".//*[@type='submit' and text()='Войти']");

	// локатор кнопки Нет аккаунта
	private By noAccountButton = By.xpath(".//*[@type='button' and text()='Нет аккаунта']");


	@Step("для Логина в систему ввести данные в строку Введите Email")
	public void setEmailString() {
		$(emailStringForEnter).setValue(email);
	}

	@Step("для Логина в систему ввести данные в строку Пароль")
	public void setPasswordString() {
		$(passwordStringForEnter).setValue(password);
	}

	@Step("нажать на кнопку Войти")
	public void clickEnterString() {
		$(enterButton).click();
	}

	@Step("нажать на кнопку Нет аккаунта")
	public void clickNoAccountButton() {
		$(noAccountButton).click();
	}

	@Step("процесс Авторизация вынесен в отдельный метод для удобства использования в тестах")
	public void authorisationProcess() {
		MainPage mainPage = new MainPage();
		mainPage.clickEnterAndRegistrationButton();
		EnterPage enterPage = new EnterPage(email, password);
		enterPage.setEmailString();
		enterPage.setPasswordString();
		enterPage.clickEnterString();
		mainPage.checkPersonalCabinetIsAvailable();
	}

	@Step("процесс Публикации объявления в отдельный метод для удобства использования в тестах")
	public void publishingProcess() {
		MainPage mainPage = new MainPage();
		mainPage.clickPostNotificationButton();

		postingPage.clickAddFoto1Button();
		postingPage.addFoto1Button();
		postingPage.clickNameString();
		postingPage.setNameString();
		postingPage.clickConditionGoodsUsedLabel();
		postingPage.clickDropDownChooseCategoryProduct();
		postingPage.setDropDownChooseCategoryProduct();
		postingPage.clickDropDownChooseCity();
		postingPage.setDropDownChooseChooseCity();
		postingPage.fillDescriptionProductString();
		postingPage.fillPriceString();
		postingPage.clickPublishButton();
	}
}
