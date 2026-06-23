package enums;

public enum Language {

    CHINESE_SIMPLIFIED("zh-CN", "Chinese (Simplified, China) - 中文（简体，中国"),
    CHINESE_TRADITIONAL("zh-TW", "Chinese (Traditional, Taiwan) - 中文（繁體，台灣"),
    DUTCH("nl", "Dutch - Nederlands"),
    ENGLISH_US("en-US", "English (United States)"),
    FRENCH("fr", "French - Français"),
    GERMAN("de", "German - Deutsch"),
    SPANISH("es", "Spanish - Español"),
    SPANISH_COSTA_RICA("es-CR", "Spanish (Costa Rica) - Español (Costa Rica)");

    private final String code;

    private final String displayName;

    Language(String code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }

    public String getCode() {
    }

    public String getDisplayName() {
    }
}
