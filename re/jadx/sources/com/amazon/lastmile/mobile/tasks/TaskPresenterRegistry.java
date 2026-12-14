package com.amazon.lastmile.mobile.tasks;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskPresenterRegistry.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/TaskPresenterRegistry;", "", "taskPresenterRegistry", "", "", "Lcom/amazon/lastmile/mobile/tasks/TaskRegistryEntry;", "<init>", "(Ljava/util/Map;)V", "getTaskPresenterRegistry$impl_release", "()Ljava/util/Map;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TaskPresenterRegistry {
    public static final int $stable = 8;
    private final Map<String, TaskRegistryEntry> taskPresenterRegistry;

    public TaskPresenterRegistry(Map<String, TaskRegistryEntry> taskPresenterRegistry) {
        Intrinsics.checkNotNullParameter(taskPresenterRegistry, "taskPresenterRegistry");
        this.taskPresenterRegistry = taskPresenterRegistry;
    }

    public final Map<String, TaskRegistryEntry> getTaskPresenterRegistry$impl_release() {
        return this.taskPresenterRegistry;
    }
}
