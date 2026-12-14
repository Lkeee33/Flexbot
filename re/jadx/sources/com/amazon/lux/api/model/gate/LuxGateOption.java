package com.amazon.lux.api.model.gate;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LuxGateOption.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/lux/api/model/gate/LuxGateOption;", "", "status", "Lcom/amazon/lux/api/model/gate/GateStatus;", "scope", "Lcom/amazon/lux/api/model/gate/GateScope;", "conditions", "Lcom/amazon/lux/api/model/gate/GateConditions;", "<init>", "(Lcom/amazon/lux/api/model/gate/GateStatus;Lcom/amazon/lux/api/model/gate/GateScope;Lcom/amazon/lux/api/model/gate/GateConditions;)V", "getStatus", "()Lcom/amazon/lux/api/model/gate/GateStatus;", "getScope", "()Lcom/amazon/lux/api/model/gate/GateScope;", "getConditions", "()Lcom/amazon/lux/api/model/gate/GateConditions;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LuxGateOption {
    private final GateConditions conditions;
    private final GateScope scope;
    private final GateStatus status;

    public LuxGateOption(GateStatus status, GateScope scope, GateConditions conditions) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        this.status = status;
        this.scope = scope;
        this.conditions = conditions;
    }

    public static /* synthetic */ LuxGateOption copy$default(LuxGateOption luxGateOption, GateStatus gateStatus, GateScope gateScope, GateConditions gateConditions, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            gateStatus = luxGateOption.status;
        }
        if ((i2 & 2) != 0) {
            gateScope = luxGateOption.scope;
        }
        if ((i2 & 4) != 0) {
            gateConditions = luxGateOption.conditions;
        }
        return luxGateOption.copy(gateStatus, gateScope, gateConditions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GateStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GateScope getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GateConditions getConditions() {
        return this.conditions;
    }

    public final LuxGateOption copy(GateStatus status, GateScope scope, GateConditions conditions) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        return new LuxGateOption(status, scope, conditions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LuxGateOption)) {
            return false;
        }
        LuxGateOption luxGateOption = (LuxGateOption) other;
        return this.status == luxGateOption.status && this.scope == luxGateOption.scope && Intrinsics.areEqual(this.conditions, luxGateOption.conditions);
    }

    public final GateConditions getConditions() {
        return this.conditions;
    }

    public final GateScope getScope() {
        return this.scope;
    }

    public final GateStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.conditions.hashCode() + ((this.scope.hashCode() + (this.status.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "LuxGateOption(status=" + this.status + ", scope=" + this.scope + ", conditions=" + this.conditions + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
