package stepsBdd.stepsUi;

import io.cucumber.java.After;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import pojo.MainPage;
import pojo.PostingPage;
import ui.UiBase;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class UiPublishingSteps {

	public String email;
	public String password;

	MainPage mainPage = new MainPage();
	PostingPage postingPage = new PostingPage();


	@After
	public void dearDown(){
		closeWebDriver();
	}

	@Дано("Пользователь авторизован")
	public void пользовательАвторизован() {
		mainPage.checkPersonalCabinetIsAvailable();
	}

	@Когда("Нажать на кнопку Разместить объявление")
	public void нажатьНаКнопкуРазместитьОбъявление() {
		mainPage.clickPostNotificationButton();
	}

	@И("Нажать на кнопку Добавить Фото 1 и Загрузить Фото 1")
	public void нажатьНаКнопкуДобавитьФото1иЗагрузитьФото1() {
		postingPage.clickAddFoto1Button();
		postingPage.addFoto1Button();
	}

	@И("Нажать на кнопку Название и ввести Название")
	public void нажатьНаКнопкуНазваниеИВвестиНазвание() {
		postingPage.clickNameString();
		postingPage.setNameString();
	}

	@И("Нажать на кнопку Переключатель Состояния Товара и выбрать Состояние Товара")
	public void нажатьНаКнопкуПереключательСостоянияТовараИВыбратьСостояниеТовара() {
		postingPage.clickDropDownChooseCategoryProduct();
		postingPage.setDropDownChooseCategoryProduct();
	}

	@И("Нажать на кнопку Выбора Города и выбрать Нужный Город")
	public void нажатьНаКнопкуВыбораГородаИвыбратьНужныйГород() {
		postingPage.clickDropDownChooseCity();
		postingPage.setDropDownChooseChooseCity();
	}

	@И("Нажать на поле Описание товара и заполнить его данными")
	public void нажатьНаПолеОписаниеТовараИЗаполнитьЕгоДанными() {
		postingPage.fillDescriptionProductString();
	}

	@И("Нажать на поле Стоимость и заполнить его данными")
	public void нажатьНаПолеСтоимостьИЗаполнитьЕгоДанными() {
		postingPage.fillPriceString();
	}

	@И("Нажать на кнопку Опубликовать")
	public void нажатьНаКнопкуОпубликовать() {
		postingPage.clickPublishButton();
	}

	@И("Ввести в поисковую строку название созданного Объявления")
	public void ввестиВПоисковуюСтрокуНазваниеСозданногоОбъявления() {
		mainPage.clickToFindString();
	}

	@И("Выбрать из Списка выбора товара искомый товар")
	public void выбратьИзСпискаВыбораТовараИскомыйТовар() {
		postingPage.clickDropDownChooseCategoryProduct();
		postingPage.setDropDownChooseCategoryProduct();
	}

	@И("Выбрать искомый город из списка выбора городов")
	public void выбратьИскомыйГородИзСпискаВыбораГородов() {
		postingPage.clickDropDownChooseCity();
		postingPage.setDropDownChooseChooseCity();
	}

	@Тогда("Нажать на кнопку Применить и увидеть свое Объявление")
	public void нажатьНаКнопкуПрименитьИУвидетьСвоеОбъявление() {
		mainPage.clickToApplyButton();
		mainPage.checkToApplyButton();
	}
}
