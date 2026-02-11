package ui;

import api.ApiBase;
import api.ApiRegistration;
import com.codeborne.selenide.Configuration;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import pojo.RegistrationPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;


public class UiBase extends ApiBase {
	public String registeredEmail;
	public String registeredPassword;


	@BeforeEach
	public void setUp() {
		Configuration.browserSize = "1920x1080";
		Configuration.pageLoadStrategy = "eager";
		Configuration.downloadsFolder = "path/to/downloads/folder";
//		Configuration.headless = true;
/*headless-режим без отображения UI браузера и всех производных, т.к. во время UI-тестов при попытке загрузки файла
(метод void addFoto1Button() в class PostingPage) всегда открывается окно загрузки и НЕ закрывается до конца тестов
(т.е. тесты проходят всегда успешно, но с этим открытым окном, поэтому в headless-режиме это может смотреться лучше,
поэтому оставляю его здесь), если захотите им воспользоваться просто раскомментируйте 24 строчку кода */

		RestAssured.baseURI = "https://qa-desk.stand.praktikum-services.ru/";

		RegistrationPage registrationPage = new RegistrationPage();
		registeredEmail = registrationPage.email;
		registeredPassword = registrationPage.password;

		ApiRegistration apiRegistration = new ApiRegistration();

		apiRegistration.apiUniqueRegistration(registrationPage);

		open("https://qa-desk.stand.praktikum-services.ru/");
	}

	@AfterEach
	public void tearDown() {
		closeWebDriver();
	}
}
