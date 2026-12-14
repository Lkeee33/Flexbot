package com.amazon.rabbit.android.inappreporting.host;

import com.amazon.rabbit.android.inappreporting.api.host.Clock;
import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultHostPorts.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/host/SystemClock;", "Lcom/amazon/rabbit/android/inappreporting/api/host/Clock;", "<init>", "()V", "nowEpochMillis", "", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SystemClock implements Clock {
    @Override // com.amazon.rabbit.android.inappreporting.api.host.Clock
    public long nowEpochMillis() {
        return System.currentTimeMillis();
    }
}
