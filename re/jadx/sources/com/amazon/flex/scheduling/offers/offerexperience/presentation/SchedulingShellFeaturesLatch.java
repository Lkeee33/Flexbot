package com.amazon.flex.scheduling.offers.offerexperience.presentation;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.offers.offerexperience.SchedulingShellFeatures;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingShellFeaturesLatch.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/presentation/SchedulingShellFeaturesLatch;", "", "read", "Lkotlin/Function0;", "Lcom/amazon/flex/scheduling/offers/offerexperience/SchedulingShellFeatures;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "latched", "restore", "", "savedState", "Landroid/os/Bundle;", "features", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "outState", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SchedulingShellFeaturesLatch {
    public static final String KEY = "com.amazon.flex.scheduling.offerexperience.schedulingShellFeatures";
    private static final int SAVED_FLAGS = 3;
    private SchedulingShellFeatures latched;
    private final Function0<SchedulingShellFeatures> read;
    public static final int $stable = 8;

    public SchedulingShellFeaturesLatch(Function0<SchedulingShellFeatures> read) {
        Intrinsics.checkNotNullParameter(read, "read");
        this.read = read;
    }

    public final SchedulingShellFeatures features() {
        SchedulingShellFeatures schedulingShellFeatures = this.latched;
        if (schedulingShellFeatures != null) {
            return schedulingShellFeatures;
        }
        SchedulingShellFeatures schedulingShellFeaturesInvoke = this.read.invoke();
        this.latched = schedulingShellFeaturesInvoke;
        return schedulingShellFeaturesInvoke;
    }

    public final void restore(Bundle savedState) {
        boolean[] booleanArray;
        SchedulingShellFeatures schedulingShellFeatures = null;
        if (savedState != null && (booleanArray = savedState.getBooleanArray(KEY)) != null) {
            if (booleanArray.length != 3) {
                booleanArray = null;
            }
            if (booleanArray != null) {
                schedulingShellFeatures = new SchedulingShellFeatures(booleanArray[0], booleanArray[1], booleanArray[2]);
            }
        }
        this.latched = schedulingShellFeatures;
    }

    public final void save(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        SchedulingShellFeatures schedulingShellFeatures = this.latched;
        if (schedulingShellFeatures != null) {
            outState.putBooleanArray(KEY, new boolean[]{schedulingShellFeatures.isShellEnabled(), schedulingShellFeatures.isTodayDashboardEnabled(), schedulingShellFeatures.isExclusiveOfferCardsEnabled()});
        }
    }
}
