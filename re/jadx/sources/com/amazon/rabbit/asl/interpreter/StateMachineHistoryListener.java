package com.amazon.rabbit.asl.interpreter;

import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateMachineListener.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J.\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rH&J.\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/StateMachineHistoryListener;", "", "onParallelStart", "", "step", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "onTaskEnd", "interpreterId", "", "isTerminal", "", "onParallelEnd", "branchIds", "", "onParallelError", WeightUnit.TONS, "", "getPrevious", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineHistoryListener {
    Interpreter.Step getPrevious(String interpreterId);

    void onParallelEnd(Interpreter.Step step, String interpreterId, boolean isTerminal, List<String> branchIds);

    void onParallelError(Interpreter.Step step, String interpreterId, List<String> branchIds, Throwable t2);

    void onParallelStart(Interpreter.Step step);

    void onTaskEnd(Interpreter.Step step, String interpreterId, boolean isTerminal);
}
