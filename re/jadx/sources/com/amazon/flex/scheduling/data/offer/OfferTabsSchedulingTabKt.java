package com.amazon.flex.scheduling.data.offer;

import com.amazon.flex.scheduling.navigation.SchedulingTab;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferTabsSchedulingTab.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"schedulingTab", "Lcom/amazon/flex/scheduling/navigation/SchedulingTab;", "Lcom/amazon/flex/scheduling/data/offer/OfferTabs;", "getSchedulingTab", "(Lcom/amazon/flex/scheduling/data/offer/OfferTabs;)Lcom/amazon/flex/scheduling/navigation/SchedulingTab;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OfferTabsSchedulingTabKt {

    /* JADX INFO: compiled from: OfferTabsSchedulingTab.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferTabs.values().length];
            try {
                iArr[OfferTabs.ReserveNow.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferTabs.ScheduleAhead.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OfferTabs.Request.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OfferTabs.ScheduleNow.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final SchedulingTab getSchedulingTab(OfferTabs offerTabs) {
        Intrinsics.checkNotNullParameter(offerTabs, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[offerTabs.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return SchedulingTab.OFFERS;
        }
        if (i2 == 3 || i2 == 4) {
            return SchedulingTab.REQUESTS;
        }
        throw new NoWhenBranchMatchedException();
    }
}
