package com.amazon.rabbit.android.presentation.loadingscreen;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxSdkWrapperImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: LoadingScreenInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenCommand;", "", "<init>", "()V", "StartTimer", CitiboxSdkWrapperImpl.TIMEOUT_REASON, "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenCommand$StartTimer;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenCommand$Timeout;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingScreenCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenCommand$StartTimer;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenCommand;", "timeoutInSecs", "", "progressIntervalInSecs", "<init>", "(II)V", "getTimeoutInSecs", "()I", "getProgressIntervalInSecs", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartTimer extends LoadingScreenCommand {
        public static final int $stable = 0;
        private final int progressIntervalInSecs;
        private final int timeoutInSecs;

        public StartTimer(int i2, int i3) {
            super(null);
            this.timeoutInSecs = i2;
            this.progressIntervalInSecs = i3;
        }

        public static /* synthetic */ StartTimer copy$default(StartTimer startTimer, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = startTimer.timeoutInSecs;
            }
            if ((i4 & 2) != 0) {
                i3 = startTimer.progressIntervalInSecs;
            }
            return startTimer.copy(i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTimeoutInSecs() {
            return this.timeoutInSecs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getProgressIntervalInSecs() {
            return this.progressIntervalInSecs;
        }

        public final StartTimer copy(int timeoutInSecs, int progressIntervalInSecs) {
            return new StartTimer(timeoutInSecs, progressIntervalInSecs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartTimer)) {
                return false;
            }
            StartTimer startTimer = (StartTimer) other;
            return this.timeoutInSecs == startTimer.timeoutInSecs && this.progressIntervalInSecs == startTimer.progressIntervalInSecs;
        }

        public final int getProgressIntervalInSecs() {
            return this.progressIntervalInSecs;
        }

        public final int getTimeoutInSecs() {
            return this.timeoutInSecs;
        }

        public int hashCode() {
            return Integer.hashCode(this.progressIntervalInSecs) + (Integer.hashCode(this.timeoutInSecs) * 31);
        }

        public String toString() {
            return ExternalValue$$ExternalSyntheticOutline0.m("StartTimer(timeoutInSecs=", this.timeoutInSecs, ", progressIntervalInSecs=", this.progressIntervalInSecs, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LoadingScreenInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenCommand$Timeout;", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenCommand;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Timeout extends LoadingScreenCommand {
        public static final int $stable = 0;
        public static final Timeout INSTANCE = new Timeout();

        private Timeout() {
            super(null);
        }
    }

    private LoadingScreenCommand() {
    }

    public /* synthetic */ LoadingScreenCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
