package com.amazon.lastmile.mobile.tasks;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.aspects.AspectsInterpreter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: RemoteTaskRegistry.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\r\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0007HÆ\u0003J\r\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\nHÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\b\u0002\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\f\b\u0002\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/TaskDefinition;", "", AspectsInterpreter.RUNTIME_RESOURCE, "", "remoteAllowed", "", "inputClass", "Lkotlin/reflect/KClass;", "outputClass", "factory", "Lkotlin/Function0;", "<init>", "(Ljava/lang/String;ZLkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)V", "getArn", "()Ljava/lang/String;", "getRemoteAllowed", "()Z", "getInputClass", "()Lkotlin/reflect/KClass;", "getOutputClass", "getFactory", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TaskDefinition {
    public static final int $stable = 8;
    private final String arn;
    private final Function0<Object> factory;
    private final KClass<?> inputClass;
    private final KClass<?> outputClass;
    private final boolean remoteAllowed;

    public TaskDefinition(String arn, boolean z2, KClass<?> inputClass, KClass<?> outputClass, Function0<? extends Object> factory) {
        Intrinsics.checkNotNullParameter(arn, "arn");
        Intrinsics.checkNotNullParameter(inputClass, "inputClass");
        Intrinsics.checkNotNullParameter(outputClass, "outputClass");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.arn = arn;
        this.remoteAllowed = z2;
        this.inputClass = inputClass;
        this.outputClass = outputClass;
        this.factory = factory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaskDefinition copy$default(TaskDefinition taskDefinition, String str, boolean z2, KClass kClass, KClass kClass2, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = taskDefinition.arn;
        }
        if ((i2 & 2) != 0) {
            z2 = taskDefinition.remoteAllowed;
        }
        if ((i2 & 4) != 0) {
            kClass = taskDefinition.inputClass;
        }
        if ((i2 & 8) != 0) {
            kClass2 = taskDefinition.outputClass;
        }
        if ((i2 & 16) != 0) {
            function0 = taskDefinition.factory;
        }
        Function0 function1 = function0;
        KClass kClass3 = kClass;
        return taskDefinition.copy(str, z2, kClass3, kClass2, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getArn() {
        return this.arn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRemoteAllowed() {
        return this.remoteAllowed;
    }

    public final KClass<?> component3() {
        return this.inputClass;
    }

    public final KClass<?> component4() {
        return this.outputClass;
    }

    public final Function0<Object> component5() {
        return this.factory;
    }

    public final TaskDefinition copy(String arn, boolean remoteAllowed, KClass<?> inputClass, KClass<?> outputClass, Function0<? extends Object> factory) {
        Intrinsics.checkNotNullParameter(arn, "arn");
        Intrinsics.checkNotNullParameter(inputClass, "inputClass");
        Intrinsics.checkNotNullParameter(outputClass, "outputClass");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new TaskDefinition(arn, remoteAllowed, inputClass, outputClass, factory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskDefinition)) {
            return false;
        }
        TaskDefinition taskDefinition = (TaskDefinition) other;
        return Intrinsics.areEqual(this.arn, taskDefinition.arn) && this.remoteAllowed == taskDefinition.remoteAllowed && Intrinsics.areEqual(this.inputClass, taskDefinition.inputClass) && Intrinsics.areEqual(this.outputClass, taskDefinition.outputClass) && Intrinsics.areEqual(this.factory, taskDefinition.factory);
    }

    public final String getArn() {
        return this.arn;
    }

    public final Function0<Object> getFactory() {
        return this.factory;
    }

    public final KClass<?> getInputClass() {
        return this.inputClass;
    }

    public final KClass<?> getOutputClass() {
        return this.outputClass;
    }

    public final boolean getRemoteAllowed() {
        return this.remoteAllowed;
    }

    public int hashCode() {
        return this.factory.hashCode() + ((this.outputClass.hashCode() + ((this.inputClass.hashCode() + J$$ExternalSyntheticOutline0.m(this.arn.hashCode() * 31, 31, this.remoteAllowed)) * 31)) * 31);
    }

    public String toString() {
        String str = this.arn;
        boolean z2 = this.remoteAllowed;
        KClass<?> kClass = this.inputClass;
        KClass<?> kClass2 = this.outputClass;
        Function0<Object> function0 = this.factory;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("TaskDefinition(arn=", str, ", remoteAllowed=", ", inputClass=", z2);
        sbM.append(kClass);
        sbM.append(", outputClass=");
        sbM.append(kClass2);
        sbM.append(", factory=");
        sbM.append(function0);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
