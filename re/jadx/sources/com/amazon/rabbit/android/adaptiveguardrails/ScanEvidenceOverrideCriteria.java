package com.amazon.rabbit.android.adaptiveguardrails;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.adaptiveguardrails.models.BusinessType;
import com.amazon.rabbit.android.adaptiveguardrails.models.TransporterType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanEvidenceConfigProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceOverrideCriteria;", "", "businessTypes", "", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/BusinessType;", "transporterTypes", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/TransporterType;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getBusinessTypes", "()Ljava/util/List;", "getTransporterTypes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanEvidenceOverrideCriteria {
    private final List<BusinessType> businessTypes;
    private final List<TransporterType> transporterTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public ScanEvidenceOverrideCriteria(List<? extends BusinessType> businessTypes, List<? extends TransporterType> transporterTypes) {
        Intrinsics.checkNotNullParameter(businessTypes, "businessTypes");
        Intrinsics.checkNotNullParameter(transporterTypes, "transporterTypes");
        this.businessTypes = businessTypes;
        this.transporterTypes = transporterTypes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanEvidenceOverrideCriteria copy$default(ScanEvidenceOverrideCriteria scanEvidenceOverrideCriteria, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = scanEvidenceOverrideCriteria.businessTypes;
        }
        if ((i2 & 2) != 0) {
            list2 = scanEvidenceOverrideCriteria.transporterTypes;
        }
        return scanEvidenceOverrideCriteria.copy(list, list2);
    }

    public final List<BusinessType> component1() {
        return this.businessTypes;
    }

    public final List<TransporterType> component2() {
        return this.transporterTypes;
    }

    public final ScanEvidenceOverrideCriteria copy(List<? extends BusinessType> businessTypes, List<? extends TransporterType> transporterTypes) {
        Intrinsics.checkNotNullParameter(businessTypes, "businessTypes");
        Intrinsics.checkNotNullParameter(transporterTypes, "transporterTypes");
        return new ScanEvidenceOverrideCriteria(businessTypes, transporterTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanEvidenceOverrideCriteria)) {
            return false;
        }
        ScanEvidenceOverrideCriteria scanEvidenceOverrideCriteria = (ScanEvidenceOverrideCriteria) other;
        return Intrinsics.areEqual(this.businessTypes, scanEvidenceOverrideCriteria.businessTypes) && Intrinsics.areEqual(this.transporterTypes, scanEvidenceOverrideCriteria.transporterTypes);
    }

    public final List<BusinessType> getBusinessTypes() {
        return this.businessTypes;
    }

    public final List<TransporterType> getTransporterTypes() {
        return this.transporterTypes;
    }

    public int hashCode() {
        return this.transporterTypes.hashCode() + (this.businessTypes.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("ScanEvidenceOverrideCriteria(businessTypes=", ", transporterTypes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.businessTypes, this.transporterTypes);
    }
}
