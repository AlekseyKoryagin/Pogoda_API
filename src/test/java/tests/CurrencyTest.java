package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static enums.CurrenciesList.*;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.collection.IsMapContaining.hasKey;
import static org.testng.Assert.assertTrue;

public class CurrencyTest {
    @Test(dataProvider = "currenciesList")
    public void checkGettingExchangeRate(String currency, int scale) {
        String url = "https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=" + currency + "&type=nbrb";

        String responseBody = given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .statusCode(200)
                .header("Content-type", "application/json")
                .body("$", hasKey("banks"))
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"))
                .body("scale", equalTo(scale))
                .extract()
                .asString();

        String regex = "\"scale\":\\s*(?:[1-9]|[1-9]\\d{1,3}|10000)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        assertTrue(matcher.find());
    }

    @DataProvider(name = "currenciesList")
    public Object[][] currenciesListData() {
        return new Object[][]{
                {RUB.getCurrency(), 100},
                {USD.getCurrency(), 1},
                {EUR.getCurrency(), 1}
        };
    }
}
