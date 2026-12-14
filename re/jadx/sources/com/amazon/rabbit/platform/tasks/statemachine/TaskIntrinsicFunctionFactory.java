package com.amazon.rabbit.platform.tasks.statemachine;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.platform.registry.Extension;
import com.amazon.rabbit.platform.registry.ExtensionRegistry;
import com.google.gson.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskIntrinsicFunction.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/TaskIntrinsicFunctionFactory;", "Lcom/amazon/rabbit/platform/registry/Extension$Factory;", "Lcom/amazon/rabbit/platform/tasks/statemachine/TaskIntrinsicFunction;", "", "<init>", "()V", "extensionRegistry", "Lcom/amazon/rabbit/platform/registry/ExtensionRegistry;", "getExtensionRegistry$RabbitPlatformInternal_Android_release", "()Lcom/amazon/rabbit/platform/registry/ExtensionRegistry;", "setExtensionRegistry$RabbitPlatformInternal_Android_release", "(Lcom/amazon/rabbit/platform/registry/ExtensionRegistry;)V", "create", "configuration", "Lcom/google/gson/JsonObject;", "data", "(Lcom/google/gson/JsonObject;Lkotlin/Unit;)Lcom/amazon/rabbit/platform/tasks/statemachine/TaskIntrinsicFunction;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TaskIntrinsicFunctionFactory implements Extension.Factory<TaskIntrinsicFunction, Unit> {
    public static final int $stable = 8;

    @Inject
    public ExtensionRegistry extensionRegistry;

    public TaskIntrinsicFunctionFactory() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.platform.registry.Extension.Factory
    public TaskIntrinsicFunction create(JsonObject configuration, Unit data) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new TaskIntrinsicFunction(getExtensionRegistry$RabbitPlatformInternal_Android_release());
    }

    public final ExtensionRegistry getExtensionRegistry$RabbitPlatformInternal_Android_release() {
        ExtensionRegistry extensionRegistry = this.extensionRegistry;
        if (extensionRegistry != null) {
            return extensionRegistry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extensionRegistry");
        return null;
    }

    public final void setExtensionRegistry$RabbitPlatformInternal_Android_release(ExtensionRegistry extensionRegistry) {
        Intrinsics.checkNotNullParameter(extensionRegistry, "<set-?>");
        this.extensionRegistry = extensionRegistry;
    }
}
