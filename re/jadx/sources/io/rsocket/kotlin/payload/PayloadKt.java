package io.rsocket.kotlin.payload;

import io.ktor.utils.io.core.ByteReadPacket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Payload.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class PayloadKt {
    public static final Payload Payload(ByteReadPacket data, ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new DefaultPayload(data, byteReadPacket);
    }

    public static /* synthetic */ Payload Payload$default(ByteReadPacket byteReadPacket, ByteReadPacket byteReadPacket2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            byteReadPacket2 = null;
        }
        return Payload(byteReadPacket, byteReadPacket2);
    }
}
