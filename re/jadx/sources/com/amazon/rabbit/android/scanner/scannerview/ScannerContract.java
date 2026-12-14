package com.amazon.rabbit.android.scanner.scannerview;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.gating.DeviceResolution;
import com.amazon.rabbit.android.scanner.gating.NotInRouteBehavior;
import com.amazon.rabbit.android.scanner.gating.ScannerType;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010!\u001a\u00020\u000eHÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003Jg\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0014\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001b¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/scanner/scannerview/ScannerContract;", "Ljava/io/Serializable;", "scannerType", "Lcom/amazon/rabbit/android/scanner/gating/ScannerType;", "deviceResolution", "Lcom/amazon/rabbit/android/scanner/gating/DeviceResolution;", "notInRouteBehavior", "Lcom/amazon/rabbit/android/scanner/gating/NotInRouteBehavior;", "scannableIdToConstants", "", "", "Lcom/amazon/rabbit/android/scanner/scannerview/ScannerConstants;", "amazonBarcodeToScannableId", "isScanEvidenceEnabled", "", "isOffRouteDetectionEnabled", "<init>", "(Lcom/amazon/rabbit/android/scanner/gating/ScannerType;Lcom/amazon/rabbit/android/scanner/gating/DeviceResolution;Lcom/amazon/rabbit/android/scanner/gating/NotInRouteBehavior;Ljava/util/Map;Ljava/util/Map;ZZ)V", "getScannerType", "()Lcom/amazon/rabbit/android/scanner/gating/ScannerType;", "getDeviceResolution", "()Lcom/amazon/rabbit/android/scanner/gating/DeviceResolution;", "getNotInRouteBehavior", "()Lcom/amazon/rabbit/android/scanner/gating/NotInRouteBehavior;", "getScannableIdToConstants", "()Ljava/util/Map;", "getAmazonBarcodeToScannableId", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannerContract implements Serializable {
    private static final long serialVersionUID = 1;
    private final Map<String, String> amazonBarcodeToScannableId;
    private final DeviceResolution deviceResolution;
    private final boolean isOffRouteDetectionEnabled;
    private final boolean isScanEvidenceEnabled;
    private final NotInRouteBehavior notInRouteBehavior;
    private final Map<String, ScannerConstants> scannableIdToConstants;
    private final ScannerType scannerType;

    public ScannerContract(ScannerType scannerType, DeviceResolution deviceResolution, NotInRouteBehavior notInRouteBehavior, Map<String, ScannerConstants> scannableIdToConstants, Map<String, String> amazonBarcodeToScannableId, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(scannerType, "scannerType");
        Intrinsics.checkNotNullParameter(deviceResolution, "deviceResolution");
        Intrinsics.checkNotNullParameter(notInRouteBehavior, "notInRouteBehavior");
        Intrinsics.checkNotNullParameter(scannableIdToConstants, "scannableIdToConstants");
        Intrinsics.checkNotNullParameter(amazonBarcodeToScannableId, "amazonBarcodeToScannableId");
        this.scannerType = scannerType;
        this.deviceResolution = deviceResolution;
        this.notInRouteBehavior = notInRouteBehavior;
        this.scannableIdToConstants = scannableIdToConstants;
        this.amazonBarcodeToScannableId = amazonBarcodeToScannableId;
        this.isScanEvidenceEnabled = z2;
        this.isOffRouteDetectionEnabled = z3;
    }

    public /* synthetic */ ScannerContract(ScannerType scannerType, DeviceResolution deviceResolution, NotInRouteBehavior notInRouteBehavior, Map map, Map map2, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ScannerType.DEFAULT_CAMERA : scannerType, (i2 & 2) != 0 ? DeviceResolution.QHD : deviceResolution, (i2 & 4) != 0 ? NotInRouteBehavior.CONTROL : notInRouteBehavior, map, map2, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScannerContract copy$default(ScannerContract scannerContract, ScannerType scannerType, DeviceResolution deviceResolution, NotInRouteBehavior notInRouteBehavior, Map map, Map map2, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scannerType = scannerContract.scannerType;
        }
        if ((i2 & 2) != 0) {
            deviceResolution = scannerContract.deviceResolution;
        }
        if ((i2 & 4) != 0) {
            notInRouteBehavior = scannerContract.notInRouteBehavior;
        }
        if ((i2 & 8) != 0) {
            map = scannerContract.scannableIdToConstants;
        }
        if ((i2 & 16) != 0) {
            map2 = scannerContract.amazonBarcodeToScannableId;
        }
        if ((i2 & 32) != 0) {
            z2 = scannerContract.isScanEvidenceEnabled;
        }
        if ((i2 & 64) != 0) {
            z3 = scannerContract.isOffRouteDetectionEnabled;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        Map map3 = map2;
        NotInRouteBehavior notInRouteBehavior2 = notInRouteBehavior;
        return scannerContract.copy(scannerType, deviceResolution, notInRouteBehavior2, map, map3, z4, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScannerType getScannerType() {
        return this.scannerType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceResolution getDeviceResolution() {
        return this.deviceResolution;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NotInRouteBehavior getNotInRouteBehavior() {
        return this.notInRouteBehavior;
    }

    public final Map<String, ScannerConstants> component4() {
        return this.scannableIdToConstants;
    }

    public final Map<String, String> component5() {
        return this.amazonBarcodeToScannableId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsScanEvidenceEnabled() {
        return this.isScanEvidenceEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsOffRouteDetectionEnabled() {
        return this.isOffRouteDetectionEnabled;
    }

    public final ScannerContract copy(ScannerType scannerType, DeviceResolution deviceResolution, NotInRouteBehavior notInRouteBehavior, Map<String, ScannerConstants> scannableIdToConstants, Map<String, String> amazonBarcodeToScannableId, boolean isScanEvidenceEnabled, boolean isOffRouteDetectionEnabled) {
        Intrinsics.checkNotNullParameter(scannerType, "scannerType");
        Intrinsics.checkNotNullParameter(deviceResolution, "deviceResolution");
        Intrinsics.checkNotNullParameter(notInRouteBehavior, "notInRouteBehavior");
        Intrinsics.checkNotNullParameter(scannableIdToConstants, "scannableIdToConstants");
        Intrinsics.checkNotNullParameter(amazonBarcodeToScannableId, "amazonBarcodeToScannableId");
        return new ScannerContract(scannerType, deviceResolution, notInRouteBehavior, scannableIdToConstants, amazonBarcodeToScannableId, isScanEvidenceEnabled, isOffRouteDetectionEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannerContract)) {
            return false;
        }
        ScannerContract scannerContract = (ScannerContract) other;
        return this.scannerType == scannerContract.scannerType && this.deviceResolution == scannerContract.deviceResolution && this.notInRouteBehavior == scannerContract.notInRouteBehavior && Intrinsics.areEqual(this.scannableIdToConstants, scannerContract.scannableIdToConstants) && Intrinsics.areEqual(this.amazonBarcodeToScannableId, scannerContract.amazonBarcodeToScannableId) && this.isScanEvidenceEnabled == scannerContract.isScanEvidenceEnabled && this.isOffRouteDetectionEnabled == scannerContract.isOffRouteDetectionEnabled;
    }

    public final Map<String, String> getAmazonBarcodeToScannableId() {
        return this.amazonBarcodeToScannableId;
    }

    public final DeviceResolution getDeviceResolution() {
        return this.deviceResolution;
    }

    public final NotInRouteBehavior getNotInRouteBehavior() {
        return this.notInRouteBehavior;
    }

    public final Map<String, ScannerConstants> getScannableIdToConstants() {
        return this.scannableIdToConstants;
    }

    public final ScannerType getScannerType() {
        return this.scannerType;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isOffRouteDetectionEnabled) + J$$ExternalSyntheticOutline0.m(DoubleList$$ExternalSyntheticOutline0.m(this.amazonBarcodeToScannableId, DoubleList$$ExternalSyntheticOutline0.m(this.scannableIdToConstants, (this.notInRouteBehavior.hashCode() + ((this.deviceResolution.hashCode() + (this.scannerType.hashCode() * 31)) * 31)) * 31, 31), 31), 31, this.isScanEvidenceEnabled);
    }

    public final boolean isOffRouteDetectionEnabled() {
        return this.isOffRouteDetectionEnabled;
    }

    public final boolean isScanEvidenceEnabled() {
        return this.isScanEvidenceEnabled;
    }

    public String toString() {
        ScannerType scannerType = this.scannerType;
        DeviceResolution deviceResolution = this.deviceResolution;
        NotInRouteBehavior notInRouteBehavior = this.notInRouteBehavior;
        Map<String, ScannerConstants> map = this.scannableIdToConstants;
        Map<String, String> map2 = this.amazonBarcodeToScannableId;
        boolean z2 = this.isScanEvidenceEnabled;
        boolean z3 = this.isOffRouteDetectionEnabled;
        StringBuilder sb = new StringBuilder("ScannerContract(scannerType=");
        sb.append(scannerType);
        sb.append(", deviceResolution=");
        sb.append(deviceResolution);
        sb.append(", notInRouteBehavior=");
        sb.append(notInRouteBehavior);
        sb.append(", scannableIdToConstants=");
        sb.append(map);
        sb.append(", amazonBarcodeToScannableId=");
        sb.append(map2);
        sb.append(", isScanEvidenceEnabled=");
        sb.append(z2);
        sb.append(", isOffRouteDetectionEnabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
