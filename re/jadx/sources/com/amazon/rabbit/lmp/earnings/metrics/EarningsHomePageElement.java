package com.amazon.rabbit.lmp.earnings.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: EarningsHomePageMetricsFactory.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/metrics/EarningsHomePageElement;", "", "elementName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getElementName", "()Ljava/lang/String;", "EARNINGS_RENDER_TIME", "EARNINGS_LIST", "EARNINGS_NOTIFICATION_BANNER", "EARNINGS_HOME_PAGE_WIDGET", "EV_INSTANT_PAY_SCHEDULED", "EV_INSTANT_PAY_ACTIVE", "EV_FLEXIBLE_PAY_SCHEDULED", "EV_NOTIFICATION_BANNER_ACTION", "EV_AM_WEB_VIEW", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EarningsHomePageElement {
    EARNINGS_RENDER_TIME("EarningsRenderTime"),
    EARNINGS_LIST("EarningsList"),
    EARNINGS_NOTIFICATION_BANNER("EVNotificationBanner"),
    EARNINGS_HOME_PAGE_WIDGET("EarningsHomePageWidget"),
    EV_INSTANT_PAY_SCHEDULED("EVInstantPayScheduledNotification"),
    EV_INSTANT_PAY_ACTIVE("EVInstantPayOnNotification"),
    EV_FLEXIBLE_PAY_SCHEDULED("EVFlexiblePayScheduledNotification"),
    EV_NOTIFICATION_BANNER_ACTION("EVNotificationBannerAction"),
    EV_AM_WEB_VIEW("EVAccountManagementWebView");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String elementName;

    EarningsHomePageElement(String str) {
        this.elementName = str;
    }

    public static EnumEntries<EarningsHomePageElement> getEntries() {
        return $ENTRIES;
    }

    public final String getElementName() {
        return this.elementName;
    }
}
