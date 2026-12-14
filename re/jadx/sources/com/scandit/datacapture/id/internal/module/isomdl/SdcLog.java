package com.scandit.datacapture.id.internal.module.isomdl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdcLog.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/isomdl/SdcLog;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "ENABLED", "Z", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SdcLog {
    private static final boolean ENABLED = false;
    public static final SdcLog INSTANCE = new SdcLog();
    private static final String TAG = "IsoMdlBle";

    private SdcLog() {
    }

    public static void d(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
