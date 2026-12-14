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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/StateResult;", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "result", "<init>", "(Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;)V", "getInput", "()Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "getResult", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateResult {
    public static final int $stable = 8;
    private final Interpreter.Step input;
    private final Interpreter.Step result;

    public StateResult(Interpreter.Step input, Interpreter.Step result) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(result, "result");
        this.input = input;
        this.result = result;
    }

    public static /* synthetic */ StateResult copy$default(StateResult stateResult, Interpreter.Step step, Interpreter.Step step2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            step = stateResult.input;
        }
        if ((i2 & 2) != 0) {
            step2 = stateResult.result;
        }
        return stateResult.copy(step, step2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Interpreter.Step getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Interpreter.Step getResult() {
        return this.result;
    }

    public final StateResult copy(Interpreter.Step input, Interpreter.Step result) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(result, "result");
        return new StateResult(input, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateResult)) {
            return false;
        }
        StateResult stateResult = (StateResult) other;
        return Intrinsics.areEqual(this.input, stateResult.input) && Intrinsics.areEqual(this.result, stateResult.result);
    }

    public final Interpreter.Step getInput() {
        return this.input;
    }

    public final Interpreter.Step getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.result.hashCode() + (this.input.hashCode() * 31);
    }

    public String toString() {
        return "StateResult(input=" + this.input + ", result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
