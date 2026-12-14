package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderEarningsSummaryPage.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "", "billerId", "", "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBillerId", "()Ljava/lang/String;", "getCountryCode", "getTenantId", "countryPrefersCurrentBalanceNaming", "", "countryPrefersAvailableBalanceNaming", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProviderEarningsBillerInternal {
    private final String billerId;
    private final String countryCode;

    public ProviderEarningsBillerInternal(String billerId, String countryCode) {
        Intrinsics.checkNotNullParameter(billerId, "billerId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.billerId = billerId;
        this.countryCode = countryCode;
    }

    public static /* synthetic */ ProviderEarningsBillerInternal copy$default(ProviderEarningsBillerInternal providerEarningsBillerInternal, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = providerEarningsBillerInternal.billerId;
        }
        if ((i2 & 2) != 0) {
            str2 = providerEarningsBillerInternal.countryCode;
        }
        return providerEarningsBillerInternal.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBillerId() {
        return this.billerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final ProviderEarningsBillerInternal copy(String billerId, String countryCode) {
        Intrinsics.checkNotNullParameter(billerId, "billerId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return new ProviderEarningsBillerInternal(billerId, countryCode);
    }

    public final boolean countryPrefersAvailableBalanceNaming() {
        return ProviderEarningsSummaryPageKt.getCOUNTRIES_PREFERRING_AVAILABLE_BALANCE_NAMING().contains(this.countryCode);
    }

    public final boolean countryPrefersCurrentBalanceNaming() {
        return ProviderEarningsSummaryPageKt.getCOUNTRIES_PREFERING_CURRENT_BALANCE_NAMING().contains(this.countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderEarningsBillerInternal)) {
            return false;
        }
        ProviderEarningsBillerInternal providerEarningsBillerInternal = (ProviderEarningsBillerInternal) other;
        return Intrinsics.areEqual(this.billerId, providerEarningsBillerInternal.billerId) && Intrinsics.areEqual(this.countryCode, providerEarningsBillerInternal.countryCode);
    }

    public final String getBillerId() {
        return this.billerId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getTenantId() {
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(this.countryCode, "_FLEX");
    }

    public int hashCode() {
        return this.countryCode.hashCode() + (this.billerId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("ProviderEarningsBillerInternal(billerId=", this.billerId, ", countryCode=", this.countryCode, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
