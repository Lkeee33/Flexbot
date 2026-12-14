package com.amazon.geostudio.sdk.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebLogRouter.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/amazon/geostudio/sdk/logging/WebLogSettings;", "", "<init>", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "minPriority", "", "getMinPriority", "()I", "setMinPriority", "(I)V", "demoteTraceToVerbose", "getDemoteTraceToVerbose", "setDemoteTraceToVerbose", "traceMarker", "", "getTraceMarker", "()Ljava/lang/String;", "setTraceMarker", "(Ljava/lang/String;)V", "expandErrorStacks", "getExpandErrorStacks", "setExpandErrorStacks", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebLogSettings {
    public static final WebLogSettings INSTANCE = new WebLogSettings();
    private static volatile boolean enabled = true;
    private static volatile int minPriority = 2;
    private static volatile boolean demoteTraceToVerbose = true;
    private static volatile String traceMarker = "__BTRACE__";
    private static volatile boolean expandErrorStacks = true;

    private WebLogSettings() {
    }

    public final boolean getDemoteTraceToVerbose() {
        return demoteTraceToVerbose;
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final boolean getExpandErrorStacks() {
        return expandErrorStacks;
    }

    public final int getMinPriority() {
        return minPriority;
    }

    public final String getTraceMarker() {
        return traceMarker;
    }

    public final void setDemoteTraceToVerbose(boolean z2) {
        demoteTraceToVerbose = z2;
    }

    public final void setEnabled(boolean z2) {
        enabled = z2;
    }

    public final void setExpandErrorStacks(boolean z2) {
        expandErrorStacks = z2;
    }

    public final void setMinPriority(int i2) {
        minPriority = i2;
    }

    public final void setTraceMarker(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        traceMarker = str;
    }
}
