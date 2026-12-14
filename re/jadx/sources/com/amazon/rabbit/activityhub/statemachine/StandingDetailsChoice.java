package com.amazon.rabbit.activityhub.statemachine;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.keyfactors.gateway.KeyFactorDetailDefinition;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingDetailsChoice.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/StandingDetailsChoice;", "", "workflowType", "Lcom/amazon/rabbit/activityhub/statemachine/StandingDetailsChoiceWorkflowType;", "keyFactorDetailDefinition", "Lcom/amazon/rabbit/activityhub/keyfactors/gateway/KeyFactorDetailDefinition;", "<init>", "(Lcom/amazon/rabbit/activityhub/statemachine/StandingDetailsChoiceWorkflowType;Lcom/amazon/rabbit/activityhub/keyfactors/gateway/KeyFactorDetailDefinition;)V", "getWorkflowType", "()Lcom/amazon/rabbit/activityhub/statemachine/StandingDetailsChoiceWorkflowType;", "getKeyFactorDetailDefinition", "()Lcom/amazon/rabbit/activityhub/keyfactors/gateway/KeyFactorDetailDefinition;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StandingDetailsChoice {
    public static final int $stable = 0;
    private final KeyFactorDetailDefinition keyFactorDetailDefinition;
    private final StandingDetailsChoiceWorkflowType workflowType;

    public StandingDetailsChoice(StandingDetailsChoiceWorkflowType workflowType, KeyFactorDetailDefinition keyFactorDetailDefinition) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.workflowType = workflowType;
        this.keyFactorDetailDefinition = keyFactorDetailDefinition;
    }

    public /* synthetic */ StandingDetailsChoice(StandingDetailsChoiceWorkflowType standingDetailsChoiceWorkflowType, KeyFactorDetailDefinition keyFactorDetailDefinition, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(standingDetailsChoiceWorkflowType, (i2 & 2) != 0 ? null : keyFactorDetailDefinition);
    }

    public static /* synthetic */ StandingDetailsChoice copy$default(StandingDetailsChoice standingDetailsChoice, StandingDetailsChoiceWorkflowType standingDetailsChoiceWorkflowType, KeyFactorDetailDefinition keyFactorDetailDefinition, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            standingDetailsChoiceWorkflowType = standingDetailsChoice.workflowType;
        }
        if ((i2 & 2) != 0) {
            keyFactorDetailDefinition = standingDetailsChoice.keyFactorDetailDefinition;
        }
        return standingDetailsChoice.copy(standingDetailsChoiceWorkflowType, keyFactorDetailDefinition);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StandingDetailsChoiceWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final KeyFactorDetailDefinition getKeyFactorDetailDefinition() {
        return this.keyFactorDetailDefinition;
    }

    public final StandingDetailsChoice copy(StandingDetailsChoiceWorkflowType workflowType, KeyFactorDetailDefinition keyFactorDetailDefinition) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new StandingDetailsChoice(workflowType, keyFactorDetailDefinition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandingDetailsChoice)) {
            return false;
        }
        StandingDetailsChoice standingDetailsChoice = (StandingDetailsChoice) other;
        return this.workflowType == standingDetailsChoice.workflowType && Intrinsics.areEqual(this.keyFactorDetailDefinition, standingDetailsChoice.keyFactorDetailDefinition);
    }

    public final KeyFactorDetailDefinition getKeyFactorDetailDefinition() {
        return this.keyFactorDetailDefinition;
    }

    public final StandingDetailsChoiceWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iHashCode = this.workflowType.hashCode() * 31;
        KeyFactorDetailDefinition keyFactorDetailDefinition = this.keyFactorDetailDefinition;
        return iHashCode + (keyFactorDetailDefinition == null ? 0 : keyFactorDetailDefinition.hashCode());
    }

    public String toString() {
        return "StandingDetailsChoice(workflowType=" + this.workflowType + ", keyFactorDetailDefinition=" + this.keyFactorDetailDefinition + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
