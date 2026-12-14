package io.rsocket.kotlin.payload;

import io.rsocket.kotlin.core.MimeTypeWithName;
import io.rsocket.kotlin.core.WellKnownMimeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayloadMimeType.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class PayloadMimeTypeKt {
    private static final PayloadMimeType DefaultPayloadMimeType;

    static {
        WellKnownMimeType wellKnownMimeType = WellKnownMimeType.ApplicationOctetStream;
        DefaultPayloadMimeType = PayloadMimeType(wellKnownMimeType, wellKnownMimeType);
    }

    public static final PayloadMimeType PayloadMimeType(MimeTypeWithName data, MimeTypeWithName metadata) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new PayloadMimeType(data.getText(), metadata.getText());
    }

    public static final PayloadMimeType getDefaultPayloadMimeType() {
        return DefaultPayloadMimeType;
    }
}
