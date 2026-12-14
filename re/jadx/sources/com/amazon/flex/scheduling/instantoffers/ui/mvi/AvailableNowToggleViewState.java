package com.amazon.flex.scheduling.instantoffers.ui.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewState;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOfferViewState.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/AvailableNowToggleViewState;", "Lcom/amazon/flex/scheduling/mvi/ViewState;", "Available", "Unavailable", "OnFailure", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AvailableNowToggleViewState extends ViewState {

    /* JADX INFO: compiled from: InstantOfferViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/AvailableNowToggleViewState$Available;", "Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/AvailableNowToggleViewState;", "availableUntil", "", "<init>", "(Ljava/lang/Long;)V", "getAvailableUntil", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/AvailableNowToggleViewState$Available;", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Available implements AvailableNowToggleViewState {
        public static final int $stable = 0;
        private final Long availableUntil;

        public Available(Long l2) {
            this.availableUntil = l2;
        }

        public static /* synthetic */ Available copy$default(Available available, Long l2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                l2 = available.availableUntil;
            }
            return available.copy(l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getAvailableUntil() {
            return this.availableUntil;
        }

        public final Available copy(Long availableUntil) {
            return new Available(availableUntil);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Available) && Intrinsics.areEqual(this.availableUntil, ((Available) other).availableUntil);
        }

        public final Long getAvailableUntil() {
            return this.availableUntil;
        }

        public int hashCode() {
            Long l2 = this.availableUntil;
            if (l2 == null) {
                return 0;
            }
            return l2.hashCode();
        }

        public String toString() {
            return "Available(availableUntil=" + this.availableUntil + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: InstantOfferViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/AvailableNowToggleViewState$OnFailure;", "Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/AvailableNowToggleViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnFailure implements AvailableNowToggleViewState {
        public static final int $stable = 0;
        public static final OnFailure INSTANCE = new OnFailure();

        private OnFailure() {
        }
    }

    /* JADX INFO: compiled from: InstantOfferViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/AvailableNowToggleViewState$Unavailable;", "Lcom/amazon/flex/scheduling/instantoffers/ui/mvi/AvailableNowToggleViewState;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unavailable implements AvailableNowToggleViewState {
        public static final int $stable = 0;
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
        }
    }
}
