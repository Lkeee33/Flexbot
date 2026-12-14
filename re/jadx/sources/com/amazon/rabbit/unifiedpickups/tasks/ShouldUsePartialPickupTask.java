package com.amazon.rabbit.unifiedpickups.tasks;

import androidx.annotation.VisibleForTesting;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.scope.Scope;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.platform.tasks.Task;
import com.amazon.rabbit.unifiedpickups.gating.DoorstepPickupProductDetailsGate;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShouldUsePartialPickupTask.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/tasks/ShouldUsePartialPickupTask;", "Lcom/amazon/rabbit/platform/tasks/Task;", "<init>", "()V", "gate", "Lcom/amazon/rabbit/unifiedpickups/gating/DoorstepPickupProductDetailsGate;", "(Lcom/amazon/rabbit/unifiedpickups/gating/DoorstepPickupProductDetailsGate;)V", "gson", "Lcom/google/gson/Gson;", "getGate$RabbitUnifiedPickups_Kotlin_release", "()Lcom/amazon/rabbit/unifiedpickups/gating/DoorstepPickupProductDetailsGate;", "setGate$RabbitUnifiedPickups_Kotlin_release", "execute", "Lcom/google/gson/JsonElement;", HistoryManagerImpl.INPUT_KEY, "ShouldUsePartialPickupOutput", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShouldUsePartialPickupTask implements Task {

    @Inject
    public DoorstepPickupProductDetailsGate gate;
    private final Gson gson;

    /* JADX INFO: compiled from: ShouldUsePartialPickupTask.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/tasks/ShouldUsePartialPickupTask$ShouldUsePartialPickupOutput;", "", "shouldUsePartialPickup", "", "<init>", "(Z)V", "getShouldUsePartialPickup", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShouldUsePartialPickupOutput {
        private final boolean shouldUsePartialPickup;

        public ShouldUsePartialPickupOutput(boolean z2) {
            this.shouldUsePartialPickup = z2;
        }

        public static /* synthetic */ ShouldUsePartialPickupOutput copy$default(ShouldUsePartialPickupOutput shouldUsePartialPickupOutput, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = shouldUsePartialPickupOutput.shouldUsePartialPickup;
            }
            return shouldUsePartialPickupOutput.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShouldUsePartialPickup() {
            return this.shouldUsePartialPickup;
        }

        public final ShouldUsePartialPickupOutput copy(boolean shouldUsePartialPickup) {
            return new ShouldUsePartialPickupOutput(shouldUsePartialPickup);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShouldUsePartialPickupOutput) && this.shouldUsePartialPickup == ((ShouldUsePartialPickupOutput) other).shouldUsePartialPickup;
        }

        public final boolean getShouldUsePartialPickup() {
            return this.shouldUsePartialPickup;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldUsePartialPickup);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ShouldUsePartialPickupOutput(shouldUsePartialPickup=", CrashDetailKeys.CLOSED_PARENTHESIS, this.shouldUsePartialPickup);
        }
    }

    public ShouldUsePartialPickupTask() {
        this.gson = new Gson();
        DaggerAndroid.inject(this);
    }

    @VisibleForTesting
    public ShouldUsePartialPickupTask(DoorstepPickupProductDetailsGate gate) {
        Intrinsics.checkNotNullParameter(gate, "gate");
        this.gson = new Gson();
        setGate$RabbitUnifiedPickups_Kotlin_release(gate);
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public JsonElement execute(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        JsonElement jsonTree = this.gson.toJsonTree(new ShouldUsePartialPickupOutput(getGate$RabbitUnifiedPickups_Kotlin_release().isShowDoorstepPickupProductDetailsP2Enabled()));
        Intrinsics.checkNotNullExpressionValue(jsonTree, "toJsonTree(...)");
        return jsonTree;
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public /* bridge */ Object execute(JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
        return super.execute(jsonElement, scope, continuation);
    }

    public final DoorstepPickupProductDetailsGate getGate$RabbitUnifiedPickups_Kotlin_release() {
        DoorstepPickupProductDetailsGate doorstepPickupProductDetailsGate = this.gate;
        if (doorstepPickupProductDetailsGate != null) {
            return doorstepPickupProductDetailsGate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gate");
        return null;
    }

    public final void setGate$RabbitUnifiedPickups_Kotlin_release(DoorstepPickupProductDetailsGate doorstepPickupProductDetailsGate) {
        Intrinsics.checkNotNullParameter(doorstepPickupProductDetailsGate, "<set-?>");
        this.gate = doorstepPickupProductDetailsGate;
    }
}
