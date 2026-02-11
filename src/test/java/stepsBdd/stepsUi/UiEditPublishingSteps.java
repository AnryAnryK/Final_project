package stepsBdd.stepsUi;

import io.cucumber.java.After;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import pojo.MainPage;
import pojo.PostingPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class UiEditPublishingSteps {

	public String email;
	public String password;

	MainPage mainPage = new MainPage();
	PostingPage postingPage = new PostingPage();


//	@After
//	public void dearDown() {
//		closeWebDriver();
//	}


	@Дано("Произведен вход в Личный кабинет")
	public void произведенВходВЛичныйКабинет() {
		mainPage.clickPersonalCabinetButton();
		mainPage.checkPersonalCabinetIsActive();
	}
	@Когда("Нажать на кнопку редактирования первого размещённого объявления в Личном кабинете")
	public void нажатьНаКнопкуРедактированияПервогоРазмещённогоОбъявленияВЛичномКабинете() {
		mainPage.clickEditButtonFirstPostedNotificationButton();
	}

	@И("Меняем название Объявления и публикуем Объявление с новым названием")
	public void меняемНазваниеОбъявленияИПубликуемОбъявлениеСНовымНазванием() {
		postingPage.clickNameString();
		postingPage.setEditNameString();
		postingPage.clickPublishButton();
	}
	@Тогда("Находим измененное Объявление в поисковой строке и проверяем наличие изменений")
	public void находимИзмененноеОбъявлениеВПоисковойСтрокеИПроверяемНаличиеИзменений() {
		mainPage.clickToFindString();
		mainPage.clickToFindStringAfterEditNamePosting();
		mainPage.clickToApplyButton();
		mainPage.checkToApplyButtonAfterEditNamePosting();
	}
}
