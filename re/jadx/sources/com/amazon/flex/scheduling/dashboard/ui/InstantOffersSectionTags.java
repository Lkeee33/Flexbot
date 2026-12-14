package com.amazon.flex.scheduling.dashboard.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.dashboard.TodayDashboardEntrance;
import kotlin.Metadata;

/* JADX INFO: compiled from: InstantOffersSection.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/ui/InstantOffersSectionTags;", "", "<init>", "()V", "CARD", "", "getCARD", "()Ljava/lang/String;", "SWITCH", "RETRY", "VIEW_MAP", "PROGRESS", "STATUS", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstantOffersSectionTags {
    public static final int $stable = 0;
    public static final String PROGRESS = "dashboard.instantOffers.progress";
    public static final String RETRY = "dashboard.instantOffers.retry";
    public static final String STATUS = "dashboard.instantOffers.status";
    public static final String SWITCH = "dashboard.instantOffers.switch";
    public static final String VIEW_MAP = "dashboard.instantOffers.viewMap";
    public static final InstantOffersSectionTags INSTANCE = new InstantOffersSectionTags();
    private static final String CARD = TodayDashboardEntrance.INSTANT_OFFERS.getTestTag();

    private InstantOffersSectionTags() {
    }

    public final String getCARD() {
        return CARD;
    }
}
