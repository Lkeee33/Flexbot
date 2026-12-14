package com.amazon.rabbit.android.presentation.loadingscreen;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoadingScreenInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent;", "", "<init>", "()V", "ScreenLoaded", CommunicationMetricFailedReason.SUCCESS, "Error", "TimeoutElapsed", "OnTick", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$Error;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$OnTick;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$ScreenLoaded;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$Success;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$TimeoutElapsed;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingScreenEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$Error;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Error extends LoadingScreenEvent {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$OnTick;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent;", "progress", "", "<init>", "(I)V", "getProgress", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnTick extends LoadingScreenEvent {
        public static final int $stable = 0;
        private final int progress;

        public OnTick(int i2) {
            super(null);
            this.progress = i2;
        }

        public static /* synthetic */ OnTick copy$default(OnTick onTick, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = onTick.progress;
            }
            return onTick.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        public final OnTick copy(int progress) {
            return new OnTick(progress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnTick) && this.progress == ((OnTick) other).progress;
        }

        public final int getProgress() {
            return this.progress;
        }

        public int hashCode() {
            return Integer.hashCode(this.progress);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.progress, "OnTick(progress=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$ScreenLoaded;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLoaded extends LoadingScreenEvent {
        public static final int $stable = 0;
        public static final ScreenLoaded INSTANCE = new ScreenLoaded();

        private ScreenLoaded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$Success;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Success extends LoadingScreenEvent {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent$TimeoutElapsed;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TimeoutElapsed extends LoadingScreenEvent {
        public static final int $stable = 0;
        public static final TimeoutElapsed INSTANCE = new TimeoutElapsed();

        private TimeoutElapsed() {
            super(null);
        }
    }

    private LoadingScreenEvent() {
    }

    public /* synthetic */ LoadingScreenEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
