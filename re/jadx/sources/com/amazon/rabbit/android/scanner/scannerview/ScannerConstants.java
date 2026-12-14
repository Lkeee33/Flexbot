package com.amazon.rabbit.android.scanner.scannerview;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/scanner/scannerview/ScannerConstants;", "Ljava/io/Serializable;", "scannerColor", "", "scannerBackgroundColor", "scannerText", "scannerIconType", "Lcom/amazon/rabbit/android/scanner/scannerview/ScannerIconType;", "shouldNotShowAROverlay", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/scanner/scannerview/ScannerIconType;Z)V", "getScannerColor", "()Ljava/lang/String;", "getScannerBackgroundColor", "getScannerText", "getScannerIconType", "()Lcom/amazon/rabbit/android/scanner/scannerview/ScannerIconType;", "getShouldNotShowAROverlay", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannerConstants implements Serializable {
    private static final long serialVersionUID = 1;
    private final String scannerBackgroundColor;
    private final String scannerColor;
    private final ScannerIconType scannerIconType;
    private final String scannerText;
    private final boolean shouldNotShowAROverlay;

    public ScannerConstants(String str, String str2, String str3, ScannerIconType scannerIconType, boolean z2) {
        this.scannerColor = str;
        this.scannerBackgroundColor = str2;
        this.scannerText = str3;
        this.scannerIconType = scannerIconType;
        this.shouldNotShowAROverlay = z2;
    }

    public /* synthetic */ ScannerConstants(String str, String str2, String str3, ScannerIconType scannerIconType, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, scannerIconType, (i2 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ ScannerConstants copy$default(ScannerConstants scannerConstants, String str, String str2, String str3, ScannerIconType scannerIconType, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scannerConstants.scannerColor;
        }
        if ((i2 & 2) != 0) {
            str2 = scannerConstants.scannerBackgroundColor;
        }
        if ((i2 & 4) != 0) {
            str3 = scannerConstants.scannerText;
        }
        if ((i2 & 8) != 0) {
            scannerIconType = scannerConstants.scannerIconType;
        }
        if ((i2 & 16) != 0) {
            z2 = scannerConstants.shouldNotShowAROverlay;
        }
        boolean z3 = z2;
        String str4 = str3;
        return scannerConstants.copy(str, str2, str4, scannerIconType, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannerColor() {
        return this.scannerColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScannerBackgroundColor() {
        return this.scannerBackgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScannerText() {
        return this.scannerText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ScannerIconType getScannerIconType() {
        return this.scannerIconType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShouldNotShowAROverlay() {
        return this.shouldNotShowAROverlay;
    }

    public final ScannerConstants copy(String scannerColor, String scannerBackgroundColor, String scannerText, ScannerIconType scannerIconType, boolean shouldNotShowAROverlay) {
        return new ScannerConstants(scannerColor, scannerBackgroundColor, scannerText, scannerIconType, shouldNotShowAROverlay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannerConstants)) {
            return false;
        }
        ScannerConstants scannerConstants = (ScannerConstants) other;
        return Intrinsics.areEqual(this.scannerColor, scannerConstants.scannerColor) && Intrinsics.areEqual(this.scannerBackgroundColor, scannerConstants.scannerBackgroundColor) && Intrinsics.areEqual(this.scannerText, scannerConstants.scannerText) && this.scannerIconType == scannerConstants.scannerIconType && this.shouldNotShowAROverlay == scannerConstants.shouldNotShowAROverlay;
    }

    public final String getScannerBackgroundColor() {
        return this.scannerBackgroundColor;
    }

    public final String getScannerColor() {
        return this.scannerColor;
    }

    public final ScannerIconType getScannerIconType() {
        return this.scannerIconType;
    }

    public final String getScannerText() {
        return this.scannerText;
    }

    public final boolean getShouldNotShowAROverlay() {
        return this.shouldNotShowAROverlay;
    }

    public int hashCode() {
        String str = this.scannerColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scannerBackgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scannerText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ScannerIconType scannerIconType = this.scannerIconType;
        return Boolean.hashCode(this.shouldNotShowAROverlay) + ((iHashCode3 + (scannerIconType != null ? scannerIconType.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.scannerColor;
        String str2 = this.scannerBackgroundColor;
        String str3 = this.scannerText;
        ScannerIconType scannerIconType = this.scannerIconType;
        boolean z2 = this.shouldNotShowAROverlay;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ScannerConstants(scannerColor=", str, ", scannerBackgroundColor=", str2, ", scannerText=");
        sbM.append(str3);
        sbM.append(", scannerIconType=");
        sbM.append(scannerIconType);
        sbM.append(", shouldNotShowAROverlay=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
