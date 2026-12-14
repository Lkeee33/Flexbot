package com.amazon.rabbit.android.data.unifieddeliveryservices;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportationWasteForm.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/PermitDetails;", "", "issuedBy", "", "permitNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getIssuedBy", "()Ljava/lang/String;", "getPermitNumber", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PermitDetails {
    private final String issuedBy;
    private final String permitNumber;

    public PermitDetails(String str, String permitNumber) {
        Intrinsics.checkNotNullParameter(permitNumber, "permitNumber");
        this.issuedBy = str;
        this.permitNumber = permitNumber;
    }

    public /* synthetic */ PermitDetails(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, str2);
    }

    public static /* synthetic */ PermitDetails copy$default(PermitDetails permitDetails, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = permitDetails.issuedBy;
        }
        if ((i2 & 2) != 0) {
            str2 = permitDetails.permitNumber;
        }
        return permitDetails.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIssuedBy() {
        return this.issuedBy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPermitNumber() {
        return this.permitNumber;
    }

    public final PermitDetails copy(String issuedBy, String permitNumber) {
        Intrinsics.checkNotNullParameter(permitNumber, "permitNumber");
        return new PermitDetails(issuedBy, permitNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermitDetails)) {
            return false;
        }
        PermitDetails permitDetails = (PermitDetails) other;
        return Intrinsics.areEqual(this.issuedBy, permitDetails.issuedBy) && Intrinsics.areEqual(this.permitNumber, permitDetails.permitNumber);
    }

    public final String getIssuedBy() {
        return this.issuedBy;
    }

    public final String getPermitNumber() {
        return this.permitNumber;
    }

    public int hashCode() {
        String str = this.issuedBy;
        return this.permitNumber.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("PermitDetails(issuedBy=", this.issuedBy, ", permitNumber=", this.permitNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
