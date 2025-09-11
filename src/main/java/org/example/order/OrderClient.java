package org.example.order;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import org.example.Client;

public class OrderClient extends Client {
    protected final String ROOT = "/orders";

    @Step("Создание заказа")
    public ValidatableResponse create(Order order) {
        return spec()
                .body(order)
                .when()
                .post(ROOT)
                .then().log().all();
    }

    @Step("Получение списка заказов")
    public OrderList get() {
        return spec()
                .when()
                .get(ROOT)
                .body().as(OrderList.class);
    }

    @Step("Отмена заказа")
    public ValidatableResponse cancel(int trackId) {
        return spec()
                .queryParam("track", trackId)
                .when()
                .put(ROOT + "/cancel")
                .then().log().all();
    }
}
