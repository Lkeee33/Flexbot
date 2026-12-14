package com.amazon.flex.scheduling.offers.replacement.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.flex.scheduling.mvi.ViewEvent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\u0082\u0001\n\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "Lcom/amazon/flex/scheduling/mvi/ViewEvent;", "Initialize", "AcceptTapped", "DeclineTapped", "CloseTapped", "DeliveryRequestFaqTapped", "LargeVehicleInfoTapped", "TimerTicked", "TimerExpired", "DismissAnimationCompleted", "ResultHandled", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$AcceptTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$CloseTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$DeclineTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$DeliveryRequestFaqTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$DismissAnimationCompleted;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$Initialize;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$LargeVehicleInfoTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$ResultHandled;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$TimerExpired;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$TimerTicked;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReplacementOfferViewEvent extends ViewEvent {

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$AcceptTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AcceptTapped implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final AcceptTapped INSTANCE = new AcceptTapped();

        private AcceptTapped() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AcceptTapped);
        }

        public int hashCode() {
            return -1109894890;
        }

        public String toString() {
            return "AcceptTapped";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$CloseTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CloseTapped implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final CloseTapped INSTANCE = new CloseTapped();

        private CloseTapped() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CloseTapped);
        }

        public int hashCode() {
            return 1885549314;
        }

        public String toString() {
            return "CloseTapped";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$DeclineTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DeclineTapped implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final DeclineTapped INSTANCE = new DeclineTapped();

        private DeclineTapped() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeclineTapped);
        }

        public int hashCode() {
            return 1967317504;
        }

        public String toString() {
            return "DeclineTapped";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$DeliveryRequestFaqTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DeliveryRequestFaqTapped implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final DeliveryRequestFaqTapped INSTANCE = new DeliveryRequestFaqTapped();

        private DeliveryRequestFaqTapped() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeliveryRequestFaqTapped);
        }

        public int hashCode() {
            return -907444247;
        }

        public String toString() {
            return "DeliveryRequestFaqTapped";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$DismissAnimationCompleted;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DismissAnimationCompleted implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final DismissAnimationCompleted INSTANCE = new DismissAnimationCompleted();

        private DismissAnimationCompleted() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DismissAnimationCompleted);
        }

        public int hashCode() {
            return -1451332817;
        }

        public String toString() {
            return "DismissAnimationCompleted";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$Initialize;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return 648884082;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$LargeVehicleInfoTapped;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LargeVehicleInfoTapped implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final LargeVehicleInfoTapped INSTANCE = new LargeVehicleInfoTapped();

        private LargeVehicleInfoTapped() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LargeVehicleInfoTapped);
        }

        public int hashCode() {
            return -883668979;
        }

        public String toString() {
            return "LargeVehicleInfoTapped";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$ResultHandled;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ResultHandled implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final ResultHandled INSTANCE = new ResultHandled();

        private ResultHandled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ResultHandled);
        }

        public int hashCode() {
            return -1439845059;
        }

        public String toString() {
            return "ResultHandled";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$TimerExpired;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TimerExpired implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        public static final TimerExpired INSTANCE = new TimerExpired();

        private TimerExpired() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TimerExpired);
        }

        public int hashCode() {
            return -1342282878;
        }

        public String toString() {
            return "TimerExpired";
        }
    }

    /* JADX INFO: compiled from: ReplacementOfferViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent$TimerTicked;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementOfferViewEvent;", "remainingSeconds", "", "<init>", "(I)V", "getRemainingSeconds", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TimerTicked implements ReplacementOfferViewEvent {
        public static final int $stable = 0;
        private final int remainingSeconds;

        public TimerTicked(int i2) {
            this.remainingSeconds = i2;
        }

        public static /* synthetic */ TimerTicked copy$default(TimerTicked timerTicked, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = timerTicked.remainingSeconds;
            }
            return timerTicked.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRemainingSeconds() {
            return this.remainingSeconds;
        }

        public final TimerTicked copy(int remainingSeconds) {
            return new TimerTicked(remainingSeconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimerTicked) && this.remainingSeconds == ((TimerTicked) other).remainingSeconds;
        }

        public final int getRemainingSeconds() {
            return this.remainingSeconds;
        }

        public int hashCode() {
            return Integer.hashCode(this.remainingSeconds);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.remainingSeconds, "TimerTicked(remainingSeconds=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
