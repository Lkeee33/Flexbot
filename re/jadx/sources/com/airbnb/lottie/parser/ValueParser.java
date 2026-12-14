package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes22.dex */
public interface ValueParser<V> {
    V parse(JsonReader jsonReader, float f2) throws IOException;
}
