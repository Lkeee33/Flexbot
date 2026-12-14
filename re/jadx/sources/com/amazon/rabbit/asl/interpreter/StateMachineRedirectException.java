package com.amazon.rabbit.asl.interpreter;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Interpreter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/StateMachineRedirectException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "step", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "<init>", "(Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;)V", "getStep", "()Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StateMachineRedirectException extends CancellationException {
    private final Interpreter.Step step;

    /* JADX WARN: Multi-variable type inference failed */
    public StateMachineRedirectException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public StateMachineRedirectException(Interpreter.Step step) {
        super("Redirect");
        this.step = step;
    }

    public /* synthetic */ StateMachineRedirectException(Interpreter.Step step, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : step);
    }

    public final Interpreter.Step getStep() {
        return this.step;
    }
}
