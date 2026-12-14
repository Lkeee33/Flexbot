package com.amazon.rabbit.android.shared.getreasoncodestring;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.pickup.UnpickupableReasonListFragment;
import com.amazon.rabbit.android.presentation.reason.OperationLevel;
import com.amazon.rabbit.android.presentation.reason.StopStringType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetReasonCodeStringTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tHÀ\u0003¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u001fJA\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/shared/getreasoncodestring/GetReasonCodeStringTaskInput;", "", "stringCategory", "Lcom/amazon/rabbit/android/shared/getreasoncodestring/StringCategory;", "reasonCode", "", UnpickupableReasonListFragment.OPERATION_LEVEL, "Lcom/amazon/rabbit/android/presentation/reason/OperationLevel;", "stopStringType", "Lcom/amazon/rabbit/android/presentation/reason/StopStringType;", "defaultString", "<init>", "(Lcom/amazon/rabbit/android/shared/getreasoncodestring/StringCategory;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/reason/OperationLevel;Lcom/amazon/rabbit/android/presentation/reason/StopStringType;Ljava/lang/String;)V", "getStringCategory$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/shared/getreasoncodestring/StringCategory;", "getReasonCode$RabbitAndroidCommon_release", "()Ljava/lang/String;", "getOperationLevel$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/reason/OperationLevel;", "getStopStringType$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/reason/StopStringType;", "getDefaultString$RabbitAndroidCommon_release", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "component4", "component4$RabbitAndroidCommon_release", "component5", "component5$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetReasonCodeStringTaskInput {
    public static final int $stable = 0;
    private final String defaultString;
    private final OperationLevel operationLevel;
    private final String reasonCode;
    private final StopStringType stopStringType;
    private final StringCategory stringCategory;

    public GetReasonCodeStringTaskInput(StringCategory stringCategory, String str, OperationLevel operationLevel, StopStringType stopStringType, String defaultString) {
        Intrinsics.checkNotNullParameter(stringCategory, "stringCategory");
        Intrinsics.checkNotNullParameter(defaultString, "defaultString");
        this.stringCategory = stringCategory;
        this.reasonCode = str;
        this.operationLevel = operationLevel;
        this.stopStringType = stopStringType;
        this.defaultString = defaultString;
    }

    public static /* synthetic */ GetReasonCodeStringTaskInput copy$default(GetReasonCodeStringTaskInput getReasonCodeStringTaskInput, StringCategory stringCategory, String str, OperationLevel operationLevel, StopStringType stopStringType, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stringCategory = getReasonCodeStringTaskInput.stringCategory;
        }
        if ((i2 & 2) != 0) {
            str = getReasonCodeStringTaskInput.reasonCode;
        }
        if ((i2 & 4) != 0) {
            operationLevel = getReasonCodeStringTaskInput.operationLevel;
        }
        if ((i2 & 8) != 0) {
            stopStringType = getReasonCodeStringTaskInput.stopStringType;
        }
        if ((i2 & 16) != 0) {
            str2 = getReasonCodeStringTaskInput.defaultString;
        }
        String str3 = str2;
        OperationLevel operationLevel2 = operationLevel;
        return getReasonCodeStringTaskInput.copy(stringCategory, str, operationLevel2, stopStringType, str3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
    public final StringCategory getStringCategory() {
        return this.stringCategory;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidCommon_release, reason: from getter */
    public final OperationLevel getOperationLevel() {
        return this.operationLevel;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidCommon_release, reason: from getter */
    public final StopStringType getStopStringType() {
        return this.stopStringType;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidCommon_release, reason: from getter */
    public final String getDefaultString() {
        return this.defaultString;
    }

    public final GetReasonCodeStringTaskInput copy(StringCategory stringCategory, String reasonCode, OperationLevel operationLevel, StopStringType stopStringType, String defaultString) {
        Intrinsics.checkNotNullParameter(stringCategory, "stringCategory");
        Intrinsics.checkNotNullParameter(defaultString, "defaultString");
        return new GetReasonCodeStringTaskInput(stringCategory, reasonCode, operationLevel, stopStringType, defaultString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetReasonCodeStringTaskInput)) {
            return false;
        }
        GetReasonCodeStringTaskInput getReasonCodeStringTaskInput = (GetReasonCodeStringTaskInput) other;
        return this.stringCategory == getReasonCodeStringTaskInput.stringCategory && Intrinsics.areEqual(this.reasonCode, getReasonCodeStringTaskInput.reasonCode) && this.operationLevel == getReasonCodeStringTaskInput.operationLevel && this.stopStringType == getReasonCodeStringTaskInput.stopStringType && Intrinsics.areEqual(this.defaultString, getReasonCodeStringTaskInput.defaultString);
    }

    public final String getDefaultString$RabbitAndroidCommon_release() {
        return this.defaultString;
    }

    public final OperationLevel getOperationLevel$RabbitAndroidCommon_release() {
        return this.operationLevel;
    }

    public final String getReasonCode$RabbitAndroidCommon_release() {
        return this.reasonCode;
    }

    public final StopStringType getStopStringType$RabbitAndroidCommon_release() {
        return this.stopStringType;
    }

    public final StringCategory getStringCategory$RabbitAndroidCommon_release() {
        return this.stringCategory;
    }

    public int hashCode() {
        int iHashCode = this.stringCategory.hashCode() * 31;
        String str = this.reasonCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        OperationLevel operationLevel = this.operationLevel;
        int iHashCode3 = (iHashCode2 + (operationLevel == null ? 0 : operationLevel.hashCode())) * 31;
        StopStringType stopStringType = this.stopStringType;
        return this.defaultString.hashCode() + ((iHashCode3 + (stopStringType != null ? stopStringType.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringCategory stringCategory = this.stringCategory;
        String str = this.reasonCode;
        OperationLevel operationLevel = this.operationLevel;
        StopStringType stopStringType = this.stopStringType;
        String str2 = this.defaultString;
        StringBuilder sb = new StringBuilder("GetReasonCodeStringTaskInput(stringCategory=");
        sb.append(stringCategory);
        sb.append(", reasonCode=");
        sb.append(str);
        sb.append(", operationLevel=");
        sb.append(operationLevel);
        sb.append(", stopStringType=");
        sb.append(stopStringType);
        sb.append(", defaultString=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
