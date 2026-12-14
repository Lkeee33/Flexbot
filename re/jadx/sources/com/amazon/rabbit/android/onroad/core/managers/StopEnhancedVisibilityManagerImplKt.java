package com.amazon.rabbit.android.onroad.core.managers;

import com.amazon.rabbit.lasthundredyards.models.StopEnhancedVisibilityConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: StopEnhancedVisibilityManagerImpl.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"MILLIS_PER_SECOND", "", "LOG_TAG", "", "GLOBAL_FALLBACK_CONFIG", "Lcom/amazon/rabbit/lasthundredyards/models/StopEnhancedVisibilityConfig;", "STANDARD_FALLBACK_CONFIG", "RabbitAndroidOnRoadCore_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StopEnhancedVisibilityManagerImplKt {
    private static final String LOG_TAG = "[StopEnhancedVisibility]";
    private static final long MILLIS_PER_SECOND = 1000;
    private static final StopEnhancedVisibilityConfig GLOBAL_FALLBACK_CONFIG = new StopEnhancedVisibilityConfig(true, null, null, null);
    private static final StopEnhancedVisibilityConfig STANDARD_FALLBACK_CONFIG = new StopEnhancedVisibilityConfig(false, null, null, null);
}
