package com.amazon.rabbit.activityhub.rewards.model;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDetails.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/DetailItem;", "", "detailId", "", "benefitProvider", "showEnrollment", "", "showAccess", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getDetailId", "()Ljava/lang/String;", "getBenefitProvider", "getShowEnrollment", "()Z", "getShowAccess", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetailItem {
    public static final int $stable = 0;
    private final String benefitProvider;
    private final String detailId;
    private final boolean showAccess;
    private final boolean showEnrollment;

    public DetailItem(String detailId, String str, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(detailId, "detailId");
        this.detailId = detailId;
        this.benefitProvider = str;
        this.showEnrollment = z2;
        this.showAccess = z3;
    }

    public /* synthetic */ DetailItem(String str, String str2, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3);
    }

    public static /* synthetic */ DetailItem copy$default(DetailItem detailItem, String str, String str2, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = detailItem.detailId;
        }
        if ((i2 & 2) != 0) {
            str2 = detailItem.benefitProvider;
        }
        if ((i2 & 4) != 0) {
            z2 = detailItem.showEnrollment;
        }
        if ((i2 & 8) != 0) {
            z3 = detailItem.showAccess;
        }
        return detailItem.copy(str, str2, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDetailId() {
        return this.detailId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBenefitProvider() {
        return this.benefitProvider;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowEnrollment() {
        return this.showEnrollment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowAccess() {
        return this.showAccess;
    }

    public final DetailItem copy(String detailId, String benefitProvider, boolean showEnrollment, boolean showAccess) {
        Intrinsics.checkNotNullParameter(detailId, "detailId");
        return new DetailItem(detailId, benefitProvider, showEnrollment, showAccess);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailItem)) {
            return false;
        }
        DetailItem detailItem = (DetailItem) other;
        return Intrinsics.areEqual(this.detailId, detailItem.detailId) && Intrinsics.areEqual(this.benefitProvider, detailItem.benefitProvider) && this.showEnrollment == detailItem.showEnrollment && this.showAccess == detailItem.showAccess;
    }

    public final String getBenefitProvider() {
        return this.benefitProvider;
    }

    public final String getDetailId() {
        return this.detailId;
    }

    public final boolean getShowAccess() {
        return this.showAccess;
    }

    public final boolean getShowEnrollment() {
        return this.showEnrollment;
    }

    public int hashCode() {
        int iHashCode = this.detailId.hashCode() * 31;
        String str = this.benefitProvider;
        return Boolean.hashCode(this.showAccess) + J$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.showEnrollment);
    }

    public String toString() {
        String str = this.detailId;
        String str2 = this.benefitProvider;
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(MetricSchema$$ExternalSyntheticOutline2.m("DetailItem(detailId=", str, ", benefitProvider=", str2, ", showEnrollment="), this.showEnrollment, ", showAccess=", this.showAccess, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
