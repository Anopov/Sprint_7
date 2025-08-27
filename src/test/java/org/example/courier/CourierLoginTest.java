package org.example.courier;

import io.restassured.response.ValidatableResponse;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.*;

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

    @Disabled
    @Test
    @DisplayName("Ошибка авторизации. Отсутствует пароль")
    public void loginFailedEmptyPassword() {
        Credentials credentials = Credentials.from(courier);
        credentials.setPassword(null);
        ValidatableResponse emptyPassword = client.login(credentials);
        check.loginFailedBadRequest(emptyPassword);
    }


    @Test
    @DisplayName("Ошибка авторизации. Отсутствует логин")
    public void loginFailedEmptyLogin() {
        Credentials credentials = Credentials.from(courier);
        credentials.setLogin(null);
        ValidatableResponse emptyPassword = client.login(credentials);
        check.loginFailedBadRequest(emptyPassword);
    }

    @Test
    @DisplayName("Ошибка авторизации. Некорректный пароль")
    public void loginFailedInvalidPassword() {
        Credentials credentials = Credentials.from(courier);
        credentials.setPassword(RandomStringUtils.randomAlphanumeric(10));
        ValidatableResponse invalidPassword = client.login(credentials);
        check.loginFailedNotFoundClient(invalidPassword);
    }

    @Test
    @DisplayName("Ошибка авторизации. Некорректный логин")
    public void loginFailedInvalidLogin() {
        Credentials credentials = Credentials.from(courier);
        credentials.setLogin(RandomStringUtils.randomAlphanumeric(10));
        ValidatableResponse invalidPassword = client.login(credentials);
        check.loginFailedNotFoundClient(invalidPassword);
    }

    @Test
    @DisplayName("Ошибка авторизации. Курьер не найден")
    public void loginFailedCourierNotFound() {
        Credentials credentials = Credentials.from(courier);
        credentials.setLogin(RandomStringUtils.randomAlphanumeric(10));
        credentials.setPassword(RandomStringUtils.randomAlphanumeric(10));
        ValidatableResponse courierNotFound = client.login(credentials);
        check.loginFailedNotFoundClient(courierNotFound);
    }
}
