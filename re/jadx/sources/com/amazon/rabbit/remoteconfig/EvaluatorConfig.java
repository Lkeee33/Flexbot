package com.amazon.rabbit.remoteconfig;

import kotlin.Metadata;

/* JADX INFO: compiled from: EvaluatorConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/EvaluatorConfig;", "", "<init>", "()V", "preserveStringTypeInCache", "", "getPreserveStringTypeInCache", "()Z", "setPreserveStringTypeInCache", "(Z)V", "useExclusionGroupsForDisabled", "getUseExclusionGroupsForDisabled", "setUseExclusionGroupsForDisabled", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EvaluatorConfig {
    public static final EvaluatorConfig INSTANCE = new EvaluatorConfig();
    private static boolean preserveStringTypeInCache;
    private static boolean useExclusionGroupsForDisabled;

    private EvaluatorConfig() {
    }

    public final boolean getPreserveStringTypeInCache() {
        return preserveStringTypeInCache;
    }

    public final boolean getUseExclusionGroupsForDisabled() {
        return useExclusionGroupsForDisabled;
    }

    public final void setPreserveStringTypeInCache(boolean z2) {
        preserveStringTypeInCache = z2;
    }

    public final void setUseExclusionGroupsForDisabled(boolean z2) {
        useExclusionGroupsForDisabled = z2;
    }
}
