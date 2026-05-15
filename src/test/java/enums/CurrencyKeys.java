package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CurrencyKeys {
    AMOUNT("amount"),
    GROW("grow"),
    DELTA("delta"),
    BANKS("banks"),
    SCALE("scale");

    private final String key;
}
