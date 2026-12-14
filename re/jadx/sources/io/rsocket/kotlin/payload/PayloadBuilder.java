package io.rsocket.kotlin.payload;

import io.ktor.utils.io.core.ByteReadPacket;
import java.io.Closeable;

/* JADX INFO: compiled from: PayloadBuilder.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface PayloadBuilder extends Closeable {
    void data(ByteReadPacket byteReadPacket);

    void metadata(ByteReadPacket byteReadPacket);
}
