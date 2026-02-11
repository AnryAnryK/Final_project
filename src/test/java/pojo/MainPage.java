package pojo;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class MainPage {

	// локатор кнопки Вход и регистрация
	private By enterAndRegistrationButton = By.xpath("(.//*[@class='buttonSecondary inButtonText undefined inButtonText'])[1]");

	// локатор кнопки Разместить объявление
	private By postNotificationButton = By.xpath(".//*[@type='button' and text()='Разместить объявление']");

	// локатор кнопки Профиля Юзера
	private By userProfileButton = By.xpath(".//*[@class='circleSmall']");

	// локатор кнопки Выйти (появляется после Входа в Профиль)
	private By userProfileExitButton = By.xpath(".//*[@type='button' and text()='Выйти']");

	// локатор поисковой строки
	private By toFindString = By.xpath(".//*[@placeholder='Я хочу купить...']");

	// локатор кнопки Применить
	private By toApplyButton = By.xpath(".//*[@type='submit' and text()='Применить']");

	// локатор размещенного объявления поиска этого созданного Объявления по указанным параметрам и нажатия кнопки Применить (в нашем случае поиск по Названию объявления Вкусная груша
	private By firstPostedNotificationThroughTheSearchBarLocator = By.xpath(".//*[@class='h2' and text()='Вкусная груша']");

	// локатор размещенного объявления поиска этого созданного Объявления по указанным параметрам и нажатия кнопки Применить (в нашем случае поиск по Названию объявления Вкусная груша
	private By firstPostedNotificationAfterEditNamePostingThroughTheSearchBarLocator = By.xpath(".//*[@class='h2' and text()='Вкусная груша 2']");

	// локатор входа в Личный кабинет
	private By personalCabinetLocator = By.xpath(".//*[@class='circleSmall']");

	// локатор подтверждения входа в Личный кабинет (видна фраза Избранные объявления)
	private By personalCabinetIsActiveLocator = By.xpath(".//*[@class='h1' and text()='Избранные объявления']");

	// локатор 1-го размещённого объявления (при входе в Личный кабинет, т.е. смотрим внутри Личного кабинета)
	private By firstPostedNotificationLocator = By.xpath(".//*[@class='picture' and @src='notstirng']");

	// локатор кнопки редактирования 1-го размещённого объявления (при входе в Личный кабинет, т.е. смотрим внутри Личного кабинета)
	private By editButtonFirstPostedNotification = By.xpath("(.//*[@class='editButton' and @type='button'])[1]");
	//	private By editButtonFirstPostedNotification = By.xpath("(.//*[@class='editButton'])[1]");

	// локатор кнопки Сохранить изменения в Мой профиль (при входе в Личный кабинет, т.е. смотрим внутри Личного кабинета)
	private By saveChangesButtonFirstPostedNotification = By.xpath(".//*[@type='submit' and text()='Сохранить изменения']");


	@Step("нажать на кнопку Вход и регистрация")
	public void clickEnterAndRegistrationButton() {
		$(enterAndRegistrationButton).click();
	}

	@Step("нажать на кнопку Разместить объявление")
	public void clickPostNotificationButton() {
		$(postNotificationButton).click();
	}

	@Step("нажать на кнопку Профиль Юзера")
	public void clickUserProfileButton() {
		$(userProfileButton).click();
	}

	@Step("проверка входа в Профиль Юзера - виден текст Выйти")
	public void checkPersonalCabinetIsAvailable() {
		$(userProfileExitButton).shouldHave(text("Выйти"));
	}

	@Step("нажать на кнопку выйти - выходи из Профиля Юзера")
	public void clickUserProfileExitButton() {
		$(userProfileExitButton).click();
	}

	@Step("ввести в поисковую строку название созданного Объявления")
	public void clickToFindString() {
		$(toFindString).setValue("Вкусная груша");
	}

	@Step("ввести в поисковую строку название отредактированного Объявления")
	public void clickToFindStringAfterEditNamePosting() {
		$(toFindString).setValue("Вкусная груша 2");
	}

	@Step("нажать на кнопку Применить - для поиска созданного Объявления по указанным параметрам")
	public void clickToApplyButton() {
		$(toApplyButton).click();
	}

	@Step("поиск созданного Объявления")
	public void checkToApplyButton() {
		$(firstPostedNotificationThroughTheSearchBarLocator).shouldHave(text("Вкусная груша"));
	}

	@Step("поиск отредактированного Объявления")
	public void checkToApplyButtonAfterEditNamePosting() {
		$(firstPostedNotificationAfterEditNamePostingThroughTheSearchBarLocator).shouldHave(text("Вкусная груша 2"));
	}

	@Step("нажать на кнопку входа в Личный кабинет")
	public void clickPersonalCabinetButton() {
		$(personalCabinetLocator).scrollTo().shouldBe(visible, Duration.ofSeconds(10)).scrollTo().click();
	}

	@Step("проверка подтверждения входа в Личный кабинет (видна фраза Избранные объявления)")
	public void checkPersonalCabinetIsActive() {
		$(personalCabinetIsActiveLocator)
				.scrollTo()
				.shouldBe(visible, Duration.ofSeconds(10))
				.scrollTo()
				.shouldHave(text("Избранные объявления"));
	}

	@Step("нажать на кнопку редактирования 1-го размещённого объявления в Личном кабинете")
	public void clickEditButtonFirstPostedNotificationButton() {
		$(editButtonFirstPostedNotification)
				.shouldBe(visible, Duration.ofSeconds(10))
				.shouldBe(enabled)
				.scrollTo()
				.click();
	}
}
