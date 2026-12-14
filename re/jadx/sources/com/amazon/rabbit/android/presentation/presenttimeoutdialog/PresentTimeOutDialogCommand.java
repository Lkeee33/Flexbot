package com.amazon.rabbit.android.presentation.presenttimeoutdialog;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogCommand;", "", "<init>", "()V", "Complete", "StartCountDown", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogCommand$StartCountDown;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PresentTimeOutDialogCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogCommand;", "action", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;", "<init>", "(Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;)V", "getAction", "()Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends PresentTimeOutDialogCommand {
        public static final int $stable = 0;
        private final PresentTimeOutDialogAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(PresentTimeOutDialogAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, PresentTimeOutDialogAction presentTimeOutDialogAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                presentTimeOutDialogAction = complete.action;
            }
            return complete.copy(presentTimeOutDialogAction);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PresentTimeOutDialogAction getAction() {
            return this.action;
        }

        public final Complete copy(PresentTimeOutDialogAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Complete(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.action == ((Complete) other).action;
        }

        public final PresentTimeOutDialogAction getAction() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "Complete(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogCommand$StartCountDown;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogCommand;", "countDownInSecs", "", "<init>", "(J)V", "getCountDownInSecs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartCountDown extends PresentTimeOutDialogCommand {
        public static final int $stable = 0;
        private final long countDownInSecs;

        public StartCountDown(long j2) {
            super(null);
            this.countDownInSecs = j2;
        }

        public static /* synthetic */ StartCountDown copy$default(StartCountDown startCountDown, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = startCountDown.countDownInSecs;
            }
            return startCountDown.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getCountDownInSecs() {
            return this.countDownInSecs;
        }

        public final StartCountDown copy(long countDownInSecs) {
            return new StartCountDown(countDownInSecs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartCountDown) && this.countDownInSecs == ((StartCountDown) other).countDownInSecs;
        }

        public final long getCountDownInSecs() {
            return this.countDownInSecs;
        }

        public int hashCode() {
            return Long.hashCode(this.countDownInSecs);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.countDownInSecs, "StartCountDown(countDownInSecs=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private PresentTimeOutDialogCommand() {
    }

    public /* synthetic */ PresentTimeOutDialogCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
