package com.amazon.rabbit.android.presentation.checkout;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CheckOutInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent;", "", "<init>", "()V", "CheckOutButtonClicked", "OnFailure", "StartCountdownTimer", "OnTimerEnd", "Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent$CheckOutButtonClicked;", "Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent$OnFailure;", "Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent$OnTimerEnd;", "Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent$StartCountdownTimer;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CheckOutEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: CheckOutInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent$CheckOutButtonClicked;", "Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckOutButtonClicked extends CheckOutEvent {
        public static final int $stable = 0;
        public static final CheckOutButtonClicked INSTANCE = new CheckOutButtonClicked();

        private CheckOutButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CheckOutInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent$OnFailure;", "Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnFailure extends CheckOutEvent {
        public static final int $stable = 0;
        public static final OnFailure INSTANCE = new OnFailure();

        private OnFailure() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CheckOutInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent$OnTimerEnd;", "Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnTimerEnd extends CheckOutEvent {
        public static final int $stable = 0;
        public static final OnTimerEnd INSTANCE = new OnTimerEnd();

        private OnTimerEnd() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CheckOutInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent$StartCountdownTimer;", "Lcom/amazon/rabbit/android/presentation/checkout/CheckOutEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartCountdownTimer extends CheckOutEvent {
        public static final int $stable = 0;
        public static final StartCountdownTimer INSTANCE = new StartCountdownTimer();

        private StartCountdownTimer() {
            super(null);
        }
    }

    private CheckOutEvent() {
    }

    public /* synthetic */ CheckOutEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
