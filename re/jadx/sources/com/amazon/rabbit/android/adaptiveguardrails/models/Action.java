package com.amazon.rabbit.android.adaptiveguardrails.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Action.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "", "type", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/ActionType;", "actionMetadata", "<init>", "(Lcom/amazon/rabbit/android/adaptiveguardrails/models/ActionType;Ljava/lang/Object;)V", "getType", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/ActionType;", "getActionMetadata", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Action {
    private final Object actionMetadata;
    private final ActionType type;

    public Action(ActionType type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.actionMetadata = obj;
    }

    public /* synthetic */ Action(ActionType actionType, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(actionType, (i2 & 2) != 0 ? null : obj);
    }

    public static /* synthetic */ Action copy$default(Action action, ActionType actionType, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            actionType = action.type;
        }
        if ((i2 & 2) != 0) {
            obj = action.actionMetadata;
        }
        return action.copy(actionType, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ActionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getActionMetadata() {
        return this.actionMetadata;
    }

    public final Action copy(ActionType type, Object actionMetadata) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new Action(type, actionMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return this.type == action.type && Intrinsics.areEqual(this.actionMetadata, action.actionMetadata);
    }

    public final Object getActionMetadata() {
        return this.actionMetadata;
    }

    public final ActionType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Object obj = this.actionMetadata;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Action(type=" + this.type + ", actionMetadata=" + this.actionMetadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
