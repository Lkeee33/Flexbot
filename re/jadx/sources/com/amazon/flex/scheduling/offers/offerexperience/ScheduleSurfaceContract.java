package com.amazon.flex.scheduling.offers.offerexperience;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.reservations.workschedule.data.repository.ScheduleRepository;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingShellAssembler.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/ScheduleSurfaceContract;", "", "scheduleRepository", "Lcom/amazon/flex/scheduling/reservations/workschedule/data/repository/ScheduleRepository;", "metricsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/flex/scheduling/reservations/workschedule/data/repository/ScheduleRepository;Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "getScheduleRepository", "()Lcom/amazon/flex/scheduling/reservations/workschedule/data/repository/ScheduleRepository;", "getMetricsHelper", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScheduleSurfaceContract {
    public static final int $stable = 8;
    private final MobileAnalyticsHelper metricsHelper;
    private final ScheduleRepository scheduleRepository;

    public ScheduleSurfaceContract(ScheduleRepository scheduleRepository, MobileAnalyticsHelper metricsHelper) {
        Intrinsics.checkNotNullParameter(scheduleRepository, "scheduleRepository");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        this.scheduleRepository = scheduleRepository;
        this.metricsHelper = metricsHelper;
    }

    public static /* synthetic */ ScheduleSurfaceContract copy$default(ScheduleSurfaceContract scheduleSurfaceContract, ScheduleRepository scheduleRepository, MobileAnalyticsHelper mobileAnalyticsHelper, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scheduleRepository = scheduleSurfaceContract.scheduleRepository;
        }
        if ((i2 & 2) != 0) {
            mobileAnalyticsHelper = scheduleSurfaceContract.metricsHelper;
        }
        return scheduleSurfaceContract.copy(scheduleRepository, mobileAnalyticsHelper);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScheduleRepository getScheduleRepository() {
        return this.scheduleRepository;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MobileAnalyticsHelper getMetricsHelper() {
        return this.metricsHelper;
    }

    public final ScheduleSurfaceContract copy(ScheduleRepository scheduleRepository, MobileAnalyticsHelper metricsHelper) {
        Intrinsics.checkNotNullParameter(scheduleRepository, "scheduleRepository");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        return new ScheduleSurfaceContract(scheduleRepository, metricsHelper);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduleSurfaceContract)) {
            return false;
        }
        ScheduleSurfaceContract scheduleSurfaceContract = (ScheduleSurfaceContract) other;
        return Intrinsics.areEqual(this.scheduleRepository, scheduleSurfaceContract.scheduleRepository) && Intrinsics.areEqual(this.metricsHelper, scheduleSurfaceContract.metricsHelper);
    }

    public final MobileAnalyticsHelper getMetricsHelper() {
        return this.metricsHelper;
    }

    public final ScheduleRepository getScheduleRepository() {
        return this.scheduleRepository;
    }

    public int hashCode() {
        return this.metricsHelper.hashCode() + (this.scheduleRepository.hashCode() * 31);
    }

    public String toString() {
        return "ScheduleSurfaceContract(scheduleRepository=" + this.scheduleRepository + ", metricsHelper=" + this.metricsHelper + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
