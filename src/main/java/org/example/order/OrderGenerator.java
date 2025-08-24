package org.example.order;

import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;
import org.example.courier.Courier;

import javax.xml.crypto.Data;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Random;

public class OrderGenerator {

    LocalDate currentDate = LocalDate.now().plusDays((int) (Math.random() * 100));
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    String formattedDate = currentDate.format(formatter);

    public Order random() {
        return new Order(RandomStringUtils.randomAlphanumeric(10), RandomStringUtils.randomAlphanumeric(10),
                RandomStringUtils.randomAlphanumeric(10), RandomStringUtils.randomAlphanumeric(10),
                RandomStringUtils.randomNumeric(10), (int) (Math.random() * 100), formattedDate, RandomStringUtils.randomAlphanumeric(10), null);
    }

}
