package com.nimbusds.jose.shaded.gson.internal.bind;

import com.nimbusds.jose.shaded.gson.stream.JsonReader;
import com.nimbusds.jose.shaded.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes17.dex */
public final class JsonTreeReader extends JsonReader {
    private static final Reader UNREADABLE_READER = new Reader() { // from class: com.nimbusds.jose.shaded.gson.internal.bind.JsonTreeReader.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i2, int i3) {
            throw new AssertionError();
        }
    };
    private static final Object SENTINEL_CLOSED = new Object();

    @Override // com.nimbusds.jose.shaded.gson.stream.JsonReader
    public final JsonToken peek() throws IOException {
        throw null;
    }

    public final Object peekStack() {
        throw null;
    }

    public final void push(Object obj) {
        throw null;
    }

    @Override // com.nimbusds.jose.shaded.gson.stream.JsonReader
    public final void skipValue() throws IOException {
        throw null;
    }
}
