package com.amazon.majixplatform.util;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MajixPlatformModule.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class MajixPlatformModule$connectivityMonitor$2$1 extends FunctionReferenceImpl implements Function0<Long> {
    public static final MajixPlatformModule$connectivityMonitor$2$1 INSTANCE = new MajixPlatformModule$connectivityMonitor$2$1();

    public MajixPlatformModule$connectivityMonitor$2$1() {
        super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
