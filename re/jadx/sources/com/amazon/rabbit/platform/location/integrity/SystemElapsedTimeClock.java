package com.amazon.rabbit.platform.location.integrity;

import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: SystemElapsedTimeClock.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/SystemElapsedTimeClock;", "Lcom/amazon/rabbit/platform/location/integrity/ElapsedTimeClock;", "<init>", "()V", "elapsedRealtimeMs", "", "location-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SystemElapsedTimeClock implements ElapsedTimeClock {
    public static final int $stable = 0;

    @Override // com.amazon.rabbit.platform.location.integrity.ElapsedTimeClock
    public long elapsedRealtimeMs() {
        return SystemClock.elapsedRealtime();
    }
}
