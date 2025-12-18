package level01.exercise04;

import java.util.Locale;
import java.util.Optional;

public final  class SafeEnumParser {
    private SafeEnumParser() {}

    public static <T extends  Enum<T>>Optional<T> parseEnum(Class<T> enumType, String rawValue) {
        if (rawValue == null) return Optional.empty();

        String normalized = rawValue.trim().toLowerCase(Locale.ROOT);
        try {
            return Optional.of(Enum.valueOf(enumType, normalized));
        } catch (IllegalArgumentException ex) {
            return Optional.empty();
        }
    }
}
