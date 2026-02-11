package pojo;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.io.File;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Selenide.$;

public class PostingPage {

	// локатор 1-й кнопки Добавить фото
//	private By addFoto1Button = By.xpath("(.//*[@class='plusButton'])[1]");  // этот локатор работает !!!

	private By addFoto1Button = By.xpath("(//button[@class='upload_upload__skfWd' and @type='button'])[1]");
//	private By addFoto1Button = By.xpath("//input[@type='file' and @name='img1']");
//	private By addFoto1Button = By.xpath(".//*[@type='file' and @name='img1']");
//	private By addFoto1Button = By.xpath("(.//*[@class='upload_input__1FS6R'])[1]");

	// локатор для загрузки фото по 1-й кнопке Добавить фото
	private By uploadFoto1 = By.xpath(".//*[@type='file' and @name='img1']");

	// локатор 2-й кнопки Добавить фото
	private By addFoto2Button = By.xpath("(.//*[@class='upload_input__1FS6R'])[2]");

	// локатор 3-й кнопки Добавить фото
	private By addFoto3Button = By.xpath("(.//*[@class='upload_input__1FS6R'])[3]");

	// локатор строки Название
	private By nameString = By.xpath(".//*[@placeholder='Название']");

	// локатор Состояние товара - Новый
	private By conditionGoodsNewLabel = By.xpath(".//*[@class='h2' and text()='Новый']");

	// локатор Состояние товара - Б/У
	private By conditionGoodsUsedLabel = By.xpath(".//*[@class='h2' and text()='Б/У']");

	// локатор раскрытия списка выбора категорий товаров (изначально видно Авто)
	private By dropDownChooseCategoryProduct = By.xpath("(.//*[@class='dropDownMenu_arrowDown__pfGL1 dropDownMenu_noDefault__wSKsP'])[1]");

	// локатор выбора из списка товаров (изначально видно Авто) с [1]-Авто, [2]-Книги, [3]-Садоводство, [4]-Хобби, [5]-Технологии
	private By chooseCategoryProduct = By.xpath("(.//*[@class='dropDownMenu_btn__o8ARs dropDownMenu_noDefault__wSKsP'])[3]");

	// локатор выбранной категории из списка выбора категорий товаров (изначально видно Авто, мы проверяем здесь [3]-Садоводство)
	private By checkCategoryProduct = By.xpath(".//*[@name='category' and @value='Садоводство']");

	// локатор раскрытия списка выбора города (изначально видно Москва)
	private By dropDownChooseCity = By.xpath("(.//*[@class='dropDownMenu_arrowDown__pfGL1 dropDownMenu_noDefault__wSKsP'])[2]");

	// локатор выбора из списка города (изначально видно Москва) с [6]-Москва, [7]-Санкт-Петербург, [8]-Новосибирск, [9]-Екатеринбург, [10]-Нижний Новгород, [11]-Казань
	private By chooseCity = By.xpath("(.//*[@class='dropDownMenu_btn__o8ARs dropDownMenu_noDefault__wSKsP'])[9]");

	// локатор выбранного города из списка выбора городов (изначально видно Авто, мы проверяем здесь [9]-Екатеринбург)
	private By checkCity = By.xpath(".//*[@name='city' and @value='Екатеринбург']");

	// локатор поля Описание товара
	private By descriptionProductString = By.xpath(".//*[@placeholder='Описание товара']");

	// локатор поля Стоимость
	private By priceString = By.xpath(".//*[@placeholder='Стоимость']");

	// локатор кнопки Опубликовать
	private By publishButton = By.xpath("(.//*[@class='buttonPrimary inButtonText undefined inButtonText'])[2]");
//	private By publishButton = By.xpath(".//*[@type='submit' and text()='Опубликовать']");


	@Step("нажать на 1-ю кнопку Добавить фото")
	public void clickAddFoto1Button() {
		$(addFoto1Button).click();
	}

	@Step("загрузить файл после нажания на 1-ю кнопку Добавить фото")
	public void addFoto1Button() {
		$(uploadFoto1).uploadFile(new File("src/test/resources/enot.webp"));
	}

	@Step("нажать на 2-ю кнопку Добавить фото")
	public void clickAddFoto2Button() {
		$(addFoto2Button).click();
	}

	@Step("нажать на 3-ю кнопку Добавить фото")
	public void clickAddFoto3Button() {
		$(addFoto3Button).click();
	}

	@Step("нажать строку Название")
	public void clickNameString() {
		$(nameString).click();
	}

	@Step("ввести данные в строку Название")
	public void setNameString() {
		$(nameString).setValue("Вкусная груша");
	}

	@Step("ввести данные в строку Название")
	public void setEditNameString() {
		$(nameString).setValue("Вкусная груша 2");
	}

	@Step("нажать на Состояние товара - Новый")
	public void clickConditionGoodsNewLabel() {
		$(conditionGoodsNewLabel).click();
	}

	@Step("нажать на Состояние товара - Б/У")
	public void clickConditionGoodsUsedLabel() {
		$(conditionGoodsUsedLabel).click();
	}

	@Step("раскрытие списка выбора товара из списка выбора товаров (изначально видно Авто)")
	public void clickDropDownChooseCategoryProduct() {
		$(dropDownChooseCategoryProduct).click();
	}

	@Step("выбор товара из списка выбора товаров (изначально видно Авто)")
	public void setDropDownChooseCategoryProduct() {
		$(chooseCategoryProduct).click();
		$(checkCategoryProduct).shouldHave(value("Садоводство"));
	}

	@Step("раскрытие списка выбора города из списка выбора городов (изначально видно Москва)")
	public void clickDropDownChooseCity() {
		$(dropDownChooseCity).click();
	}

	@Step("выбор города  из списка выбора городов (изначально видно Москва)")
	public void setDropDownChooseChooseCity() {
		$(chooseCity).click();
		$(checkCity).shouldHave(value("Екатеринбург"));
	}

	@Step("ввод информации в поле Описание товара")
	public void fillDescriptionProductString() {
		$(descriptionProductString).setValue("Енотам нравятся Вкусные груши");
	}

	@Step("ввод данных в поле Стоимость")
	public void fillPriceString() {
		$(priceString).setValue("102");
	}

	@Step("нажать на кнопку Опубликовать")
	public void clickPublishButton() {
		$(publishButton).click();
	}
}
