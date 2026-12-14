package com.amazon.rabbit.android.presentation.multiturn.failure;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MultiTurnFailureInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent;", "", "<init>", "()V", "Initiate", "OnRefreshRoutes", "OnCheckOut", "Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent$Initiate;", "Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent$OnCheckOut;", "Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent$OnRefreshRoutes;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MultiTurnFailureEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MultiTurnFailureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent$Initiate;", "Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initiate extends MultiTurnFailureEvent {
        public static final int $stable = 0;
        public static final Initiate INSTANCE = new Initiate();

        private Initiate() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnFailureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent$OnCheckOut;", "Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnCheckOut extends MultiTurnFailureEvent {
        public static final int $stable = 0;
        public static final OnCheckOut INSTANCE = new OnCheckOut();

        private OnCheckOut() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiTurnFailureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent$OnRefreshRoutes;", "Lcom/amazon/rabbit/android/presentation/multiturn/failure/MultiTurnFailureEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnRefreshRoutes extends MultiTurnFailureEvent {
        public static final int $stable = 0;
        public static final OnRefreshRoutes INSTANCE = new OnRefreshRoutes();

        private OnRefreshRoutes() {
            super(null);
        }
    }

    private MultiTurnFailureEvent() {
    }

    public /* synthetic */ MultiTurnFailureEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
