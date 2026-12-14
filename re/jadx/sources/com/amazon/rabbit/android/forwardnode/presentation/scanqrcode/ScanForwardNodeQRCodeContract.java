package com.amazon.rabbit.android.forwardnode.presentation.scanqrcode;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.scanqrcode.DeviceOfflineResources;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanForwardNodeQRCodeContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u009b\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u000203HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00065"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanqrcode/ScanForwardNodeQRCodeContract;", "", "title", "", "manualEntryInstructions", "workflowType", "errorAlertTitle", "errorAlertMessage", "immediateErrorAlertTitle", "immediateErrorAlertMessage", "footerLabel", "footerButtonText", "metricAttributes", "", "expectedScannedString", "deviceOfflineResources", "Lcom/amazon/rabbit/android/scanner/bric/scanqrcode/DeviceOfflineResources;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/amazon/rabbit/android/scanner/bric/scanqrcode/DeviceOfflineResources;)V", "getTitle", "()Ljava/lang/String;", "getManualEntryInstructions", "getWorkflowType", "getErrorAlertTitle", "getErrorAlertMessage", "getImmediateErrorAlertTitle", "getImmediateErrorAlertMessage", "getFooterLabel", "getFooterButtonText", "getMetricAttributes", "()Ljava/util/Map;", "getExpectedScannedString", "getDeviceOfflineResources", "()Lcom/amazon/rabbit/android/scanner/bric/scanqrcode/DeviceOfflineResources;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanForwardNodeQRCodeContract {
    private final DeviceOfflineResources deviceOfflineResources;
    private final String errorAlertMessage;
    private final String errorAlertTitle;
    private final String expectedScannedString;
    private final String footerButtonText;
    private final String footerLabel;
    private final String immediateErrorAlertMessage;
    private final String immediateErrorAlertTitle;
    private final String manualEntryInstructions;
    private final Map<String, String> metricAttributes;
    private final String title;
    private final String workflowType;

    public ScanForwardNodeQRCodeContract(String title, String str, String workflowType, String errorAlertTitle, String errorAlertMessage, String str2, String str3, String str4, String str5, Map<String, String> map, String expectedScannedString, DeviceOfflineResources deviceOfflineResources) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(errorAlertTitle, "errorAlertTitle");
        Intrinsics.checkNotNullParameter(errorAlertMessage, "errorAlertMessage");
        Intrinsics.checkNotNullParameter(expectedScannedString, "expectedScannedString");
        this.title = title;
        this.manualEntryInstructions = str;
        this.workflowType = workflowType;
        this.errorAlertTitle = errorAlertTitle;
        this.errorAlertMessage = errorAlertMessage;
        this.immediateErrorAlertTitle = str2;
        this.immediateErrorAlertMessage = str3;
        this.footerLabel = str4;
        this.footerButtonText = str5;
        this.metricAttributes = map;
        this.expectedScannedString = expectedScannedString;
        this.deviceOfflineResources = deviceOfflineResources;
    }

    public /* synthetic */ ScanForwardNodeQRCodeContract(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map map, String str10, DeviceOfflineResources deviceOfflineResources, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, str3, str4, str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? null : str9, (i2 & 512) != 0 ? null : map, str10, (i2 & 2048) != 0 ? null : deviceOfflineResources);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanForwardNodeQRCodeContract copy$default(ScanForwardNodeQRCodeContract scanForwardNodeQRCodeContract, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map map, String str10, DeviceOfflineResources deviceOfflineResources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanForwardNodeQRCodeContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = scanForwardNodeQRCodeContract.manualEntryInstructions;
        }
        if ((i2 & 4) != 0) {
            str3 = scanForwardNodeQRCodeContract.workflowType;
        }
        if ((i2 & 8) != 0) {
            str4 = scanForwardNodeQRCodeContract.errorAlertTitle;
        }
        if ((i2 & 16) != 0) {
            str5 = scanForwardNodeQRCodeContract.errorAlertMessage;
        }
        if ((i2 & 32) != 0) {
            str6 = scanForwardNodeQRCodeContract.immediateErrorAlertTitle;
        }
        if ((i2 & 64) != 0) {
            str7 = scanForwardNodeQRCodeContract.immediateErrorAlertMessage;
        }
        if ((i2 & 128) != 0) {
            str8 = scanForwardNodeQRCodeContract.footerLabel;
        }
        if ((i2 & 256) != 0) {
            str9 = scanForwardNodeQRCodeContract.footerButtonText;
        }
        if ((i2 & 512) != 0) {
            map = scanForwardNodeQRCodeContract.metricAttributes;
        }
        if ((i2 & 1024) != 0) {
            str10 = scanForwardNodeQRCodeContract.expectedScannedString;
        }
        if ((i2 & 2048) != 0) {
            deviceOfflineResources = scanForwardNodeQRCodeContract.deviceOfflineResources;
        }
        String str11 = str10;
        DeviceOfflineResources deviceOfflineResources2 = deviceOfflineResources;
        String str12 = str9;
        Map map2 = map;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return scanForwardNodeQRCodeContract.copy(str, str2, str3, str4, str15, str16, str13, str14, str12, map2, str11, deviceOfflineResources2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Map<String, String> component10() {
        return this.metricAttributes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExpectedScannedString() {
        return this.expectedScannedString;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DeviceOfflineResources getDeviceOfflineResources() {
        return this.deviceOfflineResources;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getManualEntryInstructions() {
        return this.manualEntryInstructions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorAlertTitle() {
        return this.errorAlertTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorAlertMessage() {
        return this.errorAlertMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImmediateErrorAlertTitle() {
        return this.immediateErrorAlertTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImmediateErrorAlertMessage() {
        return this.immediateErrorAlertMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFooterLabel() {
        return this.footerLabel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFooterButtonText() {
        return this.footerButtonText;
    }

    public final ScanForwardNodeQRCodeContract copy(String title, String manualEntryInstructions, String workflowType, String errorAlertTitle, String errorAlertMessage, String immediateErrorAlertTitle, String immediateErrorAlertMessage, String footerLabel, String footerButtonText, Map<String, String> metricAttributes, String expectedScannedString, DeviceOfflineResources deviceOfflineResources) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(errorAlertTitle, "errorAlertTitle");
        Intrinsics.checkNotNullParameter(errorAlertMessage, "errorAlertMessage");
        Intrinsics.checkNotNullParameter(expectedScannedString, "expectedScannedString");
        return new ScanForwardNodeQRCodeContract(title, manualEntryInstructions, workflowType, errorAlertTitle, errorAlertMessage, immediateErrorAlertTitle, immediateErrorAlertMessage, footerLabel, footerButtonText, metricAttributes, expectedScannedString, deviceOfflineResources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanForwardNodeQRCodeContract)) {
            return false;
        }
        ScanForwardNodeQRCodeContract scanForwardNodeQRCodeContract = (ScanForwardNodeQRCodeContract) other;
        return Intrinsics.areEqual(this.title, scanForwardNodeQRCodeContract.title) && Intrinsics.areEqual(this.manualEntryInstructions, scanForwardNodeQRCodeContract.manualEntryInstructions) && Intrinsics.areEqual(this.workflowType, scanForwardNodeQRCodeContract.workflowType) && Intrinsics.areEqual(this.errorAlertTitle, scanForwardNodeQRCodeContract.errorAlertTitle) && Intrinsics.areEqual(this.errorAlertMessage, scanForwardNodeQRCodeContract.errorAlertMessage) && Intrinsics.areEqual(this.immediateErrorAlertTitle, scanForwardNodeQRCodeContract.immediateErrorAlertTitle) && Intrinsics.areEqual(this.immediateErrorAlertMessage, scanForwardNodeQRCodeContract.immediateErrorAlertMessage) && Intrinsics.areEqual(this.footerLabel, scanForwardNodeQRCodeContract.footerLabel) && Intrinsics.areEqual(this.footerButtonText, scanForwardNodeQRCodeContract.footerButtonText) && Intrinsics.areEqual(this.metricAttributes, scanForwardNodeQRCodeContract.metricAttributes) && Intrinsics.areEqual(this.expectedScannedString, scanForwardNodeQRCodeContract.expectedScannedString) && Intrinsics.areEqual(this.deviceOfflineResources, scanForwardNodeQRCodeContract.deviceOfflineResources);
    }

    public final DeviceOfflineResources getDeviceOfflineResources() {
        return this.deviceOfflineResources;
    }

    public final String getErrorAlertMessage() {
        return this.errorAlertMessage;
    }

    public final String getErrorAlertTitle() {
        return this.errorAlertTitle;
    }

    public final String getExpectedScannedString() {
        return this.expectedScannedString;
    }

    public final String getFooterButtonText() {
        return this.footerButtonText;
    }

    public final String getFooterLabel() {
        return this.footerLabel;
    }

    public final String getImmediateErrorAlertMessage() {
        return this.immediateErrorAlertMessage;
    }

    public final String getImmediateErrorAlertTitle() {
        return this.immediateErrorAlertTitle;
    }

    public final String getManualEntryInstructions() {
        return this.manualEntryInstructions;
    }

    public final Map<String, String> getMetricAttributes() {
        return this.metricAttributes;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.manualEntryInstructions;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.workflowType), 31, this.errorAlertTitle), 31, this.errorAlertMessage);
        String str2 = this.immediateErrorAlertTitle;
        int iHashCode2 = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.immediateErrorAlertMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.footerLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.footerButtonText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, String> map = this.metricAttributes;
        int iM2 = c$$ExternalSyntheticOutline0.m((iHashCode5 + (map == null ? 0 : map.hashCode())) * 31, 31, this.expectedScannedString);
        DeviceOfflineResources deviceOfflineResources = this.deviceOfflineResources;
        return iM2 + (deviceOfflineResources != null ? deviceOfflineResources.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.manualEntryInstructions;
        String str3 = this.workflowType;
        String str4 = this.errorAlertTitle;
        String str5 = this.errorAlertMessage;
        String str6 = this.immediateErrorAlertTitle;
        String str7 = this.immediateErrorAlertMessage;
        String str8 = this.footerLabel;
        String str9 = this.footerButtonText;
        Map<String, String> map = this.metricAttributes;
        String str10 = this.expectedScannedString;
        DeviceOfflineResources deviceOfflineResources = this.deviceOfflineResources;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ScanForwardNodeQRCodeContract(title=", str, ", manualEntryInstructions=", str2, ", workflowType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", errorAlertTitle=", str4, ", errorAlertMessage=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", immediateErrorAlertTitle=", str6, ", immediateErrorAlertMessage=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", footerLabel=", str8, ", footerButtonText=");
        SVGParser$$ExternalSyntheticOutline0.m(sbM, str9, ", metricAttributes=", map, ", expectedScannedString=");
        sbM.append(str10);
        sbM.append(", deviceOfflineResources=");
        sbM.append(deviceOfflineResources);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
