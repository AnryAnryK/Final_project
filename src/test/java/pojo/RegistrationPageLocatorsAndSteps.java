package pojo;

import com.github.javafaker.Faker;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationPageLocatorsAndSteps {

	WebDriver driver = new ChromeDriver();

	Faker faker = new Faker();

	public String email;  // email@1.com
	// public String password;  //	email@1
	public String passwordFaker = faker.internet().password();


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasswordFaker() {
		return passwordFaker;
	}

	public void setPasswordFaker(String passwordFaker) {
		this.passwordFaker = passwordFaker;
	}

	// для регистрации локатор строки Введите Email
	private By emailStringForRegistration = By.xpath(".//*[@placeholder='Введите Email']");

	// для регистрации локатор строки Пароль
	private By passwordStringForRegistration = By.xpath(".//*[@placeholder='Пароль']");

	// для регистрации локатор строки Повторите пароль
	private By repeatPasswordStringForRegistration = By.xpath(".//*[@placeholder='Повторите пароль']");

	// при попытке повторной регистрации локатор окна с текстом - Ошибка
	private By errorPostingAfterDoubleRegistration = By.xpath(".//span[text()='Ошибка']");


	public RegistrationPageLocatorsAndSteps(String email, String password) {
		this.email = email;
		this.passwordFaker = password;  // тут вопрос !!!!!!!!!!!!!!!!!!!!!
	}

	public RegistrationPageLocatorsAndSteps() {
	}

	@Step("для регистрации ввести данные в строку Введите Email")
	public void setEmailStringForRegistration() {
		driver.findElement(emailStringForRegistration).sendKeys(faker.internet().emailAddress());
	}

	@Step("для регистрации ввести данные в строку Пароль")
	public void setPasswordStringForRegistration() {
		//String password = faker.internet().password();
		driver.findElement(passwordStringForRegistration).sendKeys(passwordFaker);
	}

	@Step("для регистрации ввести данные в строку Повторите пароль")
	// не работает (Faker разными данными заполняет строки "Пароль" и "Повторите пароль")
	public void setRepeatPasswordStringForRegistration() {
		//String password = faker.internet().password();
		driver.findElement(repeatPasswordStringForRegistration).sendKeys(passwordFaker);
	}

	@Step("проверка сообщения об ошибке при попытке повторной регистрации с дублирующимися данными")
	public void checkErrorPostingAfterDoubleRegistration() {
		String actualResult = String.valueOf(driver.findElement(errorPostingAfterDoubleRegistration).getText());
		assertEquals("Ошибка", actualResult);
	}
}
