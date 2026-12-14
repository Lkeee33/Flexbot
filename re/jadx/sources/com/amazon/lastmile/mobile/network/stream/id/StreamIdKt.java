package com.amazon.lastmile.mobile.network.stream.id;

import kotlin.Metadata;

/* JADX INFO: compiled from: StreamId.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0016\u0010\u0005\u001a\u00020\u0002X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"isCryptoStream", "", "Lcom/amazon/lastmile/mobile/network/stream/id/StreamId;", "isCryptoStream-vvzx6Xs", "(I)Z", "CRYPTO_STREAM_ID", "getCRYPTO_STREAM_ID", "()I", "I", "impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class StreamIdKt {
    private static final int CRYPTO_STREAM_ID = StreamId.m13547constructorimpl(0);

    public static final int getCRYPTO_STREAM_ID() {
        return CRYPTO_STREAM_ID;
    }

    /* JADX INFO: renamed from: isCryptoStream-vvzx6Xs, reason: not valid java name */
    public static final boolean m13555isCryptoStreamvvzx6Xs(int i2) {
        return i2 == 0;
    }
}
