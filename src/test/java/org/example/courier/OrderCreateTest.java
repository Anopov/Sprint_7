package org.example.courier;

import io.restassured.response.ValidatableResponse;
import org.example.order.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

public class OrderCreateTest {

    private final OrderGenerator orderGenerator = new OrderGenerator();
    private final OrderClient orderClient = new OrderClient();
    private final OrderAssertions check = new OrderAssertions();

    private Order order = orderGenerator.random();
    private int trackId;

    @AfterEach
    public void deleteOrder() {
        if (trackId > 0) {
            ValidatableResponse response = orderClient.cancel(trackId);
            check.cancelSuccess(response);
        }
    }

    //тестовые данные для атрибута color
    public static Stream<List<String>> colors() {
        return Stream.of(
                Arrays.asList("GREY", "BLACK"),
                Collections.singletonList("GREY"),
                Collections.singletonList("BLACK"),
                Collections.emptyList()
        );
    }

    @ParameterizedTest
    @DisplayName("Успешное создание заказа")
    @MethodSource("colors")
    public void createCourier(List<String> color) {
        order.setColor(color);
        ValidatableResponse creationResponse = orderClient.create(order);
        trackId = check.createdSuccessfully(creationResponse);
    }

    @Test
    @DisplayName("Проверка списка заказов")
    public void getOrders() {
        OrderList creationResponse = orderClient.get();
        assert !creationResponse.getOrders().isEmpty();

    }

}
