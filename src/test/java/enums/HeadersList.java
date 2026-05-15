package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum HeadersList {
    CONTENT_TYPE("Content-Type"),
    CACHE_CONTROL("Cache-Control"),
    SERVER("Server");

    private final String header;
}
