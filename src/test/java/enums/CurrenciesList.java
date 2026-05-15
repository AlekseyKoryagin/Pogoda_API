package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CurrenciesList {
    RUB("RUB"),
    USD("USD"),
    EUR("EUR");

    private final String currency;
}
