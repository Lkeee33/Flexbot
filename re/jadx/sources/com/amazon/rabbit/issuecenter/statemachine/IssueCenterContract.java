package com.amazon.rabbit.issuecenter.statemachine;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IssueCenterBuilder.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/issuecenter/statemachine/IssueCenterContract;", "", "countryCode", "", "isIssueCenterEnabled", "", "entryPoint", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "()Z", "getEntryPoint", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IssueCenterContract {
    public static final int $stable = 0;
    private final String countryCode;
    private final String entryPoint;
    private final boolean isIssueCenterEnabled;

    public IssueCenterContract(String countryCode, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.countryCode = countryCode;
        this.isIssueCenterEnabled = z2;
        this.entryPoint = str;
    }

    public static /* synthetic */ IssueCenterContract copy$default(IssueCenterContract issueCenterContract, String str, boolean z2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = issueCenterContract.countryCode;
        }
        if ((i2 & 2) != 0) {
            z2 = issueCenterContract.isIssueCenterEnabled;
        }
        if ((i2 & 4) != 0) {
            str2 = issueCenterContract.entryPoint;
        }
        return issueCenterContract.copy(str, z2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsIssueCenterEnabled() {
        return this.isIssueCenterEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final IssueCenterContract copy(String countryCode, boolean isIssueCenterEnabled, String entryPoint) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return new IssueCenterContract(countryCode, isIssueCenterEnabled, entryPoint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IssueCenterContract)) {
            return false;
        }
        IssueCenterContract issueCenterContract = (IssueCenterContract) other;
        return Intrinsics.areEqual(this.countryCode, issueCenterContract.countryCode) && this.isIssueCenterEnabled == issueCenterContract.isIssueCenterEnabled && Intrinsics.areEqual(this.entryPoint, issueCenterContract.entryPoint);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(this.countryCode.hashCode() * 31, 31, this.isIssueCenterEnabled);
        String str = this.entryPoint;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final boolean isIssueCenterEnabled() {
        return this.isIssueCenterEnabled;
    }

    public String toString() {
        String str = this.countryCode;
        boolean z2 = this.isIssueCenterEnabled;
        return G$$ExternalSyntheticOutline0.m(AppLaunchChecker$$ExternalSyntheticOutline0.m("IssueCenterContract(countryCode=", str, ", isIssueCenterEnabled=", ", entryPoint=", z2), this.entryPoint, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
