package com.amazon.rabbit.android.onroad.presentation.gotolocation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GoToLocationBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/gotolocation/SwitchStopsException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "stopId", "", "skipTravel", "", "<init>", "(Ljava/lang/String;Z)V", "getStopId", "()Ljava/lang/String;", "getSkipTravel", "()Z", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SwitchStopsException extends RuntimeException {
    private final boolean skipTravel;
    private final String stopId;

    public SwitchStopsException(String stopId, boolean z2) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.stopId = stopId;
        this.skipTravel = z2;
    }

    public final boolean getSkipTravel() {
        return this.skipTravel;
    }

    public final String getStopId() {
        return this.stopId;
    }
}
