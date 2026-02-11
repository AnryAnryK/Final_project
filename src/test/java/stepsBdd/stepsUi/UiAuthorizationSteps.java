package stepsBdd.stepsUi;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import pojo.EnterPage;
import pojo.MainPage;
import stepsBdd.stepsApi.ApiRegistrationSteps;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class UiAuthorizationSteps {

	MainPage mainPage = new MainPage();

	@After
	public void dearDown(){
		closeWebDriver();
	}

	@Дано("ui-ресурс для авторизации пользователей")
	public void uiРесурсДляАвторизацииПользователей() {
		Configuration.browserSize = "1920x1080";
		Configuration.downloadsFolder = "path/to/downloads/folder";
		open("https://qa-desk.stand.praktikum-services.ru/");
	}

	@Когда("нажать на кнопку Вход и регистрация")
	public void нажатьНаКнопкуВходИРегистрация() {
		MainPage mainPage = new MainPage();
		mainPage.clickEnterAndRegistrationButton();
	}

	@И("ввести уникальный email и password, созданные при регистрации и нажать на кнопку Войти")
	public void ввестиУникальныйEmailИPasswordСозданныеПриРегистрацииИНажатьНаКнопкуВойти() {
		EnterPage enterPage = new EnterPage(ApiRegistrationSteps.registeredEmail, ApiRegistrationSteps.registeredPassword);
		enterPage.setEmailString();
		enterPage.setPasswordString();
		enterPage.clickEnterString();
	}


	@Тогда("успешная Авторизация пользователя - появилась кнопка Выйти")
	public void успешнаяАвторизацияПользователяПоявиласьКнопкаВыйти() {
		mainPage.checkPersonalCabinetIsAvailable();
	}
}
