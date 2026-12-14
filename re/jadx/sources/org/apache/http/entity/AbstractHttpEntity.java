package org.apache.http.entity;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.http.HttpEntity;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractHttpEntity implements HttpEntity {
    protected static final int OUTPUT_BUFFER_SIZE = 4096;

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        long contentLength = getContentLength();
        if (contentLength >= 0) {
            sb.append("Content-Length: ");
            sb.append(contentLength);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        sb.append("Chunked: false]");
        return sb.toString();
    }
}
