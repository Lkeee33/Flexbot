package com.iloq.lock.communication.sdk.a.b;

import com.amazon.geostudio.sdk.transport.WebSocketTransportKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/b/readNfcDeviceInfo;", "", "<init>", "()V", "", "p0", "", "e1", "(J)Z"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class readNfcDeviceInfo {
    public static final readNfcDeviceInfo INSTANCE = new readNfcDeviceInfo();

    private readNfcDeviceInfo() {
    }

    public static boolean e1(long p0) {
        if (2100 > p0 || p0 >= 2301) {
            return 3020 <= p0 && p0 < WebSocketTransportKt.HEAL_BACKOFF_MAX_MS;
        }
        return true;
    }
}
