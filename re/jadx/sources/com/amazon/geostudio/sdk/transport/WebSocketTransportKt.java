package com.amazon.geostudio.sdk.transport;

import kotlin.Metadata;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: WebSocketTransport.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a\u001f\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\f\u001a'\u0010\r\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0000¢\u0006\u0002\u0010\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"HEAL_ATTEMPTS", "", "HEAL_BACKOFF_INITIAL_MS", "", "HEAL_BACKOFF_MAX_MS", "MAX_BACKOFF_DOUBLINGS", "healBackoffMs", "attempt", "isPortReclaimed", "", "boundPort", "committedPort", "(Ljava/lang/Integer;I)Z", "shouldHeal", "stoppedByHost", "healInProgress", "(Ljava/lang/Integer;ZZ)Z", "GeoStudioAndroidSDK_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WebSocketTransportKt {
    public static final int HEAL_ATTEMPTS = 6;
    public static final long HEAL_BACKOFF_INITIAL_MS = 200;
    public static final long HEAL_BACKOFF_MAX_MS = 3200;
    private static final int MAX_BACKOFF_DOUBLINGS = 16;

    public static final long healBackoffMs(int i2) {
        return RangesKt___RangesKt.coerceAtMost(200 << RangesKt___RangesKt.coerceIn(i2, 0, 16), HEAL_BACKOFF_MAX_MS);
    }

    public static final boolean isPortReclaimed(Integer num, int i2) {
        return num != null && num.intValue() == i2;
    }

    public static final boolean shouldHeal(Integer num, boolean z2, boolean z3) {
        return (num == null || z2 || z3) ? false : true;
    }
}
