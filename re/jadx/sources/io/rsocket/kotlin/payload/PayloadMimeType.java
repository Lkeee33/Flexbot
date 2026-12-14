package io.rsocket.kotlin.payload;

import io.rsocket.kotlin.frame.io.MimeTypeKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayloadMimeType.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class PayloadMimeType {
    public final String data;
    public final String metadata;

    public PayloadMimeType(String data, String metadata) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.data = data;
        this.metadata = metadata;
        MimeTypeKt.requireAscii(data);
        MimeTypeKt.requireAscii(metadata);
    }
}
