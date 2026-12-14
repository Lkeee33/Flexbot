package com.apollographql.apollo3.api;

import com.apollographql.apollo3.api.json.JsonWriter;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Executable.kt */
/* JADX INFO: loaded from: classes26.dex */
public interface Executable<D> {

    /* JADX INFO: compiled from: Executable.kt */
    public static final class Variables {
        public final Map<String, Object> valueMap;

        public Variables(Map<String, ? extends Object> valueMap) {
            Intrinsics.checkNotNullParameter(valueMap, "valueMap");
            this.valueMap = valueMap;
        }
    }

    void serializeVariables(JsonWriter jsonWriter, CustomScalarAdapters customScalarAdapters) throws IOException;
}
