package com.amazon.rabbit.android.lasthundredyards.substopselection.checkifstagingscreentoskip;

import a.B$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.ReasonCodeOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckIfStagingScreenToSkipTask.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000e¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/substopselection/checkifstagingscreentoskip/CheckIfStagingScreenToSkipOutput;", "", "shouldSkip", "", "selectedFulfillmentIds", "", "", "autoSelectedReasonCode", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "autoSelectedReasonLocalizedString", "isAutoReasonSelectionEdit", "<init>", "(ZLjava/util/List;Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;Ljava/lang/String;Z)V", "getShouldSkip", "()Z", "getSelectedFulfillmentIds", "()Ljava/util/List;", "getAutoSelectedReasonCode", "()Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "getAutoSelectedReasonLocalizedString", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckIfStagingScreenToSkipOutput {
    private final ReasonCodeOption autoSelectedReasonCode;
    private final String autoSelectedReasonLocalizedString;
    private final boolean isAutoReasonSelectionEdit;
    private final List<String> selectedFulfillmentIds;
    private final boolean shouldSkip;

    public CheckIfStagingScreenToSkipOutput(boolean z2, List<String> selectedFulfillmentIds, ReasonCodeOption reasonCodeOption, String str, boolean z3) {
        Intrinsics.checkNotNullParameter(selectedFulfillmentIds, "selectedFulfillmentIds");
        this.shouldSkip = z2;
        this.selectedFulfillmentIds = selectedFulfillmentIds;
        this.autoSelectedReasonCode = reasonCodeOption;
        this.autoSelectedReasonLocalizedString = str;
        this.isAutoReasonSelectionEdit = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckIfStagingScreenToSkipOutput copy$default(CheckIfStagingScreenToSkipOutput checkIfStagingScreenToSkipOutput, boolean z2, List list, ReasonCodeOption reasonCodeOption, String str, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = checkIfStagingScreenToSkipOutput.shouldSkip;
        }
        if ((i2 & 2) != 0) {
            list = checkIfStagingScreenToSkipOutput.selectedFulfillmentIds;
        }
        if ((i2 & 4) != 0) {
            reasonCodeOption = checkIfStagingScreenToSkipOutput.autoSelectedReasonCode;
        }
        if ((i2 & 8) != 0) {
            str = checkIfStagingScreenToSkipOutput.autoSelectedReasonLocalizedString;
        }
        if ((i2 & 16) != 0) {
            z3 = checkIfStagingScreenToSkipOutput.isAutoReasonSelectionEdit;
        }
        boolean z4 = z3;
        ReasonCodeOption reasonCodeOption2 = reasonCodeOption;
        return checkIfStagingScreenToSkipOutput.copy(z2, list, reasonCodeOption2, str, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldSkip() {
        return this.shouldSkip;
    }

    public final List<String> component2() {
        return this.selectedFulfillmentIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReasonCodeOption getAutoSelectedReasonCode() {
        return this.autoSelectedReasonCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAutoSelectedReasonLocalizedString() {
        return this.autoSelectedReasonLocalizedString;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAutoReasonSelectionEdit() {
        return this.isAutoReasonSelectionEdit;
    }

    public final CheckIfStagingScreenToSkipOutput copy(boolean shouldSkip, List<String> selectedFulfillmentIds, ReasonCodeOption autoSelectedReasonCode, String autoSelectedReasonLocalizedString, boolean isAutoReasonSelectionEdit) {
        Intrinsics.checkNotNullParameter(selectedFulfillmentIds, "selectedFulfillmentIds");
        return new CheckIfStagingScreenToSkipOutput(shouldSkip, selectedFulfillmentIds, autoSelectedReasonCode, autoSelectedReasonLocalizedString, isAutoReasonSelectionEdit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckIfStagingScreenToSkipOutput)) {
            return false;
        }
        CheckIfStagingScreenToSkipOutput checkIfStagingScreenToSkipOutput = (CheckIfStagingScreenToSkipOutput) other;
        return this.shouldSkip == checkIfStagingScreenToSkipOutput.shouldSkip && Intrinsics.areEqual(this.selectedFulfillmentIds, checkIfStagingScreenToSkipOutput.selectedFulfillmentIds) && Intrinsics.areEqual(this.autoSelectedReasonCode, checkIfStagingScreenToSkipOutput.autoSelectedReasonCode) && Intrinsics.areEqual(this.autoSelectedReasonLocalizedString, checkIfStagingScreenToSkipOutput.autoSelectedReasonLocalizedString) && this.isAutoReasonSelectionEdit == checkIfStagingScreenToSkipOutput.isAutoReasonSelectionEdit;
    }

    public final ReasonCodeOption getAutoSelectedReasonCode() {
        return this.autoSelectedReasonCode;
    }

    public final String getAutoSelectedReasonLocalizedString() {
        return this.autoSelectedReasonLocalizedString;
    }

    public final List<String> getSelectedFulfillmentIds() {
        return this.selectedFulfillmentIds;
    }

    public final boolean getShouldSkip() {
        return this.shouldSkip;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.shouldSkip) * 31, 31, this.selectedFulfillmentIds);
        ReasonCodeOption reasonCodeOption = this.autoSelectedReasonCode;
        int iHashCode = (iM + (reasonCodeOption == null ? 0 : reasonCodeOption.hashCode())) * 31;
        String str = this.autoSelectedReasonLocalizedString;
        return Boolean.hashCode(this.isAutoReasonSelectionEdit) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final boolean isAutoReasonSelectionEdit() {
        return this.isAutoReasonSelectionEdit;
    }

    public String toString() {
        boolean z2 = this.shouldSkip;
        List<String> list = this.selectedFulfillmentIds;
        ReasonCodeOption reasonCodeOption = this.autoSelectedReasonCode;
        String str = this.autoSelectedReasonLocalizedString;
        boolean z3 = this.isAutoReasonSelectionEdit;
        StringBuilder sb = new StringBuilder("CheckIfStagingScreenToSkipOutput(shouldSkip=");
        sb.append(z2);
        sb.append(", selectedFulfillmentIds=");
        sb.append(list);
        sb.append(", autoSelectedReasonCode=");
        sb.append(reasonCodeOption);
        sb.append(", autoSelectedReasonLocalizedString=");
        sb.append(str);
        sb.append(", isAutoReasonSelectionEdit=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
