package com.amazon.rabbit.android.dvic.presentation.loadingscreen;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoadingScreenInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/LoadingScreenViewState;", "", "<init>", "()V", "SetUp", "NetworkError", "Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/LoadingScreenViewState$NetworkError;", "Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/LoadingScreenViewState$SetUp;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingScreenViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/LoadingScreenViewState$NetworkError;", "Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/LoadingScreenViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NetworkError extends LoadingScreenViewState {
        public static final int $stable = 0;
        public static final NetworkError INSTANCE = new NetworkError();

        private NetworkError() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NetworkError);
        }

        public int hashCode() {
            return 2124523574;
        }

        public String toString() {
            return "NetworkError";
        }
    }

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/LoadingScreenViewState$SetUp;", "Lcom/amazon/rabbit/android/dvic/presentation/loadingscreen/LoadingScreenViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SetUp extends LoadingScreenViewState {
        public static final int $stable = 0;
        public static final SetUp INSTANCE = new SetUp();

        private SetUp() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SetUp);
        }

        public int hashCode() {
            return -2019901855;
        }

        public String toString() {
            return "SetUp";
        }
    }

    private LoadingScreenViewState() {
    }

    public /* synthetic */ LoadingScreenViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
