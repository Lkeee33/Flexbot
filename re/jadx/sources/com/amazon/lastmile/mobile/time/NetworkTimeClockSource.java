package com.amazon.lastmile.mobile.time;

import android.os.SystemClock;
import com.amazon.lastmile.mobile.common.Confidence;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkTimeClockSource.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/mobile/time/NetworkTimeClockSource;", "Lcom/amazon/lastmile/mobile/time/TimeProviderSource;", "<init>", "()V", ExtendedNewsfeedRow.PRIORITY, "", "getPriority", "()I", "name", "", "getName", "()Ljava/lang/String;", "confidence", "Lcom/amazon/lastmile/mobile/common/Confidence;", "getConfidence", "()Lcom/amazon/lastmile/mobile/common/Confidence;", "getEpochMillisOrNull", "", "()Ljava/lang/Long;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetworkTimeClockSource implements TimeProviderSource {
    private final int priority = 30;
    private final String name = "NetworkTimeClock";
    private final Confidence confidence = Confidence.HIGH;

    @Override // com.amazon.lastmile.mobile.time.TimeProviderSource
    public Confidence getConfidence() {
        return this.confidence;
    }

    @Override // com.amazon.lastmile.mobile.time.TimeProviderSource
    public Long getEpochMillisOrNull() {
        try {
            return Long.valueOf(SystemClock.currentNetworkTimeClock().instant().toEpochMilli());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.amazon.lastmile.mobile.time.TimeProviderSource
    public String getName() {
        return this.name;
    }

    @Override // com.amazon.lastmile.mobile.time.TimeProviderSource
    public int getPriority() {
        return this.priority;
    }
}
