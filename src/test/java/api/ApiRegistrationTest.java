package api;

import org.junit.jupiter.api.Test;

public class ApiRegistrationTest extends ApiBase {

	@Test
	public void apiUniqueRegistrationPositiveTest() {
		apiRegistration.apiUniqueRegistration(registrationPage);
	}

	@Test
	public void apiDoubleUniqueRegistrationNegativeTest() {
		apiRegistration.apiUniqueRegistration(registrationPage);
		apiRegistration.apiDoubleUniqueRegistration(registrationPage);
	}
}
