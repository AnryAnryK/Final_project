package stepsBdd.stepsApi;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import pojo.RegistrationPage;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ApiRegistrationSteps {

	RegistrationPage registrationPage;
	Response response;

	public static String registeredEmail;
	public static String registeredPassword;

	static {
		RestAssured.baseURI = "https://qa-desk.stand.praktikum-services.ru/";
	}

	@Дано("АПИ-ресурс для регистрации пользователей")
	public void апиРесурсДляРегистрацииПользователей() {

		registrationPage = new RegistrationPage();
		registeredEmail = registrationPage.email;
		registeredPassword = registrationPage.password;
	}

	@Когда("пользователь вводит уникальный email и password")
	public void пользовательВводитУникальныйEmailИPassword() {
		response = given()
				.header("Content-type", "application/json")
				.log().all()
				.body(registrationPage)
				.when()
				.post("api/signup")
				.then()
				.log().all()
				.extract().response();
	}

	@Когда("пользователь вводит тот же email повторно и password")
	public void пользовательВводитТотЖеEmailПовторноИPassword() {
		response = given()
				.header("Content-type", "application/json")
				.log().all()
				.body(registrationPage)
				.when()
				.post("api/signup")
				.then()
				.log().all()
				.extract().response();
	}

	@Тогда("успешная регистрация пользователя")
	public void успешнаяРегистрацияПользователя() {
		response.then()
				.statusCode(201)
				.assertThat().body("access_token", notNullValue());
	}

	@Тогда("неуспешная регистрация пользователя")
	public void неуспешнаяРегистрацияПользователя() {
		response.then()
				.statusCode(400)
				.assertThat().body("message", equalTo("Почта уже используется"));
	}
}
