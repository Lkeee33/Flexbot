package com.amazon.rabbit.android.shared.callsupport;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallSupportInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportViewState;", "", "buttonState", "Lcom/amazon/rabbit/android/shared/callsupport/CallSupportViewState$ButtonState;", "waitTime", "", "<init>", "(Lcom/amazon/rabbit/android/shared/callsupport/CallSupportViewState$ButtonState;I)V", "getButtonState", "()Lcom/amazon/rabbit/android/shared/callsupport/CallSupportViewState$ButtonState;", "getWaitTime", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ButtonState", "Companion", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CallSupportViewState {
    public static final int $stable = 0;
    public static final int UNKNOWN_WAIT_TIME = -1;
    private final ButtonState buttonState;
    private final int waitTime;

    /* JADX INFO: compiled from: CallSupportInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/shared/callsupport/CallSupportViewState$ButtonState;", "", "<init>", "(Ljava/lang/String;I)V", "CLICK_TO_CALL", "CALL_REQUESTED", "DIRECT_CALL", "END_CALL", "SDS_WEBVIEW", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ButtonState {
        CLICK_TO_CALL,
        CALL_REQUESTED,
        DIRECT_CALL,
        END_CALL,
        SDS_WEBVIEW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ButtonState> getEntries() {
            return $ENTRIES;
        }
    }

    public CallSupportViewState(ButtonState buttonState, int i2) {
        Intrinsics.checkNotNullParameter(buttonState, "buttonState");
        this.buttonState = buttonState;
        this.waitTime = i2;
    }

    public static /* synthetic */ CallSupportViewState copy$default(CallSupportViewState callSupportViewState, ButtonState buttonState, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            buttonState = callSupportViewState.buttonState;
        }
        if ((i3 & 2) != 0) {
            i2 = callSupportViewState.waitTime;
        }
        return callSupportViewState.copy(buttonState, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ButtonState getButtonState() {
        return this.buttonState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWaitTime() {
        return this.waitTime;
    }

    public final CallSupportViewState copy(ButtonState buttonState, int waitTime) {
        Intrinsics.checkNotNullParameter(buttonState, "buttonState");
        return new CallSupportViewState(buttonState, waitTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallSupportViewState)) {
            return false;
        }
        CallSupportViewState callSupportViewState = (CallSupportViewState) other;
        return this.buttonState == callSupportViewState.buttonState && this.waitTime == callSupportViewState.waitTime;
    }

    public final ButtonState getButtonState() {
        return this.buttonState;
    }

    public final int getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        return Integer.hashCode(this.waitTime) + (this.buttonState.hashCode() * 31);
    }

    public String toString() {
        return "CallSupportViewState(buttonState=" + this.buttonState + ", waitTime=" + this.waitTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
