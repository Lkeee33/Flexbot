package com.amazon.flex.scheduling.instantoffers.ui.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.map.models.SchedulingMapAnnotation;
import com.amazon.flex.scheduling.mvi.ViewEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOfferViewEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent;", "Lcom/amazon/flex/scheduling/mvi/ViewEvent;", "AvailableNowToggleClick", "InfoButtonClicked", "MarkerClicked", "MarkerDeselected", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstantOfferViewEvent extends ViewEvent {

    /* JADX INFO: compiled from: InstantOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent$AvailableNowToggleClick;", "Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent;", "isAvailable", "", "<init>", "(Z)V", "()Z", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AvailableNowToggleClick implements InstantOfferViewEvent {
        public static final int $stable = 0;
        private final boolean isAvailable;

        public AvailableNowToggleClick(boolean z2) {
            this.isAvailable = z2;
        }

        /* JADX INFO: renamed from: isAvailable, reason: from getter */
        public final boolean getIsAvailable() {
            return this.isAvailable;
        }
    }

    /* JADX INFO: compiled from: InstantOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent$InfoButtonClicked;", "Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InfoButtonClicked implements InstantOfferViewEvent {
        public static final int $stable = 0;
        public static final InfoButtonClicked INSTANCE = new InfoButtonClicked();

        private InfoButtonClicked() {
        }
    }

    /* JADX INFO: compiled from: InstantOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent$MarkerClicked;", "Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent;", "schedulingMapAnnotation", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;)V", "getSchedulingMapAnnotation", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MarkerClicked implements InstantOfferViewEvent {
        public static final int $stable = 0;
        private final SchedulingMapAnnotation schedulingMapAnnotation;

        public MarkerClicked(SchedulingMapAnnotation schedulingMapAnnotation) {
            Intrinsics.checkNotNullParameter(schedulingMapAnnotation, "schedulingMapAnnotation");
            this.schedulingMapAnnotation = schedulingMapAnnotation;
        }

        public final SchedulingMapAnnotation getSchedulingMapAnnotation() {
            return this.schedulingMapAnnotation;
        }
    }

    /* JADX INFO: compiled from: InstantOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent$MarkerDeselected;", "Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/InstantOfferViewEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MarkerDeselected implements InstantOfferViewEvent {
        public static final int $stable = 0;
        public static final MarkerDeselected INSTANCE = new MarkerDeselected();

        private MarkerDeselected() {
        }
    }
}
