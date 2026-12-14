package com.amazon.rabbit.android.presentation.multiturn.waiting;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent;", "", "<init>", "()V", "Initiate", "StartItineraryRefresh", "OnCheckOut", "OnFailure", "OnNoRouteAfterRetries", "OnRouteAssigned", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$Initiate;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$OnCheckOut;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$OnFailure;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$OnNoRouteAfterRetries;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$OnRouteAssigned;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$StartItineraryRefresh;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MultiTurnWaitingEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$Initiate;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initiate extends MultiTurnWaitingEvent {
        public static final int $stable = 0;
        public static final Initiate INSTANCE = new Initiate();

        private Initiate() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$OnCheckOut;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnCheckOut extends MultiTurnWaitingEvent {
        public static final int $stable = 0;
        public static final OnCheckOut INSTANCE = new OnCheckOut();

        private OnCheckOut() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$OnFailure;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnFailure extends MultiTurnWaitingEvent {
        public static final int $stable = 0;
        public static final OnFailure INSTANCE = new OnFailure();

        private OnFailure() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$OnNoRouteAfterRetries;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnNoRouteAfterRetries extends MultiTurnWaitingEvent {
        public static final int $stable = 0;
        public static final OnNoRouteAfterRetries INSTANCE = new OnNoRouteAfterRetries();

        private OnNoRouteAfterRetries() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$OnRouteAssigned;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnRouteAssigned extends MultiTurnWaitingEvent {
        public static final int $stable = 0;
        public static final OnRouteAssigned INSTANCE = new OnRouteAssigned();

        private OnRouteAssigned() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnWaitingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent$StartItineraryRefresh;", "Lcom/amazon/rabbit/android/presentation/multiturn/waiting/MultiTurnWaitingEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartItineraryRefresh extends MultiTurnWaitingEvent {
        public static final int $stable = 0;
        public static final StartItineraryRefresh INSTANCE = new StartItineraryRefresh();

        private StartItineraryRefresh() {
            super(null);
        }
    }

    private MultiTurnWaitingEvent() {
    }

    public /* synthetic */ MultiTurnWaitingEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
