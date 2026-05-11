package tests;

import enums.CurrenciesList;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static enums.CurrenciesList.*;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

public class CurrencyTest {
    public final String REQUEST_RECEIVE_EXCHANGE_RATE_PATTERN = "https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=%s&type=nbrb";

    @Test(dataProvider = "currenciesList")
    public void checkGettingExchangeRate(CurrenciesList currency, int scale) {
        given()
                .log().all()
        .when()
                .get(REQUEST_RECEIVE_EXCHANGE_RATE_PATTERN.formatted(currency))
        .then()
                .log().all()
                .statusCode(200)
                .header("Content-type", "application/json")
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"))
                .body("scale", equalTo(scale));
    }

    @DataProvider(name = "currenciesList")
    public Object[][] currenciesListData() {
        return new Object[][] {
                {RUB, 100},
                {USD, 1},
                {EUR, 1}
        };
    }
}
