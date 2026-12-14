package com.amazon.rabbit.platform.tasks.taskhandlers;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineLaunchTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/taskhandlers/StateMachineLaunchInput;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_INPUT, "Lcom/google/gson/JsonElement;", "launchInBackground", "", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Z)V", "getStateMachineName", "()Ljava/lang/String;", "getStateMachineInput", "()Lcom/google/gson/JsonElement;", "getLaunchInBackground", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateMachineLaunchInput {
    public static final int $stable = 8;
    private final boolean launchInBackground;
    private final JsonElement stateMachineInput;
    private final String stateMachineName;

    public StateMachineLaunchInput(String stateMachineName, JsonElement stateMachineInput, boolean z2) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(stateMachineInput, "stateMachineInput");
        this.stateMachineName = stateMachineName;
        this.stateMachineInput = stateMachineInput;
        this.launchInBackground = z2;
    }

    public /* synthetic */ StateMachineLaunchInput(String str, JsonElement jsonElement, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonElement, (i2 & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ StateMachineLaunchInput copy$default(StateMachineLaunchInput stateMachineLaunchInput, String str, JsonElement jsonElement, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stateMachineLaunchInput.stateMachineName;
        }
        if ((i2 & 2) != 0) {
            jsonElement = stateMachineLaunchInput.stateMachineInput;
        }
        if ((i2 & 4) != 0) {
            z2 = stateMachineLaunchInput.launchInBackground;
        }
        return stateMachineLaunchInput.copy(str, jsonElement, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getStateMachineInput() {
        return this.stateMachineInput;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLaunchInBackground() {
        return this.launchInBackground;
    }

    public final StateMachineLaunchInput copy(String stateMachineName, JsonElement stateMachineInput, boolean launchInBackground) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(stateMachineInput, "stateMachineInput");
        return new StateMachineLaunchInput(stateMachineName, stateMachineInput, launchInBackground);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateMachineLaunchInput)) {
            return false;
        }
        StateMachineLaunchInput stateMachineLaunchInput = (StateMachineLaunchInput) other;
        return Intrinsics.areEqual(this.stateMachineName, stateMachineLaunchInput.stateMachineName) && Intrinsics.areEqual(this.stateMachineInput, stateMachineLaunchInput.stateMachineInput) && this.launchInBackground == stateMachineLaunchInput.launchInBackground;
    }

    public final boolean getLaunchInBackground() {
        return this.launchInBackground;
    }

    public final JsonElement getStateMachineInput() {
        return this.stateMachineInput;
    }

    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    public int hashCode() {
        return Boolean.hashCode(this.launchInBackground) + ((this.stateMachineInput.hashCode() + (this.stateMachineName.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.stateMachineName;
        JsonElement jsonElement = this.stateMachineInput;
        boolean z2 = this.launchInBackground;
        StringBuilder sb = new StringBuilder("StateMachineLaunchInput(stateMachineName=");
        sb.append(str);
        sb.append(", stateMachineInput=");
        sb.append(jsonElement);
        sb.append(", launchInBackground=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
