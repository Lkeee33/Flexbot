package com.amazon.rabbit.android.reasonselection.autoreasonselection;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoReasonSelectionContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J]\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionMetricAttributes;", "", "actionSource", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionActionSource;", "stopId", "", "addressId", "unitPlaceId", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "contractIds", "reasonCode", "<init>", "(Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionActionSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getActionSource", "()Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionActionSource;", "getStopId", "()Ljava/lang/String;", "getAddressId", "getUnitPlaceId", "getScannableIds", "()Ljava/util/List;", "getContractIds", "getReasonCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoReasonSelectionMetricAttributes {
    private final AutoReasonSelectionActionSource actionSource;
    private final String addressId;
    private final List<String> contractIds;
    private final String reasonCode;
    private final List<String> scannableIds;
    private final String stopId;
    private final String unitPlaceId;

    public AutoReasonSelectionMetricAttributes(AutoReasonSelectionActionSource actionSource, String stopId, String addressId, String str, List<String> scannableIds, List<String> contractIds, String reasonCode) {
        Intrinsics.checkNotNullParameter(actionSource, "actionSource");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(contractIds, "contractIds");
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        this.actionSource = actionSource;
        this.stopId = stopId;
        this.addressId = addressId;
        this.unitPlaceId = str;
        this.scannableIds = scannableIds;
        this.contractIds = contractIds;
        this.reasonCode = reasonCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AutoReasonSelectionMetricAttributes copy$default(AutoReasonSelectionMetricAttributes autoReasonSelectionMetricAttributes, AutoReasonSelectionActionSource autoReasonSelectionActionSource, String str, String str2, String str3, List list, List list2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            autoReasonSelectionActionSource = autoReasonSelectionMetricAttributes.actionSource;
        }
        if ((i2 & 2) != 0) {
            str = autoReasonSelectionMetricAttributes.stopId;
        }
        if ((i2 & 4) != 0) {
            str2 = autoReasonSelectionMetricAttributes.addressId;
        }
        if ((i2 & 8) != 0) {
            str3 = autoReasonSelectionMetricAttributes.unitPlaceId;
        }
        if ((i2 & 16) != 0) {
            list = autoReasonSelectionMetricAttributes.scannableIds;
        }
        if ((i2 & 32) != 0) {
            list2 = autoReasonSelectionMetricAttributes.contractIds;
        }
        if ((i2 & 64) != 0) {
            str4 = autoReasonSelectionMetricAttributes.reasonCode;
        }
        List list3 = list2;
        String str5 = str4;
        List list4 = list;
        String str6 = str2;
        return autoReasonSelectionMetricAttributes.copy(autoReasonSelectionActionSource, str, str6, str3, list4, list3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AutoReasonSelectionActionSource getActionSource() {
        return this.actionSource;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    public final List<String> component5() {
        return this.scannableIds;
    }

    public final List<String> component6() {
        return this.contractIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final AutoReasonSelectionMetricAttributes copy(AutoReasonSelectionActionSource actionSource, String stopId, String addressId, String unitPlaceId, List<String> scannableIds, List<String> contractIds, String reasonCode) {
        Intrinsics.checkNotNullParameter(actionSource, "actionSource");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(contractIds, "contractIds");
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        return new AutoReasonSelectionMetricAttributes(actionSource, stopId, addressId, unitPlaceId, scannableIds, contractIds, reasonCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoReasonSelectionMetricAttributes)) {
            return false;
        }
        AutoReasonSelectionMetricAttributes autoReasonSelectionMetricAttributes = (AutoReasonSelectionMetricAttributes) other;
        return this.actionSource == autoReasonSelectionMetricAttributes.actionSource && Intrinsics.areEqual(this.stopId, autoReasonSelectionMetricAttributes.stopId) && Intrinsics.areEqual(this.addressId, autoReasonSelectionMetricAttributes.addressId) && Intrinsics.areEqual(this.unitPlaceId, autoReasonSelectionMetricAttributes.unitPlaceId) && Intrinsics.areEqual(this.scannableIds, autoReasonSelectionMetricAttributes.scannableIds) && Intrinsics.areEqual(this.contractIds, autoReasonSelectionMetricAttributes.contractIds) && Intrinsics.areEqual(this.reasonCode, autoReasonSelectionMetricAttributes.reasonCode);
    }

    public final AutoReasonSelectionActionSource getActionSource() {
        return this.actionSource;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final List<String> getContractIds() {
        return this.contractIds;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.actionSource.hashCode() * 31, 31, this.stopId), 31, this.addressId);
        String str = this.unitPlaceId;
        return this.reasonCode.hashCode() + B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.scannableIds), 31, this.contractIds);
    }

    public String toString() {
        AutoReasonSelectionActionSource autoReasonSelectionActionSource = this.actionSource;
        String str = this.stopId;
        String str2 = this.addressId;
        String str3 = this.unitPlaceId;
        List<String> list = this.scannableIds;
        List<String> list2 = this.contractIds;
        String str4 = this.reasonCode;
        StringBuilder sb = new StringBuilder("AutoReasonSelectionMetricAttributes(actionSource=");
        sb.append(autoReasonSelectionActionSource);
        sb.append(", stopId=");
        sb.append(str);
        sb.append(", addressId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", unitPlaceId=", str3, ", scannableIds=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list, ", contractIds=", list2, ", reasonCode=");
        return G$$ExternalSyntheticOutline0.m(sb, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
