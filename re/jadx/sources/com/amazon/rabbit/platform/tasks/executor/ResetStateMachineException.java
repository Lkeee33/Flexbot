package com.amazon.rabbit.platform.tasks.executor;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineTaskDispatcherInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00060\u0001j\u0002`\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/executor/ResetStateMachineException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "restart", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "keepHistory", "<init>", "(ZLcom/google/gson/JsonElement;Z)V", "getRestart", "()Z", "getInput", "()Lcom/google/gson/JsonElement;", "getKeepHistory", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ResetStateMachineException extends CancellationException {
    public static final int $stable = 8;
    private final JsonElement input;
    private final boolean keepHistory;
    private final boolean restart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResetStateMachineException(boolean z2, JsonElement input, boolean z3) {
        super("Restart StateMachine");
        Intrinsics.checkNotNullParameter(input, "input");
        this.restart = z2;
        this.input = input;
        this.keepHistory = z3;
    }

    public /* synthetic */ ResetStateMachineException(boolean z2, JsonElement jsonElement, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, jsonElement, (i2 & 4) != 0 ? true : z3);
    }

    public static /* synthetic */ ResetStateMachineException copy$default(ResetStateMachineException resetStateMachineException, boolean z2, JsonElement jsonElement, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = resetStateMachineException.restart;
        }
        if ((i2 & 2) != 0) {
            jsonElement = resetStateMachineException.input;
        }
        if ((i2 & 4) != 0) {
            z3 = resetStateMachineException.keepHistory;
        }
        return resetStateMachineException.copy(z2, jsonElement, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRestart() {
        return this.restart;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getKeepHistory() {
        return this.keepHistory;
    }

    public final ResetStateMachineException copy(boolean restart, JsonElement input, boolean keepHistory) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new ResetStateMachineException(restart, input, keepHistory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResetStateMachineException)) {
            return false;
        }
        ResetStateMachineException resetStateMachineException = (ResetStateMachineException) other;
        return this.restart == resetStateMachineException.restart && Intrinsics.areEqual(this.input, resetStateMachineException.input) && this.keepHistory == resetStateMachineException.keepHistory;
    }

    public final JsonElement getInput() {
        return this.input;
    }

    public final boolean getKeepHistory() {
        return this.keepHistory;
    }

    public final boolean getRestart() {
        return this.restart;
    }

    public int hashCode() {
        return Boolean.hashCode(this.keepHistory) + ((this.input.hashCode() + (Boolean.hashCode(this.restart) * 31)) * 31);
    }

    @Override // java.lang.Throwable
    public String toString() {
        boolean z2 = this.restart;
        JsonElement jsonElement = this.input;
        boolean z3 = this.keepHistory;
        StringBuilder sb = new StringBuilder("ResetStateMachineException(restart=");
        sb.append(z2);
        sb.append(", input=");
        sb.append(jsonElement);
        sb.append(", keepHistory=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
