package com.amazon.flex.scheduling.offers.offerexperience;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import com.amazon.flex.scheduling.data.offer.OfferTabs;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferExperienceViewModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/OfferExperienceViewModel;", "Landroidx/lifecycle/ViewModel;", "tabs", "", "Lcom/amazon/flex/scheduling/data/offer/OfferTabs;", "metricsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "getTabs", "()Ljava/util/List;", "getMetricsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class OfferExperienceViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MobileAnalyticsHelper metricsHelper;
    private final List<OfferTabs> tabs;

    /* JADX WARN: Multi-variable type inference failed */
    public OfferExperienceViewModel(List<? extends OfferTabs> tabs, MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        this.tabs = tabs;
        this.metricsHelper = mobileAnalyticsHelper;
    }

    public /* synthetic */ OfferExperienceViewModel(List list, MobileAnalyticsHelper mobileAnalyticsHelper, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : mobileAnalyticsHelper);
    }

    public final MobileAnalyticsHelper getMetricsHelper() {
        return this.metricsHelper;
    }

    public final List<OfferTabs> getTabs() {
        return this.tabs;
    }
}
