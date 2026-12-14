package com.amazon.rabbit.pickup.workflow.task;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetermineNextExtensionTask.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution;", "", "name", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getName", "()Ljava/lang/String;", "getInput", "()Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExtensionExecution {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final JsonElement input;
    private final String name;

    /* JADX INFO: compiled from: DetermineNextExtensionTask.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution$Companion;", "", "<init>", "()V", "workComplete", "Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution;", "getWorkComplete", "()Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution;", "workFailed", "reason", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ExtensionExecution getWorkComplete() {
            return new ExtensionExecution("COMPLETED", new JsonObject());
        }

        public final ExtensionExecution workFailed(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("reason", reason);
            return new ExtensionExecution("FAILED", jsonObject);
        }
    }

    public ExtensionExecution(String name, JsonElement input) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(input, "input");
        this.name = name;
        this.input = input;
    }

    public static /* synthetic */ ExtensionExecution copy$default(ExtensionExecution extensionExecution, String str, JsonElement jsonElement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = extensionExecution.name;
        }
        if ((i2 & 2) != 0) {
            jsonElement = extensionExecution.input;
        }
        return extensionExecution.copy(str, jsonElement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getInput() {
        return this.input;
    }

    public final ExtensionExecution copy(String name, JsonElement input) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(input, "input");
        return new ExtensionExecution(name, input);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionExecution)) {
            return false;
        }
        ExtensionExecution extensionExecution = (ExtensionExecution) other;
        return Intrinsics.areEqual(this.name, extensionExecution.name) && Intrinsics.areEqual(this.input, extensionExecution.input);
    }

    public final JsonElement getInput() {
        return this.input;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.input.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "ExtensionExecution(name=" + this.name + ", input=" + this.input + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
