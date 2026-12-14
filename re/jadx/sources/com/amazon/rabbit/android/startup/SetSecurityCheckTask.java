package com.amazon.rabbit.android.startup;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.presentation.setup.RabbitDeviceAdministrator;
import com.amazon.rabbit.platform.scope.Scope;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.platform.tasks.Task;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartupTasks.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/startup/SetSecurityCheckTask;", "Lcom/amazon/rabbit/platform/tasks/Task;", "<init>", "()V", "deviceAdministrator", "Lcom/amazon/rabbit/android/presentation/setup/RabbitDeviceAdministrator;", "getDeviceAdministrator", "()Lcom/amazon/rabbit/android/presentation/setup/RabbitDeviceAdministrator;", "setDeviceAdministrator", "(Lcom/amazon/rabbit/android/presentation/setup/RabbitDeviceAdministrator;)V", "execute", "Lcom/google/gson/JsonElement;", HistoryManagerImpl.INPUT_KEY, "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SetSecurityCheckTask implements Task {
    public static final int $stable = 8;

    @Inject
    public RabbitDeviceAdministrator deviceAdministrator;

    public SetSecurityCheckTask() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public JsonElement execute(JsonElement input) {
        Intrinsics.checkNotNullParameter(input, "input");
        getDeviceAdministrator().setShouldDoSecurityCheck(input.getAsBoolean());
        return new JsonPrimitive(Boolean.TRUE);
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public /* bridge */ Object execute(JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
        return super.execute(jsonElement, scope, continuation);
    }

    public final RabbitDeviceAdministrator getDeviceAdministrator() {
        RabbitDeviceAdministrator rabbitDeviceAdministrator = this.deviceAdministrator;
        if (rabbitDeviceAdministrator != null) {
            return rabbitDeviceAdministrator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceAdministrator");
        return null;
    }

    public final void setDeviceAdministrator(RabbitDeviceAdministrator rabbitDeviceAdministrator) {
        Intrinsics.checkNotNullParameter(rabbitDeviceAdministrator, "<set-?>");
        this.deviceAdministrator = rabbitDeviceAdministrator;
    }
}
