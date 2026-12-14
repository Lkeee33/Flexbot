package com.amazon.rabbit.android.data.stops.model;

import com.amazon.rabbit.platform.MessageBusConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopAttributesExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {MessageBusConstant.ATTRIBUTES, "Lcom/amazon/rabbit/android/data/stops/model/StopAttributes;", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getAttributes", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;)Lcom/amazon/rabbit/android/data/stops/model/StopAttributes;", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StopAttributesExtensionsKt {
    public static final StopAttributes getAttributes(Stop stop) {
        Intrinsics.checkNotNullParameter(stop, "<this>");
        return new StopAttributes(stop.getStopProgressStatus(), stop.isSkipped());
    }
}
