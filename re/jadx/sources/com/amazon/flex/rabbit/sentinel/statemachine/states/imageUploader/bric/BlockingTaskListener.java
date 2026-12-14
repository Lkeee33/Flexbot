package com.amazon.flex.rabbit.sentinel.statemachine.states.imageUploader.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageUploaderInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0001\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/imageUploader/bric/BlockingTaskListener;", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "successFunction", "Lkotlin/Function0;", "", "failureFunction", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onCompletion", "value", "", "onFailure", "throwable", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlockingTaskListener implements TaskListener {
    public static final int $stable = 0;
    private final Function0<Unit> failureFunction;
    private final Function0<Unit> successFunction;

    public BlockingTaskListener(Function0<Unit> successFunction, Function0<Unit> failureFunction) {
        Intrinsics.checkNotNullParameter(successFunction, "successFunction");
        Intrinsics.checkNotNullParameter(failureFunction, "failureFunction");
        this.successFunction = successFunction;
        this.failureFunction = failureFunction;
    }

    @Override // com.amazon.rabbit.platform.tasks.TaskListener
    public void onCompletion(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.successFunction.invoke();
    }

    @Override // com.amazon.rabbit.platform.tasks.TaskListener
    public void onFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.failureFunction.invoke();
    }
}
