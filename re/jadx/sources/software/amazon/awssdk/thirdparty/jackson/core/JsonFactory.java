package software.amazon.awssdk.thirdparty.jackson.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import software.amazon.awssdk.thirdparty.jackson.core.io.SerializedString;
import software.amazon.awssdk.thirdparty.jackson.core.sym.ByteQuadsCanonicalizer;
import software.amazon.awssdk.thirdparty.jackson.core.sym.CharsToNameCanonicalizer;
import software.amazon.awssdk.thirdparty.jackson.core.util.JsonRecyclerPools;

/* JADX INFO: loaded from: classes21.dex */
public class JsonFactory extends TokenStreamFactory implements Serializable {
    public static final char DEFAULT_QUOTE_CHAR = '\"';
    public static final String FORMAT_NAME_JSON = "JSON";
    private static final long serialVersionUID = 2;
    protected static final int DEFAULT_FACTORY_FEATURE_FLAGS = Feature.collectDefaults();
    protected static final int DEFAULT_PARSER_FEATURE_FLAGS = JsonParser$Feature.collectDefaults();
    protected static final int DEFAULT_GENERATOR_FEATURE_FLAGS = JsonGenerator$Feature.collectDefaults();
    public static final SerializableString DEFAULT_ROOT_VALUE_SEPARATOR = new SerializedString();

    public enum Feature {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true),
        CHARSET_DETECTION(true);

        private final boolean _defaultState;

        Feature(boolean z2) {
            this._defaultState = z2;
        }

        public static int collectDefaults() {
            int mask = 0;
            for (Feature feature : values()) {
                if (feature.enabledByDefault()) {
                    mask |= feature.getMask();
                }
            }
            return mask;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i2) {
            return (getMask() & i2) != 0;
        }

        public int getMask() {
            return 1 << ordinal();
        }
    }

    public JsonFactory() {
        ByteQuadsCanonicalizer.createRoot();
        JsonRecyclerPools.defaultPool();
        StreamReadConstraints.defaults();
        StreamWriteConstraints.defaults();
        ErrorReportConfiguration.defaults();
        CharsToNameCanonicalizer.createRoot(this);
    }

    public static <T> List<T> _copy(List<T> list) {
        return list == null ? list : new ArrayList(list);
    }

    public static TSFBuilder<?, ?> builder() {
        return new JsonFactoryBuilder();
    }
}
