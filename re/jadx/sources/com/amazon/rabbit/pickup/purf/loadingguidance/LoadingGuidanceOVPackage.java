package com.amazon.rabbit.pickup.purf.loadingguidance;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\"\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b#J\u000e\u0010$\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b)J\u000e\u0010*\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b+J\u000e\u0010,\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b-J\u000e\u0010.\u001a\u00020\nHÀ\u0003¢\u0006\u0002\b/J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b1J[\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u00020\nHÖ\u0081\u0004J\n\u00107\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u00068"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceOVPackage;", "", "driverAssist", "", "imageName", "packageType", "packageSize", "scannableId", "sortZone", "stopValue", "", "hwcDisplayText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getDriverAssist$RabbitPickup_Kotlin_release", "()Ljava/lang/String;", "setDriverAssist$RabbitPickup_Kotlin_release", "(Ljava/lang/String;)V", "getImageName$RabbitPickup_Kotlin_release", "setImageName$RabbitPickup_Kotlin_release", "getPackageType$RabbitPickup_Kotlin_release", "setPackageType$RabbitPickup_Kotlin_release", "getPackageSize$RabbitPickup_Kotlin_release", "setPackageSize$RabbitPickup_Kotlin_release", "getScannableId$RabbitPickup_Kotlin_release", "setScannableId$RabbitPickup_Kotlin_release", "getSortZone$RabbitPickup_Kotlin_release", "setSortZone$RabbitPickup_Kotlin_release", "getStopValue$RabbitPickup_Kotlin_release", "()I", "setStopValue$RabbitPickup_Kotlin_release", "(I)V", "getHwcDisplayText$RabbitPickup_Kotlin_release", "setHwcDisplayText$RabbitPickup_Kotlin_release", "component1", "component1$RabbitPickup_Kotlin_release", "component2", "component2$RabbitPickup_Kotlin_release", "component3", "component3$RabbitPickup_Kotlin_release", "component4", "component4$RabbitPickup_Kotlin_release", "component5", "component5$RabbitPickup_Kotlin_release", "component6", "component6$RabbitPickup_Kotlin_release", "component7", "component7$RabbitPickup_Kotlin_release", "component8", "component8$RabbitPickup_Kotlin_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceOVPackage {
    private String driverAssist;
    private String hwcDisplayText;
    private String imageName;
    private String packageSize;
    private String packageType;
    private String scannableId;
    private String sortZone;
    private int stopValue;

    public LoadingGuidanceOVPackage() {
        this(null, null, null, null, null, null, 0, null, 255, null);
    }

    public LoadingGuidanceOVPackage(String driverAssist, String imageName, String packageType, String packageSize, String scannableId, String sortZone, int i2, String str) {
        Intrinsics.checkNotNullParameter(driverAssist, "driverAssist");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(packageSize, "packageSize");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(sortZone, "sortZone");
        this.driverAssist = driverAssist;
        this.imageName = imageName;
        this.packageType = packageType;
        this.packageSize = packageSize;
        this.scannableId = scannableId;
        this.sortZone = sortZone;
        this.stopValue = i2;
        this.hwcDisplayText = str;
    }

    public /* synthetic */ LoadingGuidanceOVPackage(String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? "" : str6, (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? null : str7);
    }

    public static /* synthetic */ LoadingGuidanceOVPackage copy$default(LoadingGuidanceOVPackage loadingGuidanceOVPackage, String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = loadingGuidanceOVPackage.driverAssist;
        }
        if ((i3 & 2) != 0) {
            str2 = loadingGuidanceOVPackage.imageName;
        }
        if ((i3 & 4) != 0) {
            str3 = loadingGuidanceOVPackage.packageType;
        }
        if ((i3 & 8) != 0) {
            str4 = loadingGuidanceOVPackage.packageSize;
        }
        if ((i3 & 16) != 0) {
            str5 = loadingGuidanceOVPackage.scannableId;
        }
        if ((i3 & 32) != 0) {
            str6 = loadingGuidanceOVPackage.sortZone;
        }
        if ((i3 & 64) != 0) {
            i2 = loadingGuidanceOVPackage.stopValue;
        }
        if ((i3 & 128) != 0) {
            str7 = loadingGuidanceOVPackage.hwcDisplayText;
        }
        int i4 = i2;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        return loadingGuidanceOVPackage.copy(str, str2, str3, str4, str9, str10, i4, str8);
    }

    /* JADX INFO: renamed from: component1$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getDriverAssist() {
        return this.driverAssist;
    }

    /* JADX INFO: renamed from: component2$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getImageName() {
        return this.imageName;
    }

    /* JADX INFO: renamed from: component3$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getPackageType() {
        return this.packageType;
    }

    /* JADX INFO: renamed from: component4$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getPackageSize() {
        return this.packageSize;
    }

    /* JADX INFO: renamed from: component5$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component6$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getSortZone() {
        return this.sortZone;
    }

    /* JADX INFO: renamed from: component7$RabbitPickup_Kotlin_release, reason: from getter */
    public final int getStopValue() {
        return this.stopValue;
    }

    /* JADX INFO: renamed from: component8$RabbitPickup_Kotlin_release, reason: from getter */
    public final String getHwcDisplayText() {
        return this.hwcDisplayText;
    }

    public final LoadingGuidanceOVPackage copy(String driverAssist, String imageName, String packageType, String packageSize, String scannableId, String sortZone, int stopValue, String hwcDisplayText) {
        Intrinsics.checkNotNullParameter(driverAssist, "driverAssist");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(packageSize, "packageSize");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(sortZone, "sortZone");
        return new LoadingGuidanceOVPackage(driverAssist, imageName, packageType, packageSize, scannableId, sortZone, stopValue, hwcDisplayText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingGuidanceOVPackage)) {
            return false;
        }
        LoadingGuidanceOVPackage loadingGuidanceOVPackage = (LoadingGuidanceOVPackage) other;
        return Intrinsics.areEqual(this.driverAssist, loadingGuidanceOVPackage.driverAssist) && Intrinsics.areEqual(this.imageName, loadingGuidanceOVPackage.imageName) && Intrinsics.areEqual(this.packageType, loadingGuidanceOVPackage.packageType) && Intrinsics.areEqual(this.packageSize, loadingGuidanceOVPackage.packageSize) && Intrinsics.areEqual(this.scannableId, loadingGuidanceOVPackage.scannableId) && Intrinsics.areEqual(this.sortZone, loadingGuidanceOVPackage.sortZone) && this.stopValue == loadingGuidanceOVPackage.stopValue && Intrinsics.areEqual(this.hwcDisplayText, loadingGuidanceOVPackage.hwcDisplayText);
    }

    public final String getDriverAssist$RabbitPickup_Kotlin_release() {
        return this.driverAssist;
    }

    public final String getHwcDisplayText$RabbitPickup_Kotlin_release() {
        return this.hwcDisplayText;
    }

    public final String getImageName$RabbitPickup_Kotlin_release() {
        return this.imageName;
    }

    public final String getPackageSize$RabbitPickup_Kotlin_release() {
        return this.packageSize;
    }

    public final String getPackageType$RabbitPickup_Kotlin_release() {
        return this.packageType;
    }

    public final String getScannableId$RabbitPickup_Kotlin_release() {
        return this.scannableId;
    }

    public final String getSortZone$RabbitPickup_Kotlin_release() {
        return this.sortZone;
    }

    public final int getStopValue$RabbitPickup_Kotlin_release() {
        return this.stopValue;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.stopValue, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.driverAssist.hashCode() * 31, 31, this.imageName), 31, this.packageType), 31, this.packageSize), 31, this.scannableId), 31, this.sortZone), 31);
        String str = this.hwcDisplayText;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final void setDriverAssist$RabbitPickup_Kotlin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.driverAssist = str;
    }

    public final void setHwcDisplayText$RabbitPickup_Kotlin_release(String str) {
        this.hwcDisplayText = str;
    }

    public final void setImageName$RabbitPickup_Kotlin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageName = str;
    }

    public final void setPackageSize$RabbitPickup_Kotlin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageSize = str;
    }

    public final void setPackageType$RabbitPickup_Kotlin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageType = str;
    }

    public final void setScannableId$RabbitPickup_Kotlin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scannableId = str;
    }

    public final void setSortZone$RabbitPickup_Kotlin_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sortZone = str;
    }

    public final void setStopValue$RabbitPickup_Kotlin_release(int i2) {
        this.stopValue = i2;
    }

    public String toString() {
        String str = this.driverAssist;
        String str2 = this.imageName;
        String str3 = this.packageType;
        String str4 = this.packageSize;
        String str5 = this.scannableId;
        String str6 = this.sortZone;
        int i2 = this.stopValue;
        String str7 = this.hwcDisplayText;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LoadingGuidanceOVPackage(driverAssist=", str, ", imageName=", str2, ", packageType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", packageSize=", str4, ", scannableId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", sortZone=", str6, ", stopValue=");
        sbM.append(i2);
        sbM.append(", hwcDisplayText=");
        sbM.append(str7);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
