package com.amazon.rabbit.android.driversafety.hazardrefresh;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HazardRefreshPayload.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/driversafety/hazardrefresh/HazardRefreshPayload;", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/driversafety/hazardrefresh/HazardRefreshPayloadInput;", "<init>", "(Lcom/amazon/rabbit/android/driversafety/hazardrefresh/HazardRefreshPayloadInput;)V", "getInput", "()Lcom/amazon/rabbit/android/driversafety/hazardrefresh/HazardRefreshPayloadInput;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HazardRefreshPayload {
    private final HazardRefreshPayloadInput input;

    public HazardRefreshPayload(HazardRefreshPayloadInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.input = input;
    }

    public static /* synthetic */ HazardRefreshPayload copy$default(HazardRefreshPayload hazardRefreshPayload, HazardRefreshPayloadInput hazardRefreshPayloadInput, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            hazardRefreshPayloadInput = hazardRefreshPayload.input;
        }
        return hazardRefreshPayload.copy(hazardRefreshPayloadInput);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HazardRefreshPayloadInput getInput() {
        return this.input;
    }

    public final HazardRefreshPayload copy(HazardRefreshPayloadInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new HazardRefreshPayload(input);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HazardRefreshPayload) && Intrinsics.areEqual(this.input, ((HazardRefreshPayload) other).input);
    }

    public final HazardRefreshPayloadInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    public String toString() {
        return "HazardRefreshPayload(input=" + this.input + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
