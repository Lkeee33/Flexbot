package com.amazon.rabbit.platform.tasks;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineException.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/StateMachineException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "state", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "cause", "", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/Throwable;)V", "getState", "()Ljava/lang/String;", "getInput", "()Lcom/google/gson/JsonElement;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StateMachineException extends Exception {
    public static final int $stable = 8;
    private final JsonElement input;
    private final String state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateMachineException(String str, JsonElement jsonElement, Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.state = str;
        this.input = jsonElement;
    }

    public final JsonElement getInput() {
        return this.input;
    }

    public final String getState() {
        return this.state;
    }
}
