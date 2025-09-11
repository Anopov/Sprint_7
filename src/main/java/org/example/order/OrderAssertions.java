package org.example.order;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static java.net.HttpURLConnection.HTTP_CREATED;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.Matchers.*;

public class OrderAssertions {

    @Step("Заказ успешно создан")
    public int createdSuccessfully(ValidatableResponse response) {
        return response.assertThat()
                .statusCode(HTTP_CREATED)
                .body("track", greaterThan(0))
                .extract()
                .path("track")
                ;
    }

    @Step("Заказ успешно отменен")
    public void cancelSuccess(ValidatableResponse response) {
        response.assertThat()
                .statusCode(HTTP_OK)
                .body("ok", is(true))
        ;
    }
}
