package com.amazon.rabbit.android.presentation.delivery.pod;

import com.amazon.rabbit.platform.tasks.StateMachineException;
import kotlin.Metadata;

/* JADX INFO: compiled from: LaunchPhotoOnDeliveryActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"getRootCause", "", "Lcom/amazon/rabbit/platform/tasks/StateMachineException;", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LaunchPhotoOnDeliveryActivityKt {
    private static final Throwable getRootCause(StateMachineException stateMachineException) {
        Throwable cause = stateMachineException.getCause();
        com.amazon.rabbit.asl.interpreter.StateMachineException stateMachineException2 = cause instanceof com.amazon.rabbit.asl.interpreter.StateMachineException ? (com.amazon.rabbit.asl.interpreter.StateMachineException) cause : null;
        if (stateMachineException2 == null) {
            return stateMachineException.getCause();
        }
        Throwable cause2 = stateMachineException2.getCause();
        StateMachineException stateMachineException3 = cause2 instanceof StateMachineException ? (StateMachineException) cause2 : null;
        return stateMachineException3 != null ? getRootCause(stateMachineException3) : stateMachineException2.getCause();
    }
}
