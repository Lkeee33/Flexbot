package io.rsocket.kotlin.keepalive;

import kotlin.Metadata;

/* JADX INFO: compiled from: KeepAlive.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/rsocket/kotlin/keepalive/KeepAlive;", "", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class KeepAlive {
    public final int intervalMillis;
    public final int maxLifetimeMillis;

    public KeepAlive() {
        this(20000, 90000);
    }

    public KeepAlive(int i2, int i3) {
        this.intervalMillis = i2;
        this.maxLifetimeMillis = i3;
    }
}
