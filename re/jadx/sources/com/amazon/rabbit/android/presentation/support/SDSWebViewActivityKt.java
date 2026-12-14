package com.amazon.rabbit.android.presentation.support;

import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: SDSWebViewActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"INGRESS_KEY", "", "LOCALE_KEY", "MARKETPLACE_KEY", "METRIC_TYPE_VALUE", "PLATFORM_KEY", "PLATFORM_VALUE", "RESERVATION_KEY", "APP_DISPLAY_THEME", "STATE_START_TIME", "STATE_FALLBACK_TRIGGERED", "STATE_TIMEOUT_MS", "HTTP_CLIENT_ERROR_RANGE", "Lkotlin/ranges/IntRange;", "getHTTP_CLIENT_ERROR_RANGE$annotations", "()V", "HTTP_SERVER_ERROR_RANGE", "getHTTP_SERVER_ERROR_RANGE$annotations", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SDSWebViewActivityKt {
    private static final String APP_DISPLAY_THEME = "appDisplayTheme";
    private static final IntRange HTTP_CLIENT_ERROR_RANGE = new IntRange(400, 499, 1);
    private static final IntRange HTTP_SERVER_ERROR_RANGE = new IntRange(500, 599, 1);
    private static final String INGRESS_KEY = "ingress";
    private static final String LOCALE_KEY = "locale";
    private static final String MARKETPLACE_KEY = "marketplaceId";
    private static final String METRIC_TYPE_VALUE = "sds_webview";
    private static final String PLATFORM_KEY = "platform";
    private static final String PLATFORM_VALUE = "Android";
    private static final String RESERVATION_KEY = "reservationId";
    private static final String STATE_FALLBACK_TRIGGERED = "dslpFallbackTriggered";
    private static final String STATE_START_TIME = "dslpMetricStartTime";
    private static final String STATE_TIMEOUT_MS = "dslpReadySignalTimeoutMs";

    private static /* synthetic */ void getHTTP_CLIENT_ERROR_RANGE$annotations() {
    }

    private static /* synthetic */ void getHTTP_SERVER_ERROR_RANGE$annotations() {
    }
}
