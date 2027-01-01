package moi3.performance;

import moi3.i18n.HmiLanguage;

import java.util.Locale;

final class TileText {
    static final String MODULE = "tile-runtime";

    private TileText() {}

    static String text(String key) {
        return HmiLanguage.text(MODULE, key);
    }

    static Locale locale() {
        return HmiLanguage.locale();
    }

    static String format(String key, Object... arguments) {
        return HmiLanguage.format(MODULE, key, arguments);
    }
}
