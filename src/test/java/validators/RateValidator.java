package validators;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static enums.CurrencyKeys.*;
import static enums.HeadersList.*;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import static org.hamcrest.collection.IsMapContaining.hasKey;
import static org.hamcrest.core.StringContains.containsString;
import static org.testng.Assert.assertTrue;

public class RateValidator {
    public RateValidator validateRateSchema(String currency) {
        String url = "https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=" + currency + "&type=nbrb";

        given()
                .log().all()
        .when()
                .get(url)
        .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"));

        return this;
    }

    public RateValidator validateHeaders(String currency) {
        String url = "https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=" + currency + "&type=nbrb";

        given()
                .when()
                .get(url)
                .then()
                .statusCode(200)
                .header(CONTENT_TYPE.getHeader(), containsString("application/json"))
                .header(CACHE_CONTROL.getHeader(), containsString("no-cache, private"))
                .header(SERVER.getHeader(), containsString("nginx"));

        return this;
    }

    public RateValidator validateKeys(String currency) {
        String url = "https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=" + currency + "&type=nbrb";

        given()
                .when()
                .get(url)
                .then()
                .statusCode(200)
                .body("$", hasKey(AMOUNT.getKey()))
                .body("$", hasKey(GROW.getKey()))
                .body("$", hasKey(DELTA.getKey()))
                .body("$", hasKey(BANKS.getKey()))
                .body("$", hasKey(SCALE.getKey()));

        return this;
    }

    public RateValidator validateScaleRegex(String responseBody) {
        String regex = "\"scale\":\\s*(?:[1-9]|[1-9]\\d{1,3}|10000)";;
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        assertTrue(matcher.find());

        return this;
    }

    public RateValidator validateAmountRegex(String responseBody) {
        String regex = "\"amount\"\\s*:\\s*\"\\d+,\\d{4}\"";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        assertTrue(matcher.find());

        return this;
    }

    public RateValidator validateGrowRegex(String responseBody) {
        String regex = "\"grow\":\\s*^-1|0|1$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        assertTrue(matcher.find());

        return this;
    }

    public void validateDeltaRegex(String responseBody) {
        String regex = "\"delta\"\\s*:\\s*-?\\d+(?:[.,]\\d+)?";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        assertTrue(matcher.find());
    }
}
