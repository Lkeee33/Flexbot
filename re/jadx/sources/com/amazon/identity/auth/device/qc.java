package com.amazon.identity.auth.device;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class qc {
    public static long a(long j2, TimeUnit timeUnit) {
        return timeUnit.convert(j2 * 60, TimeUnit.SECONDS);
    }
}
