package org.example.courier;

import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


public class CourierCreateTest {

    private final CourierGenerator generator = new CourierGenerator();
    private final CourierClient client = new CourierClient();
    private final CourierAssertions check = new CourierAssertions();
    private Courier courier = generator.random();
    private int courierId;

    @AfterEach
    public void deleteCourier() {
        ValidatableResponse login = client.login(Credentials.from(courier));
        try {
            courierId = check.loggedInSuccessfully(login);
        } catch (AssertionError e) {
            System.out.println("Ошибка при авторизации: " + e.getMessage());
        }
        if (courierId > 0) {
            ValidatableResponse response = client.delete(courierId);
            check.deletedSuccessfully(response);
        }
    }

    @Test
    @DisplayName("Успешное создание курьера")
    public void createCourier() {
        ValidatableResponse creationResponse = client.create(courier);
        check.createdSuccessfully(creationResponse);
    }

    @Test
    @DisplayName("Создание 2-х одинаковых курьеров")
    public void createTheSameCouriers() {
        ValidatableResponse creationResponse1 = client.create(courier);
        check.createdSuccessfully(creationResponse1);
        ValidatableResponse creationResponse2 = client.create(courier);
        check.creationFailedConflict(creationResponse2);
    }

    @Test
    @DisplayName("Создание курьеров с одинаковым логином")
    public void createTheSameLoginCouriers() {
        ValidatableResponse creationResponse = client.create(courier);
        check.createdSuccessfully(creationResponse);
        Courier courier2 = generator.random();
        //Устанавливаем одинаковые логины
        courier2.setLogin(courier.getLogin());
        ValidatableResponse creationResponse2 = client.create(courier2);
        check.creationFailedConflict(creationResponse2);
    }

    @Test
    @DisplayName("Создание курьера. Отсутствует логин")
    public void emptyLogin() {
        courier.setLogin(null);
        ValidatableResponse courierEmptyLogin = client.create(courier);
        String message = check.creationFailed(courierEmptyLogin);
        assert !message.isBlank();
    }

    @Test
    @DisplayName("Создание курьера. Отсутствует пароль")
    public void emptyPassword() {
        courier.setPassword(null);
        ValidatableResponse courierEmptyPassword = client.create(courier);
        String message = check.creationFailed(courierEmptyPassword);
        assert !message.isBlank();
    }
}
