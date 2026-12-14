package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.manualconfirm;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ManualConfirmContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState;", "", "<init>", "()V", "Setup", "ReloadFromBack", "NetworkError", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState$NetworkError;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState$ReloadFromBack;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState$Setup;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ManualConfirmViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState$NetworkError;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NetworkError extends ManualConfirmViewState {
        public static final int $stable = 0;
        public static final NetworkError INSTANCE = new NetworkError();

        private NetworkError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState$ReloadFromBack;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReloadFromBack extends ManualConfirmViewState {
        public static final int $stable = 0;
        public static final ReloadFromBack INSTANCE = new ReloadFromBack();

        private ReloadFromBack() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualConfirmContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState$Setup;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/manualconfirm/ManualConfirmViewState;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Setup extends ManualConfirmViewState {
        public static final int $stable = 0;
        public static final Setup INSTANCE = new Setup();

        private Setup() {
            super(null);
        }
    }

    private ManualConfirmViewState() {
    }

    public /* synthetic */ ManualConfirmViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
