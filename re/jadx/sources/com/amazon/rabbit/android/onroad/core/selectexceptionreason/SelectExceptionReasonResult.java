package com.amazon.rabbit.android.onroad.core.selectexceptionreason;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectExceptionReasonContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0010J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0002\b\u0013J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0006HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;", "", "action", "Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonAction;", "option", "displayText", "", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonAction;Ljava/lang/Object;Ljava/lang/String;)V", "getAction$RabbitAndroidOnRoadCore_release", "()Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonAction;", "getOption", "()Ljava/lang/Object;", "getDisplayText$RabbitAndroidOnRoadCore_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidOnRoadCore_release", "component2", "component3", "component3$RabbitAndroidOnRoadCore_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectExceptionReasonResult {
    private final SelectExceptionReasonAction action;
    private final String displayText;
    private final Object option;

    public SelectExceptionReasonResult(SelectExceptionReasonAction action, Object obj, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.option = obj;
        this.displayText = str;
    }

    public /* synthetic */ SelectExceptionReasonResult(SelectExceptionReasonAction selectExceptionReasonAction, Object obj, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(selectExceptionReasonAction, (i2 & 2) != 0 ? null : obj, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ SelectExceptionReasonResult copy$default(SelectExceptionReasonResult selectExceptionReasonResult, SelectExceptionReasonAction selectExceptionReasonAction, Object obj, String str, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            selectExceptionReasonAction = selectExceptionReasonResult.action;
        }
        if ((i2 & 2) != 0) {
            obj = selectExceptionReasonResult.option;
        }
        if ((i2 & 4) != 0) {
            str = selectExceptionReasonResult.displayText;
        }
        return selectExceptionReasonResult.copy(selectExceptionReasonAction, obj, str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final SelectExceptionReasonAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getOption() {
        return this.option;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    public final SelectExceptionReasonResult copy(SelectExceptionReasonAction action, Object option, String displayText) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new SelectExceptionReasonResult(action, option, displayText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectExceptionReasonResult)) {
            return false;
        }
        SelectExceptionReasonResult selectExceptionReasonResult = (SelectExceptionReasonResult) other;
        return this.action == selectExceptionReasonResult.action && Intrinsics.areEqual(this.option, selectExceptionReasonResult.option) && Intrinsics.areEqual(this.displayText, selectExceptionReasonResult.displayText);
    }

    public final SelectExceptionReasonAction getAction$RabbitAndroidOnRoadCore_release() {
        return this.action;
    }

    public final String getDisplayText$RabbitAndroidOnRoadCore_release() {
        return this.displayText;
    }

    public final Object getOption() {
        return this.option;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        Object obj = this.option;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.displayText;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        SelectExceptionReasonAction selectExceptionReasonAction = this.action;
        Object obj = this.option;
        String str = this.displayText;
        StringBuilder sb = new StringBuilder("SelectExceptionReasonResult(action=");
        sb.append(selectExceptionReasonAction);
        sb.append(", option=");
        sb.append(obj);
        sb.append(", displayText=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
