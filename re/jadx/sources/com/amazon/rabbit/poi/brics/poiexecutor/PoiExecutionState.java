package com.amazon.rabbit.poi.brics.poiexecutor;

import com.amazon.lmmaps.poisearch.TripOption;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiExecutorInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState;", "", "<init>", "()V", "poiState", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiState;", "getPoiState", "()Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiState;", "NoPoiSelected", "PoiSelected", "PoiNavigating", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState$NoPoiSelected;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState$PoiNavigating;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState$PoiSelected;", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PoiExecutionState {

    /* JADX INFO: compiled from: PoiExecutorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState$NoPoiSelected;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState;", "<init>", "()V", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoPoiSelected extends PoiExecutionState {
        public static final NoPoiSelected INSTANCE = new NoPoiSelected();

        private NoPoiSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PoiExecutorInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState$PoiNavigating;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState;", "poi", "Lcom/amazon/lmmaps/poisearch/TripOption;", "<init>", "(Lcom/amazon/lmmaps/poisearch/TripOption;)V", "getPoi", "()Lcom/amazon/lmmaps/poisearch/TripOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PoiNavigating extends PoiExecutionState {
        private final TripOption poi;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PoiNavigating(TripOption poi) {
            super(null);
            Intrinsics.checkNotNullParameter(poi, "poi");
            this.poi = poi;
        }

        public static /* synthetic */ PoiNavigating copy$default(PoiNavigating poiNavigating, TripOption tripOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                tripOption = poiNavigating.poi;
            }
            return poiNavigating.copy(tripOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TripOption getPoi() {
            return this.poi;
        }

        public final PoiNavigating copy(TripOption poi) {
            Intrinsics.checkNotNullParameter(poi, "poi");
            return new PoiNavigating(poi);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PoiNavigating) && Intrinsics.areEqual(this.poi, ((PoiNavigating) other).poi);
        }

        public final TripOption getPoi() {
            return this.poi;
        }

        public int hashCode() {
            return this.poi.hashCode();
        }

        public String toString() {
            return "PoiNavigating(poi=" + this.poi + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PoiExecutorInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState$PoiSelected;", "Lcom/amazon/rabbit/poi/brics/poiexecutor/PoiExecutionState;", "poi", "Lcom/amazon/lmmaps/poisearch/TripOption;", "<init>", "(Lcom/amazon/lmmaps/poisearch/TripOption;)V", "getPoi", "()Lcom/amazon/lmmaps/poisearch/TripOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PoiSelected extends PoiExecutionState {
        private final TripOption poi;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PoiSelected(TripOption poi) {
            super(null);
            Intrinsics.checkNotNullParameter(poi, "poi");
            this.poi = poi;
        }

        public static /* synthetic */ PoiSelected copy$default(PoiSelected poiSelected, TripOption tripOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                tripOption = poiSelected.poi;
            }
            return poiSelected.copy(tripOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TripOption getPoi() {
            return this.poi;
        }

        public final PoiSelected copy(TripOption poi) {
            Intrinsics.checkNotNullParameter(poi, "poi");
            return new PoiSelected(poi);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PoiSelected) && Intrinsics.areEqual(this.poi, ((PoiSelected) other).poi);
        }

        public final TripOption getPoi() {
            return this.poi;
        }

        public int hashCode() {
            return this.poi.hashCode();
        }

        public String toString() {
            return "PoiSelected(poi=" + this.poi + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PoiExecutionState() {
    }

    public /* synthetic */ PoiExecutionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PoiState getPoiState() {
        if (this instanceof NoPoiSelected) {
            return PoiState.NotSelected;
        }
        if (this instanceof PoiSelected) {
            return PoiState.Selected;
        }
        if (this instanceof PoiNavigating) {
            return PoiState.Navigating;
        }
        throw new NoWhenBranchMatchedException();
    }
}
