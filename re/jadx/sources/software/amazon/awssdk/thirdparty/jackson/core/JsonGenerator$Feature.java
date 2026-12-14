package software.amazon.awssdk.thirdparty.jackson.core;

/* JADX INFO: loaded from: classes21.dex */
public enum JsonGenerator$Feature {
    AUTO_CLOSE_TARGET(true),
    AUTO_CLOSE_JSON_CONTENT(true),
    FLUSH_PASSED_TO_STREAM(true),
    QUOTE_FIELD_NAMES(true),
    QUOTE_NON_NUMERIC_NUMBERS(true),
    ESCAPE_NON_ASCII(false),
    WRITE_NUMBERS_AS_STRINGS(false),
    WRITE_BIGDECIMAL_AS_PLAIN(false),
    STRICT_DUPLICATE_DETECTION(false),
    IGNORE_UNKNOWN(false),
    USE_FAST_DOUBLE_WRITER(false),
    WRITE_HEX_UPPER_CASE(true),
    ESCAPE_FORWARD_SLASHES(false),
    COMBINE_UNICODE_SURROGATES_IN_UTF8(false);

    private final boolean _defaultState;
    private final int _mask = 1 << ordinal();

    JsonGenerator$Feature(boolean z2) {
        this._defaultState = z2;
    }

    public static int collectDefaults() {
        int mask = 0;
        for (JsonGenerator$Feature jsonGenerator$Feature : values()) {
            if (jsonGenerator$Feature.enabledByDefault()) {
                mask |= jsonGenerator$Feature.getMask();
            }
        }
        return mask;
    }

    public boolean enabledByDefault() {
        return this._defaultState;
    }

    public boolean enabledIn(int i2) {
        return (this._mask & i2) != 0;
    }

    public int getMask() {
        return this._mask;
    }
}
