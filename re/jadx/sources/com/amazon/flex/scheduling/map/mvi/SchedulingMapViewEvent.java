package com.amazon.flex.scheduling.map.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.map.models.SchedulingMapAnnotation;
import com.amazon.flex.scheduling.mvi.ViewEvent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingMapViewEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent;", "Lcom/amazon/flex/scheduling/mvi/ViewEvent;", "MapReady", "OnMarkerClicked", "OnMarkerDeselected", "OnMapPanned", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingMapViewEvent extends ViewEvent {

    /* JADX INFO: compiled from: SchedulingMapViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent$MapReady;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MapReady implements SchedulingMapViewEvent {
        public static final int $stable = 0;
        public static final MapReady INSTANCE = new MapReady();

        private MapReady() {
        }
    }

    /* JADX INFO: compiled from: SchedulingMapViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent$OnMapPanned;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnMapPanned implements SchedulingMapViewEvent {
        public static final int $stable = 0;
        public static final OnMapPanned INSTANCE = new OnMapPanned();

        private OnMapPanned() {
        }
    }

    /* JADX INFO: compiled from: SchedulingMapViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent$OnMarkerClicked;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent;", "schedulingMapAnnotation", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;)V", "getSchedulingMapAnnotation", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnMarkerClicked implements SchedulingMapViewEvent {
        public static final int $stable = 0;
        private final SchedulingMapAnnotation schedulingMapAnnotation;

        public OnMarkerClicked(SchedulingMapAnnotation schedulingMapAnnotation) {
            Intrinsics.checkNotNullParameter(schedulingMapAnnotation, "schedulingMapAnnotation");
            this.schedulingMapAnnotation = schedulingMapAnnotation;
        }

        public static /* synthetic */ OnMarkerClicked copy$default(OnMarkerClicked onMarkerClicked, SchedulingMapAnnotation schedulingMapAnnotation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                schedulingMapAnnotation = onMarkerClicked.schedulingMapAnnotation;
            }
            return onMarkerClicked.copy(schedulingMapAnnotation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SchedulingMapAnnotation getSchedulingMapAnnotation() {
            return this.schedulingMapAnnotation;
        }

        public final OnMarkerClicked copy(SchedulingMapAnnotation schedulingMapAnnotation) {
            Intrinsics.checkNotNullParameter(schedulingMapAnnotation, "schedulingMapAnnotation");
            return new OnMarkerClicked(schedulingMapAnnotation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMarkerClicked) && Intrinsics.areEqual(this.schedulingMapAnnotation, ((OnMarkerClicked) other).schedulingMapAnnotation);
        }

        public final SchedulingMapAnnotation getSchedulingMapAnnotation() {
            return this.schedulingMapAnnotation;
        }

        public int hashCode() {
            return this.schedulingMapAnnotation.hashCode();
        }

        public String toString() {
            return "OnMarkerClicked(schedulingMapAnnotation=" + this.schedulingMapAnnotation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SchedulingMapViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent$OnMarkerDeselected;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnMarkerDeselected implements SchedulingMapViewEvent {
        public static final int $stable = 0;
        public static final OnMarkerDeselected INSTANCE = new OnMarkerDeselected();

        private OnMarkerDeselected() {
        }
    }
}
