package com.amazon.rabbit.android.onroad.presentation.stopsummary;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StopSummaryInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent;", "", "<init>", "()V", "Initialize", "ReattemptButtonClicked", "SetupRootNode", "OnExitButtonClicked", "BridgeToWorkButtonClicked", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$BridgeToWorkButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$Initialize;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$OnExitButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$ReattemptButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$SetupRootNode;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StopSummaryEvent {

    /* JADX INFO: compiled from: StopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$BridgeToWorkButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BridgeToWorkButtonClicked extends StopSummaryEvent {
        public static final BridgeToWorkButtonClicked INSTANCE = new BridgeToWorkButtonClicked();

        private BridgeToWorkButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$Initialize;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends StopSummaryEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$OnExitButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnExitButtonClicked extends StopSummaryEvent {
        public static final OnExitButtonClicked INSTANCE = new OnExitButtonClicked();

        private OnExitButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$ReattemptButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReattemptButtonClicked extends StopSummaryEvent {
        public static final ReattemptButtonClicked INSTANCE = new ReattemptButtonClicked();

        private ReattemptButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent$SetupRootNode;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryEvent;", "isOneClickExitSupportedForStop", "", "<init>", "(Z)V", "isOneClickExitSupportedForStop$RabbitAndroidOnRoad_release", "()Z", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SetupRootNode extends StopSummaryEvent {
        private final boolean isOneClickExitSupportedForStop;

        public SetupRootNode(boolean z2) {
            super(null);
            this.isOneClickExitSupportedForStop = z2;
        }

        /* JADX INFO: renamed from: isOneClickExitSupportedForStop$RabbitAndroidOnRoad_release, reason: from getter */
        public final boolean getIsOneClickExitSupportedForStop() {
            return this.isOneClickExitSupportedForStop;
        }
    }

    private StopSummaryEvent() {
    }

    public /* synthetic */ StopSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
