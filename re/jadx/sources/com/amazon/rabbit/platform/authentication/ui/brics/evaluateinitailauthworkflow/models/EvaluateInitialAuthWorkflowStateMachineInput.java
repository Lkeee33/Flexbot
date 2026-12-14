package com.amazon.rabbit.platform.authentication.ui.brics.evaluateinitailauthworkflow.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.authentication.ui.business.authentication.RabbitAuthenticationUIStateMachineActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaluateInitialAuthWorkflowStateMachineInput.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/evaluateinitailauthworkflow/models/EvaluateInitialAuthWorkflowStateMachineInput;", "", "isKeyRecovery", "", RabbitAuthenticationUIStateMachineActivity.USER_IDENTIFIER, "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getUserIdentifier", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvaluateInitialAuthWorkflowStateMachineInput {
    private final boolean isKeyRecovery;
    private final String userIdentifier;

    public EvaluateInitialAuthWorkflowStateMachineInput(boolean z2, String str) {
        this.isKeyRecovery = z2;
        this.userIdentifier = str;
    }

    public static /* synthetic */ EvaluateInitialAuthWorkflowStateMachineInput copy$default(EvaluateInitialAuthWorkflowStateMachineInput evaluateInitialAuthWorkflowStateMachineInput, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = evaluateInitialAuthWorkflowStateMachineInput.isKeyRecovery;
        }
        if ((i2 & 2) != 0) {
            str = evaluateInitialAuthWorkflowStateMachineInput.userIdentifier;
        }
        return evaluateInitialAuthWorkflowStateMachineInput.copy(z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsKeyRecovery() {
        return this.isKeyRecovery;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserIdentifier() {
        return this.userIdentifier;
    }

    public final EvaluateInitialAuthWorkflowStateMachineInput copy(boolean isKeyRecovery, String userIdentifier) {
        return new EvaluateInitialAuthWorkflowStateMachineInput(isKeyRecovery, userIdentifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluateInitialAuthWorkflowStateMachineInput)) {
            return false;
        }
        EvaluateInitialAuthWorkflowStateMachineInput evaluateInitialAuthWorkflowStateMachineInput = (EvaluateInitialAuthWorkflowStateMachineInput) other;
        return this.isKeyRecovery == evaluateInitialAuthWorkflowStateMachineInput.isKeyRecovery && Intrinsics.areEqual(this.userIdentifier, evaluateInitialAuthWorkflowStateMachineInput.userIdentifier);
    }

    public final String getUserIdentifier() {
        return this.userIdentifier;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isKeyRecovery) * 31;
        String str = this.userIdentifier;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isKeyRecovery() {
        return this.isKeyRecovery;
    }

    public String toString() {
        return "EvaluateInitialAuthWorkflowStateMachineInput(isKeyRecovery=" + this.isKeyRecovery + ", userIdentifier=" + this.userIdentifier + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
