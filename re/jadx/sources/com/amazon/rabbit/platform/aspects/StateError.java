package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.Interpreter;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateAspectHandler.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/StateError;", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "error", "", "<init>", "(Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;Ljava/lang/Throwable;)V", "getInput", "()Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateError {
    public static final int $stable = 8;
    private final Throwable error;
    private final Interpreter.Step input;

    public StateError(Interpreter.Step input, Throwable error) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(error, "error");
        this.input = input;
        this.error = error;
    }

    public static /* synthetic */ StateError copy$default(StateError stateError, Interpreter.Step step, Throwable th, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            step = stateError.input;
        }
        if ((i2 & 2) != 0) {
            th = stateError.error;
        }
        return stateError.copy(step, th);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Interpreter.Step getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    public final StateError copy(Interpreter.Step input, Throwable error) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(error, "error");
        return new StateError(input, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateError)) {
            return false;
        }
        StateError stateError = (StateError) other;
        return Intrinsics.areEqual(this.input, stateError.input) && Intrinsics.areEqual(this.error, stateError.error);
    }

    public final Throwable getError() {
        return this.error;
    }

    public final Interpreter.Step getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.error.hashCode() + (this.input.hashCode() * 31);
    }

    public String toString() {
        return "StateError(input=" + this.input + ", error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
