package com.amazon.rabbit.asl.interpreter;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;

/* JADX INFO: compiled from: Interpreter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/StateMachineCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "<init>", "()V", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StateMachineCancellationException extends CancellationException {
    public StateMachineCancellationException() {
        super("Cancelled");
    }
}
