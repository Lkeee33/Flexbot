package com.amazon.flex.scheduling.offers.offerdetails.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.map.models.SchedulingMapCoverage;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AsyncOfferDetailsResolver.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncDataResult;", "", "<init>", "()V", "MapCoverageReady", "MapCoverageError", "Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncDataResult$MapCoverageError;", "Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncDataResult$MapCoverageReady;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AsyncDataResult {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AsyncOfferDetailsResolver.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncDataResult$MapCoverageError;", "Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncDataResult;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "<init>", "(Lcom/amazon/flex/scheduling/shared/models/DataFailure;)V", "getFailure", "()Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MapCoverageError extends AsyncDataResult {
        public static final int $stable = 0;
        private final DataFailure failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapCoverageError(DataFailure failure) {
            super(null);
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.failure = failure;
        }

        public static /* synthetic */ MapCoverageError copy$default(MapCoverageError mapCoverageError, DataFailure dataFailure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dataFailure = mapCoverageError.failure;
            }
            return mapCoverageError.copy(dataFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DataFailure getFailure() {
            return this.failure;
        }

        public final MapCoverageError copy(DataFailure failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            return new MapCoverageError(failure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapCoverageError) && Intrinsics.areEqual(this.failure, ((MapCoverageError) other).failure);
        }

        public final DataFailure getFailure() {
            return this.failure;
        }

        public int hashCode() {
            return this.failure.hashCode();
        }

        public String toString() {
            return "MapCoverageError(failure=" + this.failure + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AsyncOfferDetailsResolver.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncDataResult$MapCoverageReady;", "Lcom/amazon/flex/scheduling/offers/offerdetails/data/AsyncDataResult;", "mapCoverage", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;)V", "getMapCoverage", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MapCoverageReady extends AsyncDataResult {
        public static final int $stable = 8;
        private final SchedulingMapCoverage mapCoverage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapCoverageReady(SchedulingMapCoverage mapCoverage) {
            super(null);
            Intrinsics.checkNotNullParameter(mapCoverage, "mapCoverage");
            this.mapCoverage = mapCoverage;
        }

        public static /* synthetic */ MapCoverageReady copy$default(MapCoverageReady mapCoverageReady, SchedulingMapCoverage schedulingMapCoverage, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                schedulingMapCoverage = mapCoverageReady.mapCoverage;
            }
            return mapCoverageReady.copy(schedulingMapCoverage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SchedulingMapCoverage getMapCoverage() {
            return this.mapCoverage;
        }

        public final MapCoverageReady copy(SchedulingMapCoverage mapCoverage) {
            Intrinsics.checkNotNullParameter(mapCoverage, "mapCoverage");
            return new MapCoverageReady(mapCoverage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapCoverageReady) && Intrinsics.areEqual(this.mapCoverage, ((MapCoverageReady) other).mapCoverage);
        }

        public final SchedulingMapCoverage getMapCoverage() {
            return this.mapCoverage;
        }

        public int hashCode() {
            return this.mapCoverage.hashCode();
        }

        public String toString() {
            return "MapCoverageReady(mapCoverage=" + this.mapCoverage + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private AsyncDataResult() {
    }

    public /* synthetic */ AsyncDataResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
