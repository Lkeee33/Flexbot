package com.amazon.lastmile.mobile.tasks;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: TaskPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/TaskRegistryEntry;", "", "inputClass", "Lkotlin/reflect/KClass;", "factory", "Lkotlin/Function0;", "Lcom/amazon/lastmile/mobile/tasks/TaskPresenter;", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)V", "getInputClass", "()Lkotlin/reflect/KClass;", "getFactory", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TaskRegistryEntry {
    public static final int $stable = 8;
    private final Function0<TaskPresenter<?>> factory;
    private final KClass<?> inputClass;

    /* JADX WARN: Multi-variable type inference failed */
    public TaskRegistryEntry(KClass<?> inputClass, Function0<? extends TaskPresenter<?>> factory) {
        Intrinsics.checkNotNullParameter(inputClass, "inputClass");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.inputClass = inputClass;
        this.factory = factory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaskRegistryEntry copy$default(TaskRegistryEntry taskRegistryEntry, KClass kClass, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            kClass = taskRegistryEntry.inputClass;
        }
        if ((i2 & 2) != 0) {
            function0 = taskRegistryEntry.factory;
        }
        return taskRegistryEntry.copy(kClass, function0);
    }

    public final KClass<?> component1() {
        return this.inputClass;
    }

    public final Function0<TaskPresenter<?>> component2() {
        return this.factory;
    }

    public final TaskRegistryEntry copy(KClass<?> inputClass, Function0<? extends TaskPresenter<?>> factory) {
        Intrinsics.checkNotNullParameter(inputClass, "inputClass");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new TaskRegistryEntry(inputClass, factory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskRegistryEntry)) {
            return false;
        }
        TaskRegistryEntry taskRegistryEntry = (TaskRegistryEntry) other;
        return Intrinsics.areEqual(this.inputClass, taskRegistryEntry.inputClass) && Intrinsics.areEqual(this.factory, taskRegistryEntry.factory);
    }

    public final Function0<TaskPresenter<?>> getFactory() {
        return this.factory;
    }

    public final KClass<?> getInputClass() {
        return this.inputClass;
    }

    public int hashCode() {
        return this.factory.hashCode() + (this.inputClass.hashCode() * 31);
    }

    public String toString() {
        return "TaskRegistryEntry(inputClass=" + this.inputClass + ", factory=" + this.factory + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
