package com.amazon.rabbit.android.lasthundredyards.substopselection.taskhandler;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.ReasonCodeOption;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LastHundredYardsStagingTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/substopselection/taskhandler/LastHundredYardsStagingTaskHandlerResult;", "", "selectedFulfillmentIds", "", "", "autoSelectedReasonCode", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "autoSelectedReasonLocalizedString", "isAutoReasonSelectionEdit", "", "<init>", "(Ljava/util/Set;Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;Ljava/lang/String;Z)V", "getSelectedFulfillmentIds", "()Ljava/util/Set;", "getAutoSelectedReasonCode", "()Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "getAutoSelectedReasonLocalizedString", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LastHundredYardsStagingTaskHandlerResult {
    private final ReasonCodeOption autoSelectedReasonCode;
    private final String autoSelectedReasonLocalizedString;
    private final boolean isAutoReasonSelectionEdit;
    private final Set<String> selectedFulfillmentIds;

    public LastHundredYardsStagingTaskHandlerResult(Set<String> selectedFulfillmentIds, ReasonCodeOption reasonCodeOption, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(selectedFulfillmentIds, "selectedFulfillmentIds");
        this.selectedFulfillmentIds = selectedFulfillmentIds;
        this.autoSelectedReasonCode = reasonCodeOption;
        this.autoSelectedReasonLocalizedString = str;
        this.isAutoReasonSelectionEdit = z2;
    }

    public /* synthetic */ LastHundredYardsStagingTaskHandlerResult(Set set, ReasonCodeOption reasonCodeOption, String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i2 & 2) != 0 ? null : reasonCodeOption, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LastHundredYardsStagingTaskHandlerResult copy$default(LastHundredYardsStagingTaskHandlerResult lastHundredYardsStagingTaskHandlerResult, Set set, ReasonCodeOption reasonCodeOption, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = lastHundredYardsStagingTaskHandlerResult.selectedFulfillmentIds;
        }
        if ((i2 & 2) != 0) {
            reasonCodeOption = lastHundredYardsStagingTaskHandlerResult.autoSelectedReasonCode;
        }
        if ((i2 & 4) != 0) {
            str = lastHundredYardsStagingTaskHandlerResult.autoSelectedReasonLocalizedString;
        }
        if ((i2 & 8) != 0) {
            z2 = lastHundredYardsStagingTaskHandlerResult.isAutoReasonSelectionEdit;
        }
        return lastHundredYardsStagingTaskHandlerResult.copy(set, reasonCodeOption, str, z2);
    }

    public final Set<String> component1() {
        return this.selectedFulfillmentIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReasonCodeOption getAutoSelectedReasonCode() {
        return this.autoSelectedReasonCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAutoSelectedReasonLocalizedString() {
        return this.autoSelectedReasonLocalizedString;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsAutoReasonSelectionEdit() {
        return this.isAutoReasonSelectionEdit;
    }

    public final LastHundredYardsStagingTaskHandlerResult copy(Set<String> selectedFulfillmentIds, ReasonCodeOption autoSelectedReasonCode, String autoSelectedReasonLocalizedString, boolean isAutoReasonSelectionEdit) {
        Intrinsics.checkNotNullParameter(selectedFulfillmentIds, "selectedFulfillmentIds");
        return new LastHundredYardsStagingTaskHandlerResult(selectedFulfillmentIds, autoSelectedReasonCode, autoSelectedReasonLocalizedString, isAutoReasonSelectionEdit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastHundredYardsStagingTaskHandlerResult)) {
            return false;
        }
        LastHundredYardsStagingTaskHandlerResult lastHundredYardsStagingTaskHandlerResult = (LastHundredYardsStagingTaskHandlerResult) other;
        return Intrinsics.areEqual(this.selectedFulfillmentIds, lastHundredYardsStagingTaskHandlerResult.selectedFulfillmentIds) && Intrinsics.areEqual(this.autoSelectedReasonCode, lastHundredYardsStagingTaskHandlerResult.autoSelectedReasonCode) && Intrinsics.areEqual(this.autoSelectedReasonLocalizedString, lastHundredYardsStagingTaskHandlerResult.autoSelectedReasonLocalizedString) && this.isAutoReasonSelectionEdit == lastHundredYardsStagingTaskHandlerResult.isAutoReasonSelectionEdit;
    }

    public final ReasonCodeOption getAutoSelectedReasonCode() {
        return this.autoSelectedReasonCode;
    }

    public final String getAutoSelectedReasonLocalizedString() {
        return this.autoSelectedReasonLocalizedString;
    }

    public final Set<String> getSelectedFulfillmentIds() {
        return this.selectedFulfillmentIds;
    }

    public int hashCode() {
        int iHashCode = this.selectedFulfillmentIds.hashCode() * 31;
        ReasonCodeOption reasonCodeOption = this.autoSelectedReasonCode;
        int iHashCode2 = (iHashCode + (reasonCodeOption == null ? 0 : reasonCodeOption.hashCode())) * 31;
        String str = this.autoSelectedReasonLocalizedString;
        return Boolean.hashCode(this.isAutoReasonSelectionEdit) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final boolean isAutoReasonSelectionEdit() {
        return this.isAutoReasonSelectionEdit;
    }

    public String toString() {
        Set<String> set = this.selectedFulfillmentIds;
        ReasonCodeOption reasonCodeOption = this.autoSelectedReasonCode;
        String str = this.autoSelectedReasonLocalizedString;
        boolean z2 = this.isAutoReasonSelectionEdit;
        StringBuilder sb = new StringBuilder("LastHundredYardsStagingTaskHandlerResult(selectedFulfillmentIds=");
        sb.append(set);
        sb.append(", autoSelectedReasonCode=");
        sb.append(reasonCodeOption);
        sb.append(", autoSelectedReasonLocalizedString=");
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str, ", isAutoReasonSelectionEdit=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, z2);
    }
}
