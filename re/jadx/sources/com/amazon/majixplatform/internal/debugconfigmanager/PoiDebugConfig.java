package com.amazon.majixplatform.internal.debugconfigmanager;

import kotlin.Metadata;

/* JADX INFO: compiled from: PoiDebugConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/amazon/majixplatform/internal/debugconfigmanager/PoiDebugConfig;", "", "<init>", "()V", "DEFAULT_TEST_VIN", "", "useDefaultVin", "", "getUseDefaultVin", "()Z", "setUseDefaultVin", "(Z)V", "autoAttachPoiSync", "getAutoAttachPoiSync", "setAutoAttachPoiSync", "useGamma", "getUseGamma", "setUseGamma", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PoiDebugConfig {
    public static final String DEFAULT_TEST_VIN = "";
    public static final PoiDebugConfig INSTANCE = new PoiDebugConfig();
    private static volatile boolean autoAttachPoiSync;
    private static volatile boolean useDefaultVin;
    private static volatile boolean useGamma;

    private PoiDebugConfig() {
    }

    public final boolean getAutoAttachPoiSync() {
        return autoAttachPoiSync;
    }

    public final boolean getUseDefaultVin() {
        return useDefaultVin;
    }

    public final boolean getUseGamma() {
        return useGamma;
    }

    public final void setAutoAttachPoiSync(boolean z2) {
        autoAttachPoiSync = z2;
    }

    public final void setUseDefaultVin(boolean z2) {
        useDefaultVin = z2;
    }

    public final void setUseGamma(boolean z2) {
        useGamma = z2;
    }
}
