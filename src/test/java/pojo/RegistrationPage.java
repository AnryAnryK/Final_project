package pojo;

import com.github.javafaker.Faker;

import java.util.Locale;

public class RegistrationPage {

	public String email;
	public String password;


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public RegistrationPage(String email, String password) {
		this.email = email;
		this.password = password;
	}

	public RegistrationPage() {
		Faker faker = new Faker(new Locale("ru_RU"));
		this.email = faker.internet().emailAddress();
		this.password = faker.internet().password();
	}
}
