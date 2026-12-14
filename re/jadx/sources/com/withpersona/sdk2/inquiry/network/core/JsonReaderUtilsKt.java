package com.withpersona.sdk2.inquiry.network.core;

import com.squareup.moshi.JsonReader;

/* JADX INFO: loaded from: classes19.dex */
public final class JsonReaderUtilsKt {
    public static final String nextStringOrNull(JsonReader jsonReader) {
        if (jsonReader.peek() != JsonReader.Token.NULL) {
            return jsonReader.nextString();
        }
        jsonReader.nextNull();
        return null;
    }
}
