package com.bugsnag.android.performance.internal;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DeviceIdFilePersistence.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final /* synthetic */ class DeviceIdFilePersistence$Companion$forContext$1 extends FunctionReferenceImpl implements Function0<UUID> {
    public static final DeviceIdFilePersistence$Companion$forContext$1 INSTANCE = new DeviceIdFilePersistence$Companion$forContext$1();

    public DeviceIdFilePersistence$Companion$forContext$1() {
        super(0, UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final UUID invoke() {
        return UUID.randomUUID();
    }
}
