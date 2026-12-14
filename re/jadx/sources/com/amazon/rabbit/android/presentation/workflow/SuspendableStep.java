package com.amazon.rabbit.android.presentation.workflow;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.util.Results;
import com.amazon.rabbit.android.presentation.util.WorkflowPresenter;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SuspendableStep.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workflow/SuspendableStep;", "", "<init>", "()V", "WithInputOutput", "WithInput", "WithOutput", "UnitStep", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SuspendableStep {
    public static final int $stable = 0;
    public static final SuspendableStep INSTANCE = new SuspendableStep();

    /* JADX INFO: compiled from: SuspendableStep.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workflow/SuspendableStep$UnitStep;", "Lcom/amazon/rabbit/android/presentation/workflow/SuspendableStep$WithOutput;", "", "<init>", "()V", "perform", "Lcom/amazon/rabbit/android/presentation/util/Results$Result;", "presenter", "Lcom/amazon/rabbit/android/presentation/util/WorkflowPresenter;", HistoryManagerImpl.INPUT_KEY, "(Lcom/amazon/rabbit/android/presentation/util/WorkflowPresenter;Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UnitStep implements WithOutput<Unit> {
        public static final int $stable = 0;

        public static /* synthetic */ Object perform$suspendImpl(UnitStep unitStep, WorkflowPresenter workflowPresenter, Unit unit, Continuation<? super Results.Result<Unit>> continuation) {
            return unitStep.perform(workflowPresenter, continuation);
        }

        @Override // com.amazon.rabbit.android.presentation.workflow.SuspendableStep.WithInputOutput
        public /* bridge */ /* synthetic */ Object perform(WorkflowPresenter workflowPresenter, Unit unit, Continuation continuation) {
            return perform2(workflowPresenter, unit, (Continuation<? super Results.Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: perform, reason: avoid collision after fix types in other method */
        public Object perform2(WorkflowPresenter workflowPresenter, Unit unit, Continuation<? super Results.Result<Unit>> continuation) {
            return perform$suspendImpl(this, workflowPresenter, unit, continuation);
        }
    }

    /* JADX INFO: compiled from: SuspendableStep.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workflow/SuspendableStep$WithInput;", "Input", "Lcom/amazon/rabbit/android/presentation/workflow/SuspendableStep$WithInputOutput;", "", "perform", "Lcom/amazon/rabbit/android/presentation/util/Results$Result;", "presenter", "Lcom/amazon/rabbit/android/presentation/util/WorkflowPresenter;", HistoryManagerImpl.INPUT_KEY, "(Lcom/amazon/rabbit/android/presentation/util/WorkflowPresenter;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface WithInput<Input> extends WithInputOutput<Input, Unit> {
        @Override // com.amazon.rabbit.android.presentation.workflow.SuspendableStep.WithInputOutput
        Object perform(WorkflowPresenter workflowPresenter, Input input, Continuation<? super Results.Result<Unit>> continuation);
    }

    /* JADX INFO: compiled from: SuspendableStep.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workflow/SuspendableStep$WithInputOutput;", "Input", "Output", "", "perform", "Lcom/amazon/rabbit/android/presentation/util/Results$Result;", "presenter", "Lcom/amazon/rabbit/android/presentation/util/WorkflowPresenter;", HistoryManagerImpl.INPUT_KEY, "(Lcom/amazon/rabbit/android/presentation/util/WorkflowPresenter;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface WithInputOutput<Input, Output> {
        Object perform(WorkflowPresenter workflowPresenter, Input input, Continuation<? super Results.Result<Output>> continuation);
    }

    /* JADX INFO: compiled from: SuspendableStep.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/workflow/SuspendableStep$WithOutput;", "Output", "Lcom/amazon/rabbit/android/presentation/workflow/SuspendableStep$WithInputOutput;", "", "perform", "Lcom/amazon/rabbit/android/presentation/util/Results$Result;", "presenter", "Lcom/amazon/rabbit/android/presentation/util/WorkflowPresenter;", "(Lcom/amazon/rabbit/android/presentation/util/WorkflowPresenter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface WithOutput<Output> extends WithInputOutput<Unit, Output> {
        Object perform(WorkflowPresenter workflowPresenter, Continuation<? super Results.Result<Output>> continuation);
    }

    private SuspendableStep() {
    }
}
