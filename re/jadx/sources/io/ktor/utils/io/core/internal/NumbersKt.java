package io.ktor.utils.io.core.internal;

import a.D$$ExternalSyntheticOutline0;
import androidx.collection.SieveCacheKt;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Numbers.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class NumbersKt {
    public static final Void failLongToIntConversion(long j2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sbM = MuxerUtil$$ExternalSyntheticOutline0.m(j2, "Long value ", " of ", name);
        sbM.append(" doesn't fit into 32-bit integer");
        throw new IllegalArgumentException(sbM.toString());
    }

    public static final int toIntOrFail(long j2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (j2 < SieveCacheKt.NodeLinkMask) {
            return (int) j2;
        }
        throw D$$ExternalSyntheticOutline0.m(j2, name);
    }
}
