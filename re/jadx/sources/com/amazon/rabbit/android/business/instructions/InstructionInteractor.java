package com.amazon.rabbit.android.business.instructions;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.brics.Interactor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstructionInteractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/business/instructions/InstructionInteractor;", "Lcom/amazon/rabbit/brics/Interactor;", "instructionExecutionContext", "Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionContext;", "listener", "Lcom/amazon/rabbit/android/business/instructions/InstructionInteractor$Listener;", "<init>", "(Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionContext;Lcom/amazon/rabbit/android/business/instructions/InstructionInteractor$Listener;)V", "getInstructionExecutionContext", "()Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionContext;", "getListener", "()Lcom/amazon/rabbit/android/business/instructions/InstructionInteractor$Listener;", "onAttach", "", "savedState", "Landroid/os/Bundle;", "dispatchComplete", "Listener", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class InstructionInteractor extends Interactor {
    public static final int $stable = 8;
    private final InstructionExecutionContext instructionExecutionContext;
    private final Listener listener;

    /* JADX INFO: compiled from: InstructionInteractor.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/instructions/InstructionInteractor$Listener;", "", "onComplete", "", "instructionExecutionContext", "Lcom/amazon/rabbit/android/business/instructions/InstructionExecutionContext;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onComplete(InstructionExecutionContext instructionExecutionContext);
    }

    public InstructionInteractor(InstructionExecutionContext instructionExecutionContext, Listener listener) {
        Intrinsics.checkNotNullParameter(instructionExecutionContext, "instructionExecutionContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.instructionExecutionContext = instructionExecutionContext;
        this.listener = listener;
    }

    public final void dispatchComplete() {
        this.listener.onComplete(this.instructionExecutionContext);
    }

    public final InstructionExecutionContext getInstructionExecutionContext() {
        return this.instructionExecutionContext;
    }

    public final Listener getListener() {
        return this.listener;
    }

    public void onAttach() {
    }

    @Override // com.amazon.rabbit.brics.Interactor
    public void onAttach(Bundle savedState) {
        super.onAttach(savedState);
        onAttach();
    }
}
