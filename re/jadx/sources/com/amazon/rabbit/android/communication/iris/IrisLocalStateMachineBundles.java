package com.amazon.rabbit.android.communication.iris;

import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: IrisLocalStateMachineBundles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/IrisLocalStateMachineBundles;", "", "<init>", "()V", "IRIS_LOCAL_SM_BUNDLES", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IrisLocalStateMachineBundles {
    public static final IrisLocalStateMachineBundles INSTANCE = new IrisLocalStateMachineBundles();
    public static final List<LocalStateMachineBundle> IRIS_LOCAL_SM_BUNDLES = CollectionsKt__CollectionsKt.listOf((Object[]) new LocalStateMachineBundle[]{new LocalStateMachineBundle("IrisStateMachine", "statemachines/IrisStateMachine/statemachine.json", "statemachines/IrisStateMachine/aspects.json", null, 8, null), new LocalStateMachineBundle(IrisStateMachineDataSource.INPUT_FEEDBACK_STATE_MACHINE_NAME, "statemachines/InputFeedback/statemachine.json", "statemachines/InputFeedback/aspects.json", null, 8, null), new LocalStateMachineBundle(IrisStateMachineDataSource.PRESENT_CONFIRMATION_STATE_MACHINE_NAME, "statemachines/PresentConfirmation/statemachine.json", "statemachines/PresentConfirmation/aspects.json", null, 8, null)});

    private IrisLocalStateMachineBundles() {
    }
}
