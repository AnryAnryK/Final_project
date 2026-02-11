package api;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import pojo.RegistrationPage;

public class ApiBase {


	@BeforeEach
	public void setUp() {
		RestAssured.baseURI = "https://qa-desk.stand.praktikum-services.ru/";
	}

	ApiRegistration apiRegistration = new ApiRegistration();
	RegistrationPage registrationPage = new RegistrationPage();
}
