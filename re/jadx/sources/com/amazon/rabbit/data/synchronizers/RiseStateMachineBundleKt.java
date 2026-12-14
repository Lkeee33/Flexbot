package com.amazon.rabbit.data.synchronizers;

import com.amazon.rabbit.android.delivery.StandardDeliveryLocalStateMachineBundles;
import com.amazon.rabbit.platform.tasks.statemachine.StateMachineDependencyBundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RiseStateMachineBundle.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"stateMachineDependencyBundle", "Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineDependencyBundle;", "Lcom/amazon/rabbit/data/synchronizers/RiseStateMachineBundle;", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RiseStateMachineBundleKt {
    public static final StateMachineDependencyBundle stateMachineDependencyBundle(RiseStateMachineBundle riseStateMachineBundle) {
        Intrinsics.checkNotNullParameter(riseStateMachineBundle, "<this>");
        StateMachineDependencyBundle.Builder builder = new StateMachineDependencyBundle.Builder(riseStateMachineBundle.getBundleName());
        if (riseStateMachineBundle.getStateMachineName() != null) {
            builder.withStateMachine();
        }
        if (riseStateMachineBundle.getAspectDocumentId() != null) {
            builder.withAspects();
        }
        AspectFiles aspectFiles = riseStateMachineBundle.getAspectFiles();
        if (aspectFiles != null && aspectFiles.getQueriesDocumentId() != null) {
            builder.withAspectsFile(StandardDeliveryLocalStateMachineBundles.QUERIES_FILE);
        }
        return builder.build();
    }
}
