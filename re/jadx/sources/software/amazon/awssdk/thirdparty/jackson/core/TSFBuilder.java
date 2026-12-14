package software.amazon.awssdk.thirdparty.jackson.core;

import java.util.ArrayList;
import java.util.List;
import software.amazon.awssdk.thirdparty.jackson.core.JsonFactory;
import software.amazon.awssdk.thirdparty.jackson.core.TSFBuilder;
import software.amazon.awssdk.thirdparty.jackson.core.util.JsonRecyclerPools;

/* JADX INFO: loaded from: classes21.dex */
public abstract class TSFBuilder<F extends JsonFactory, B extends TSFBuilder<F, B>> {
    protected static final int DEFAULT_FACTORY_FEATURE_FLAGS = JsonFactory.Feature.collectDefaults();
    protected static final int DEFAULT_PARSER_FEATURE_FLAGS = JsonParser$Feature.collectDefaults();
    protected static final int DEFAULT_GENERATOR_FEATURE_FLAGS = JsonGenerator$Feature.collectDefaults();

    public TSFBuilder() {
        JsonRecyclerPools.defaultPool();
        StreamReadConstraints.defaults();
        StreamWriteConstraints.defaults();
        ErrorReportConfiguration.defaults();
    }

    public static <T> List<T> _copy(List<T> list) {
        return list == null ? list : new ArrayList(list);
    }
}
