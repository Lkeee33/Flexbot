package com.withpersona.sdk2.inquiry.network.core;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.ToJson;
import java.io.IOException;

/* JADX INFO: loaded from: classes19.dex */
public final class NumberAdapter {
    public static final NumberAdapter INSTANCE = new NumberAdapter();

    private NumberAdapter() {
    }

    @FromJson
    public final Number fromJson(JsonReader jsonReader) throws IOException {
        Object jsonValue = jsonReader.readJsonValue();
        Number number = jsonValue instanceof Number ? (Number) jsonValue : null;
        if (number instanceof Double) {
            if (Double.compare(number.doubleValue(), (int) number.doubleValue()) == 0) {
                return Integer.valueOf((int) number.doubleValue());
            }
        } else if (!(number instanceof Integer)) {
            return null;
        }
        return number;
    }

    @ToJson
    public final void toJson(JsonWriter jsonWriter, Number number) {
    }
}
