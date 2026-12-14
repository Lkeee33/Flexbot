package com.amazon.rabbit.android.accesspoints.data.elockers.models;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.accesspointdxcore.model.common.enums.PackageState;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ELockerManagerUpdatePackage.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/elockers/models/ELockerManagerUpdatePackage;", "", "scannableId", "", "packageState", "Lcom/amazon/accesspointdxcore/model/common/enums/PackageState;", "packageSubState", "<init>", "(Ljava/lang/String;Lcom/amazon/accesspointdxcore/model/common/enums/PackageState;Ljava/lang/String;)V", "getScannableId", "()Ljava/lang/String;", "getPackageState", "()Lcom/amazon/accesspointdxcore/model/common/enums/PackageState;", "getPackageSubState", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ELockerManagerUpdatePackage {
    private final PackageState packageState;
    private final String packageSubState;
    private final String scannableId;

    public ELockerManagerUpdatePackage(String scannableId, PackageState packageState, String packageSubState) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(packageState, "packageState");
        Intrinsics.checkNotNullParameter(packageSubState, "packageSubState");
        this.scannableId = scannableId;
        this.packageState = packageState;
        this.packageSubState = packageSubState;
    }

    public static /* synthetic */ ELockerManagerUpdatePackage copy$default(ELockerManagerUpdatePackage eLockerManagerUpdatePackage, String str, PackageState packageState, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = eLockerManagerUpdatePackage.scannableId;
        }
        if ((i2 & 2) != 0) {
            packageState = eLockerManagerUpdatePackage.packageState;
        }
        if ((i2 & 4) != 0) {
            str2 = eLockerManagerUpdatePackage.packageSubState;
        }
        return eLockerManagerUpdatePackage.copy(str, packageState, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PackageState getPackageState() {
        return this.packageState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageSubState() {
        return this.packageSubState;
    }

    public final ELockerManagerUpdatePackage copy(String scannableId, PackageState packageState, String packageSubState) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(packageState, "packageState");
        Intrinsics.checkNotNullParameter(packageSubState, "packageSubState");
        return new ELockerManagerUpdatePackage(scannableId, packageState, packageSubState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ELockerManagerUpdatePackage)) {
            return false;
        }
        ELockerManagerUpdatePackage eLockerManagerUpdatePackage = (ELockerManagerUpdatePackage) other;
        return Intrinsics.areEqual(this.scannableId, eLockerManagerUpdatePackage.scannableId) && this.packageState == eLockerManagerUpdatePackage.packageState && Intrinsics.areEqual(this.packageSubState, eLockerManagerUpdatePackage.packageSubState);
    }

    public final PackageState getPackageState() {
        return this.packageState;
    }

    public final String getPackageSubState() {
        return this.packageSubState;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        return this.packageSubState.hashCode() + ((this.packageState.hashCode() + (this.scannableId.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.scannableId;
        PackageState packageState = this.packageState;
        String str2 = this.packageSubState;
        StringBuilder sb = new StringBuilder("ELockerManagerUpdatePackage(scannableId=");
        sb.append(str);
        sb.append(", packageState=");
        sb.append(packageState);
        sb.append(", packageSubState=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
