package com.amazon.rabbit.unifiedpickups.presentation.reviewsummary;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.DrawableRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewSummaryRows.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/PackageHeaderRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "packageName", "", "trackingId", "statusIconRes", "", "isExpanded", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "getPackageName", "()Ljava/lang/String;", "getTrackingId", "getStatusIconRes", "()I", "()Z", "isSameItemAs", "other", "", "component1", "component2", "component3", "component4", "copy", "equals", "hashCode", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageHeaderRow implements TreeNodeValue {
    private final boolean isExpanded;
    private final String packageName;
    private final int statusIconRes;
    private final String trackingId;

    public PackageHeaderRow(String packageName, String trackingId, @DrawableRes int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        this.packageName = packageName;
        this.trackingId = trackingId;
        this.statusIconRes = i2;
        this.isExpanded = z2;
    }

    public /* synthetic */ PackageHeaderRow(String str, String str2, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i2, (i3 & 8) != 0 ? false : z2);
    }

    public static /* synthetic */ PackageHeaderRow copy$default(PackageHeaderRow packageHeaderRow, String str, String str2, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = packageHeaderRow.packageName;
        }
        if ((i3 & 2) != 0) {
            str2 = packageHeaderRow.trackingId;
        }
        if ((i3 & 4) != 0) {
            i2 = packageHeaderRow.statusIconRes;
        }
        if ((i3 & 8) != 0) {
            z2 = packageHeaderRow.isExpanded;
        }
        return packageHeaderRow.copy(str, str2, i2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStatusIconRes() {
        return this.statusIconRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final PackageHeaderRow copy(String packageName, String trackingId, @DrawableRes int statusIconRes, boolean isExpanded) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        return new PackageHeaderRow(packageName, trackingId, statusIconRes, isExpanded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageHeaderRow)) {
            return false;
        }
        PackageHeaderRow packageHeaderRow = (PackageHeaderRow) other;
        return Intrinsics.areEqual(this.packageName, packageHeaderRow.packageName) && Intrinsics.areEqual(this.trackingId, packageHeaderRow.trackingId) && this.statusIconRes == packageHeaderRow.statusIconRes && this.isExpanded == packageHeaderRow.isExpanded;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getStatusIconRes() {
        return this.statusIconRes;
    }

    public final String getTrackingId() {
        return this.trackingId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isExpanded) + F$$ExternalSyntheticOutline0.m(this.statusIconRes, c$$ExternalSyntheticOutline0.m(this.packageName.hashCode() * 31, 31, this.trackingId), 31);
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof PackageHeaderRow)) {
            return false;
        }
        PackageHeaderRow packageHeaderRow = (PackageHeaderRow) other;
        return Intrinsics.areEqual(this.packageName, packageHeaderRow.packageName) && Intrinsics.areEqual(this.trackingId, packageHeaderRow.trackingId);
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.trackingId;
        int i2 = this.statusIconRes;
        boolean z2 = this.isExpanded;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PackageHeaderRow(packageName=", str, ", trackingId=", str2, ", statusIconRes=");
        sbM.append(i2);
        sbM.append(", isExpanded=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
