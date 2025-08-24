package org.example.courier;

import io.restassured.response.ValidatableResponse;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.*;

import java.util.Map;

public class CourierLoginTest {

    private final CourierGenerator generator = new CourierGenerator();
    private final CourierClient client = new CourierClient();
    private final CourierAssertions check = new CourierAssertions();
    private Courier courier;
    private int courierId;

    @BeforeEach
    public void createCourier() {
        courier = generator.random();
        ValidatableResponse creationResponse = client.create(courier);
        check.createdSuccessfully(creationResponse);
    }

    @AfterEach
    public void deleteCourier() {
        if (courierId > 0) {
            ValidatableResponse response = client.delete(courierId);
            check.deletedSuccessfully(response);
        }
    }

    @Test
    @DisplayName("Проверка успешной авторизации")
    public void loginSuccess() {
        ValidatableResponse loginResponse = client.login(Credentials.from(courier));
        courierId = check.loggedInSuccessfully(loginResponse);
    }

    @Test
    @Disabled
    @DisplayName("Ошибка авторизации. Отсутствуют обязательные поля")
    public void loginFailed() {
        ValidatableResponse emptyPassword = client.login(Map.of("login", courier.getLogin()));
        check.loginFailedBadRequest(emptyPassword);

        ValidatableResponse emptyLogin = client.login(Map.of("password", courier.getPassword()));
        check.loginFailedBadRequest(emptyLogin);
    }

    @Test
    @DisplayName("Ошибка авторизации. Некорректные значения")
    public void loginFailedInvalidCreds() {
        ValidatableResponse invalidPassword = client.login(Map.of("login", courier.getLogin(), "password", RandomStringUtils.randomAlphanumeric(10)));
        check.loginFailedNotFoundClient(invalidPassword);

        ValidatableResponse invalidLogin = client.login(Map.of("login", RandomStringUtils.randomAlphanumeric(10),"password", courier.getPassword()));
        check.loginFailedNotFoundClient(invalidLogin);
    }

    @Test
    @DisplayName("Ошибка авторизации. Курьер не найден")
    public void loginFailedCourierNotFound() {
        ValidatableResponse courierNotFound = client.login(Map.of("login", RandomStringUtils.randomAlphanumeric(10), "password", RandomStringUtils.randomAlphanumeric(10)));
        check.loginFailedNotFoundClient(courierNotFound);
    }
}
