package api;

import io.qameta.allure.Step;
import pojo.RegistrationPage;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ApiRegistration {

	String access_token;

	@Step("Успешная регистрация с уникальным email")
	public void apiUniqueRegistration(RegistrationPage registrationPage) {
		given()
				.header("Content-type", "application/json")
				.log().all()
				.body(registrationPage)
				.when()
				.post("api/signup")
				.then()
				.log().all()
				.assertThat().statusCode(201)
				.assertThat().body("access_token", notNullValue())
				.extract()
				.path("access_token");
	}

	@Step("Попытка зарегистрироваться повторно")
	public void apiDoubleUniqueRegistration(RegistrationPage registrationPage) {
		given()
				.header("Content-type", "application/json")
				.log().all()
				.body(registrationPage)
				.when()
				.post("https://qa-desk.stand.praktikum-services.ru/api/signup")
				.then()
				.log().all()
				.assertThat().statusCode(400)
				.assertThat().body("message", equalTo("Почта уже используется"));
	}
}
