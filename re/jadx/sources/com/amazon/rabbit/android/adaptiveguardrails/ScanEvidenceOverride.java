package com.amazon.rabbit.android.adaptiveguardrails;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanEvidenceConfigProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceOverride;", "", "criteria", "Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceOverrideCriteria;", "value", "Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceConfigValue;", "<init>", "(Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceOverrideCriteria;Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceConfigValue;)V", "getCriteria", "()Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceOverrideCriteria;", "getValue", "()Lcom/amazon/rabbit/android/adaptiveguardrails/ScanEvidenceConfigValue;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanEvidenceOverride {
    private final ScanEvidenceOverrideCriteria criteria;
    private final ScanEvidenceConfigValue value;

    public ScanEvidenceOverride(ScanEvidenceOverrideCriteria criteria, ScanEvidenceConfigValue value) {
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(value, "value");
        this.criteria = criteria;
        this.value = value;
    }

    public static /* synthetic */ ScanEvidenceOverride copy$default(ScanEvidenceOverride scanEvidenceOverride, ScanEvidenceOverrideCriteria scanEvidenceOverrideCriteria, ScanEvidenceConfigValue scanEvidenceConfigValue, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scanEvidenceOverrideCriteria = scanEvidenceOverride.criteria;
        }
        if ((i2 & 2) != 0) {
            scanEvidenceConfigValue = scanEvidenceOverride.value;
        }
        return scanEvidenceOverride.copy(scanEvidenceOverrideCriteria, scanEvidenceConfigValue);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScanEvidenceOverrideCriteria getCriteria() {
        return this.criteria;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ScanEvidenceConfigValue getValue() {
        return this.value;
    }

    public final ScanEvidenceOverride copy(ScanEvidenceOverrideCriteria criteria, ScanEvidenceConfigValue value) {
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        Intrinsics.checkNotNullParameter(value, "value");
        return new ScanEvidenceOverride(criteria, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanEvidenceOverride)) {
            return false;
        }
        ScanEvidenceOverride scanEvidenceOverride = (ScanEvidenceOverride) other;
        return Intrinsics.areEqual(this.criteria, scanEvidenceOverride.criteria) && Intrinsics.areEqual(this.value, scanEvidenceOverride.value);
    }

    public final ScanEvidenceOverrideCriteria getCriteria() {
        return this.criteria;
    }

    public final ScanEvidenceConfigValue getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.criteria.hashCode() * 31);
    }

    public String toString() {
        return "ScanEvidenceOverride(criteria=" + this.criteria + ", value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
