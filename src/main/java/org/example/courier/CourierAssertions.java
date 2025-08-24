package org.example.courier;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.*;

public class CourierAssertions {

    @Step("Курьер успешно создан")
    public void createdSuccessfully(ValidatableResponse response) {
        response.assertThat()
                .statusCode(HTTP_CREATED)
                .body("ok", is(true))
        ;

    }

    @Step("Курьер успешно авторизовался")
    public int loggedInSuccessfully(ValidatableResponse response) {
        return response.assertThat()
                .statusCode(HTTP_OK)
                .body("id", greaterThan(0))
                .extract()
                .path("id")
                ;

    }

    @Step("Ошибка при создании курьера. Недостаточно данных для создания учетной записи")
    public String creationFailed(ValidatableResponse response) {
        return response.assertThat()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", notNullValue())
                .extract()
                .path("message")
                ;
    }

    @Step("Ошибка при создании курьера. Этот логин уже используется")
    public String creationFailedConflict(ValidatableResponse response) {
        return response.assertThat()
                .statusCode(HTTP_CONFLICT)
                .body("message", notNullValue())
                .extract()
                .path("message")
                ;
    }

    @Step("Недостаточно данных для авторизации курьера")
    public void loginFailedBadRequest(ValidatableResponse response) {
        response.assertThat()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", notNullValue());
    }

    @Step("Учетная запись не найдена")
    public void loginFailedNotFoundClient(ValidatableResponse response) {
        response.assertThat()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", notNullValue());
    }

    @Step("Курьер успешно удален")
    public void deletedSuccessfully(ValidatableResponse response) {
        response.assertThat()
                .statusCode(HTTP_OK)
                .body("ok", is(true))
        ;
    }
}
