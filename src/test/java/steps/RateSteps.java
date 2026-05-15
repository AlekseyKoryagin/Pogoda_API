package steps;

import static io.restassured.RestAssured.given;

public class RateSteps {
    public String getRatesResponse(String currency) {
        String url = "https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=" + currency + "&type=nbrb";

        return given()
                .log().all()
                .when()
                .get(url)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .asString();
    }
}
