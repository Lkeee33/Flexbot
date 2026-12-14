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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent;", "", "<init>", "()V", "ButtonClicked", "CountDownTick", "CountDownFinished", "ToggleCountDown", "CloseDialog", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$CloseDialog;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$CountDownFinished;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$CountDownTick;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$ToggleCountDown;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PresentTimeOutDialogEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent;", "action", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;", "<init>", "(Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;)V", "getAction", "()Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ButtonClicked extends PresentTimeOutDialogEvent {
        public static final int $stable = 0;
        private final PresentTimeOutDialogAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonClicked(PresentTimeOutDialogAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ ButtonClicked copy$default(ButtonClicked buttonClicked, PresentTimeOutDialogAction presentTimeOutDialogAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                presentTimeOutDialogAction = buttonClicked.action;
            }
            return buttonClicked.copy(presentTimeOutDialogAction);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PresentTimeOutDialogAction getAction() {
            return this.action;
        }

        public final ButtonClicked copy(PresentTimeOutDialogAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new ButtonClicked(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ButtonClicked) && this.action == ((ButtonClicked) other).action;
        }

        public final PresentTimeOutDialogAction getAction() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "ButtonClicked(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$CloseDialog;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseDialog extends PresentTimeOutDialogEvent {
        public static final int $stable = 0;
        public static final CloseDialog INSTANCE = new CloseDialog();

        private CloseDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$CountDownFinished;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CountDownFinished extends PresentTimeOutDialogEvent {
        public static final int $stable = 0;
        public static final CountDownFinished INSTANCE = new CountDownFinished();

        private CountDownFinished() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$CountDownTick;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent;", "timeInSecs", "", "<init>", "(J)V", "getTimeInSecs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CountDownTick extends PresentTimeOutDialogEvent {
        public static final int $stable = 0;
        private final long timeInSecs;

        public CountDownTick(long j2) {
            super(null);
            this.timeInSecs = j2;
        }

        public static /* synthetic */ CountDownTick copy$default(CountDownTick countDownTick, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = countDownTick.timeInSecs;
            }
            return countDownTick.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimeInSecs() {
            return this.timeInSecs;
        }

        public final CountDownTick copy(long timeInSecs) {
            return new CountDownTick(timeInSecs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CountDownTick) && this.timeInSecs == ((CountDownTick) other).timeInSecs;
        }

        public final long getTimeInSecs() {
            return this.timeInSecs;
        }

        public int hashCode() {
            return Long.hashCode(this.timeInSecs);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.timeInSecs, "CountDownTick(timeInSecs=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PresentTimeOutDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent$ToggleCountDown;", "Lcom/amazon/rabbit/android/presentation/presenttimeoutdialog/PresentTimeOutDialogEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ToggleCountDown extends PresentTimeOutDialogEvent {
        public static final int $stable = 0;
        public static final ToggleCountDown INSTANCE = new ToggleCountDown();

        private ToggleCountDown() {
            super(null);
        }
    }

    private PresentTimeOutDialogEvent() {
    }

    public /* synthetic */ PresentTimeOutDialogEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
