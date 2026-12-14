package com.amazon.rabbit.android.adaptiveguardrails.models;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FieldCondition.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/models/FieldCondition;", "", "valuePath", "", "operand", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Operand;", "thresholdPath", "defaultValue", "defaultThreshold", "action", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/adaptiveguardrails/models/Operand;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;)V", "getValuePath", "()Ljava/lang/String;", "getOperand", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/Operand;", "getThresholdPath", "getDefaultValue", "getDefaultThreshold", "getAction", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/Action;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FieldCondition {
    private final Action action;
    private final String defaultThreshold;
    private final String defaultValue;
    private final Operand operand;
    private final String thresholdPath;
    private final String valuePath;

    public FieldCondition(String valuePath, Operand operand, String thresholdPath, String str, String str2, Action action) {
        Intrinsics.checkNotNullParameter(valuePath, "valuePath");
        Intrinsics.checkNotNullParameter(operand, "operand");
        Intrinsics.checkNotNullParameter(thresholdPath, "thresholdPath");
        this.valuePath = valuePath;
        this.operand = operand;
        this.thresholdPath = thresholdPath;
        this.defaultValue = str;
        this.defaultThreshold = str2;
        this.action = action;
    }

    public /* synthetic */ FieldCondition(String str, Operand operand, String str2, String str3, String str4, Action action, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, operand, str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : action);
    }

    public static /* synthetic */ FieldCondition copy$default(FieldCondition fieldCondition, String str, Operand operand, String str2, String str3, String str4, Action action, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fieldCondition.valuePath;
        }
        if ((i2 & 2) != 0) {
            operand = fieldCondition.operand;
        }
        if ((i2 & 4) != 0) {
            str2 = fieldCondition.thresholdPath;
        }
        if ((i2 & 8) != 0) {
            str3 = fieldCondition.defaultValue;
        }
        if ((i2 & 16) != 0) {
            str4 = fieldCondition.defaultThreshold;
        }
        if ((i2 & 32) != 0) {
            action = fieldCondition.action;
        }
        String str5 = str4;
        Action action2 = action;
        return fieldCondition.copy(str, operand, str2, str3, str5, action2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValuePath() {
        return this.valuePath;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Operand getOperand() {
        return this.operand;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThresholdPath() {
        return this.thresholdPath;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDefaultThreshold() {
        return this.defaultThreshold;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    public final FieldCondition copy(String valuePath, Operand operand, String thresholdPath, String defaultValue, String defaultThreshold, Action action) {
        Intrinsics.checkNotNullParameter(valuePath, "valuePath");
        Intrinsics.checkNotNullParameter(operand, "operand");
        Intrinsics.checkNotNullParameter(thresholdPath, "thresholdPath");
        return new FieldCondition(valuePath, operand, thresholdPath, defaultValue, defaultThreshold, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FieldCondition)) {
            return false;
        }
        FieldCondition fieldCondition = (FieldCondition) other;
        return Intrinsics.areEqual(this.valuePath, fieldCondition.valuePath) && this.operand == fieldCondition.operand && Intrinsics.areEqual(this.thresholdPath, fieldCondition.thresholdPath) && Intrinsics.areEqual(this.defaultValue, fieldCondition.defaultValue) && Intrinsics.areEqual(this.defaultThreshold, fieldCondition.defaultThreshold) && Intrinsics.areEqual(this.action, fieldCondition.action);
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getDefaultThreshold() {
        return this.defaultThreshold;
    }

    public final String getDefaultValue() {
        return this.defaultValue;
    }

    public final Operand getOperand() {
        return this.operand;
    }

    public final String getThresholdPath() {
        return this.thresholdPath;
    }

    public final String getValuePath() {
        return this.valuePath;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.operand.hashCode() + (this.valuePath.hashCode() * 31)) * 31, 31, this.thresholdPath);
        String str = this.defaultValue;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.defaultThreshold;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Action action = this.action;
        return iHashCode2 + (action != null ? action.hashCode() : 0);
    }

    public String toString() {
        String str = this.valuePath;
        Operand operand = this.operand;
        String str2 = this.thresholdPath;
        String str3 = this.defaultValue;
        String str4 = this.defaultThreshold;
        Action action = this.action;
        StringBuilder sb = new StringBuilder("FieldCondition(valuePath=");
        sb.append(str);
        sb.append(", operand=");
        sb.append(operand);
        sb.append(", thresholdPath=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", defaultValue=", str3, ", defaultThreshold=");
        sb.append(str4);
        sb.append(", action=");
        sb.append(action);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
