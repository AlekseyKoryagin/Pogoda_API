package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import steps.RateSteps;
import validators.RateValidator;

import static enums.CurrenciesList.*;

public class CheckRatesTest {
    private final RateSteps steps = new RateSteps();
    private final RateValidator validator = new RateValidator();

    @Test(dataProvider = "currenciesList")
    public void checkRates(String currency) {
        String response = steps.getRatesResponse(currency);
        validator
                .validateRateSchema(currency)
                .validateHeaders(currency)
                .validateKeys(currency)
                .validateScaleRegex(response)
                .validateAmountRegex(response)
                .validateGrowRegex(response)
                .validateDeltaRegex(response);
    }

    @DataProvider(name = "currenciesList")
    public Object[][] currenciesListData() {
        return new Object[][]{
                {RUB.getCurrency()},
                {USD.getCurrency()},
                {EUR.getCurrency()}
        };
    }
}
