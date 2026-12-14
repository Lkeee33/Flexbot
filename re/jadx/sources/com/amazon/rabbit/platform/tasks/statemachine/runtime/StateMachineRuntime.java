package com.amazon.rabbit.platform.tasks.statemachine.runtime;

import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.performance.TtidLifecycleHandler;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.asl.interpreter.StateMachineListener;
import com.amazon.rabbit.brics.Router;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: StateMachineRuntimeInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0004H&J \u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H&J*\u0010\u0011\u001a\u00020\u00062 \u0010\u0012\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013j\u0004\u0018\u0001`\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\f\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/runtime/StateMachineRuntime;", "", "runningStateMachines", "", "", "restartStateMachine", "", "stateMachineId", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_INPUT, "Lcom/google/gson/JsonObject;", "detachAndCleanupRuntime", "", "handleBackPress", TtidLifecycleHandler.COMPONENT_FRAGMENT, "Landroidx/fragment/app/Fragment;", "default", "Lkotlin/Function0;", "updateOutput", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/google/gson/JsonElement;", "Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineCompleteCallback;", "appendCompletionListener", "listener", "Lcom/amazon/rabbit/asl/interpreter/StateMachineListener;", "detachSiblingStateMachines", "getRuntimeRouter", "Lcom/amazon/rabbit/brics/Router;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineRuntime {
    void appendCompletionListener(StateMachineListener listener);

    boolean detachAndCleanupRuntime(String stateMachineId);

    void detachSiblingStateMachines(String stateMachineId);

    Router<?> getRuntimeRouter();

    void handleBackPress(Fragment fragment, Function0<Unit> function0);

    void restartStateMachine(String stateMachineId, JsonObject stateMachineInput);

    Set<String> runningStateMachines();

    void updateOutput(Function1<? super Result<? extends JsonElement>, Unit> callback);
}
