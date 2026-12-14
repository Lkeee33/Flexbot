package com.amazon.lastmile.mobile.telemetry;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Span.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"attribute", "Lcom/amazon/lastmile/mobile/telemetry/Span;", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "", "value", "(Lcom/amazon/lastmile/mobile/telemetry/Span;Ljava/lang/String;Ljava/lang/Object;)Lcom/amazon/lastmile/mobile/telemetry/Span;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SpanKt {
    public static final <T> Span attribute(Span span, String key, T value) {
        Intrinsics.checkNotNullParameter(span, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        span.attributes(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(key, value)));
        return span;
    }
}
