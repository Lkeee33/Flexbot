package com.amazon.rabbit.android.onroad.presentation.selectpackages;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.IconStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPackagesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/PackageIconUpdate;", "", "packageId", "", "iconStyle", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "scannableId", "trId", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;Ljava/lang/String;Ljava/lang/String;)V", "getPackageId", "()Ljava/lang/String;", "getIconStyle", "()Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "getScannableId", "getTrId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageIconUpdate {
    private final IconStyle iconStyle;
    private final String packageId;
    private final String scannableId;
    private final String trId;

    public PackageIconUpdate(String packageId, IconStyle iconStyle, String scannableId, String trId) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(trId, "trId");
        this.packageId = packageId;
        this.iconStyle = iconStyle;
        this.scannableId = scannableId;
        this.trId = trId;
    }

    public /* synthetic */ PackageIconUpdate(String str, IconStyle iconStyle, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, iconStyle, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3);
    }

    public static /* synthetic */ PackageIconUpdate copy$default(PackageIconUpdate packageIconUpdate, String str, IconStyle iconStyle, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = packageIconUpdate.packageId;
        }
        if ((i2 & 2) != 0) {
            iconStyle = packageIconUpdate.iconStyle;
        }
        if ((i2 & 4) != 0) {
            str2 = packageIconUpdate.scannableId;
        }
        if ((i2 & 8) != 0) {
            str3 = packageIconUpdate.trId;
        }
        return packageIconUpdate.copy(str, iconStyle, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IconStyle getIconStyle() {
        return this.iconStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrId() {
        return this.trId;
    }

    public final PackageIconUpdate copy(String packageId, IconStyle iconStyle, String scannableId, String trId) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(trId, "trId");
        return new PackageIconUpdate(packageId, iconStyle, scannableId, trId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageIconUpdate)) {
            return false;
        }
        PackageIconUpdate packageIconUpdate = (PackageIconUpdate) other;
        return Intrinsics.areEqual(this.packageId, packageIconUpdate.packageId) && Intrinsics.areEqual(this.iconStyle, packageIconUpdate.iconStyle) && Intrinsics.areEqual(this.scannableId, packageIconUpdate.scannableId) && Intrinsics.areEqual(this.trId, packageIconUpdate.trId);
    }

    public final IconStyle getIconStyle() {
        return this.iconStyle;
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final String getTrId() {
        return this.trId;
    }

    public int hashCode() {
        int iHashCode = this.packageId.hashCode() * 31;
        IconStyle iconStyle = this.iconStyle;
        return this.trId.hashCode() + c$$ExternalSyntheticOutline0.m((iHashCode + (iconStyle == null ? 0 : iconStyle.hashCode())) * 31, 31, this.scannableId);
    }

    public String toString() {
        String str = this.packageId;
        IconStyle iconStyle = this.iconStyle;
        String str2 = this.scannableId;
        String str3 = this.trId;
        StringBuilder sb = new StringBuilder("PackageIconUpdate(packageId=");
        sb.append(str);
        sb.append(", iconStyle=");
        sb.append(iconStyle);
        sb.append(", scannableId=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", trId=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
