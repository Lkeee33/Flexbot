package com.amazon.rabbit.android.accesspoints.presentation.scancounterqrcode;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accesspoints.business.counters.WorkflowType;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanCounterQRCodeContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0017J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeContract;", "", "title", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "manualEntryInstructions", "workflowType", "Lcom/amazon/rabbit/android/accesspoints/business/counters/WorkflowType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/accesspoints/business/counters/WorkflowType;)V", "getTitle$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getAccessPointId$RabbitAndroidAccessPoints_release", "getManualEntryInstructions$RabbitAndroidAccessPoints_release", "getWorkflowType$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/business/counters/WorkflowType;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanCounterQRCodeContract {
    private final String accessPointId;
    private final String manualEntryInstructions;
    private final String title;
    private final WorkflowType workflowType;

    public ScanCounterQRCodeContract(String title, String accessPointId, String manualEntryInstructions, WorkflowType workflowType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(manualEntryInstructions, "manualEntryInstructions");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.title = title;
        this.accessPointId = accessPointId;
        this.manualEntryInstructions = manualEntryInstructions;
        this.workflowType = workflowType;
    }

    public static /* synthetic */ ScanCounterQRCodeContract copy$default(ScanCounterQRCodeContract scanCounterQRCodeContract, String str, String str2, String str3, WorkflowType workflowType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanCounterQRCodeContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = scanCounterQRCodeContract.accessPointId;
        }
        if ((i2 & 4) != 0) {
            str3 = scanCounterQRCodeContract.manualEntryInstructions;
        }
        if ((i2 & 8) != 0) {
            workflowType = scanCounterQRCodeContract.workflowType;
        }
        return scanCounterQRCodeContract.copy(str, str2, str3, workflowType);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getManualEntryInstructions() {
        return this.manualEntryInstructions;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final WorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public final ScanCounterQRCodeContract copy(String title, String accessPointId, String manualEntryInstructions, WorkflowType workflowType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(manualEntryInstructions, "manualEntryInstructions");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new ScanCounterQRCodeContract(title, accessPointId, manualEntryInstructions, workflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanCounterQRCodeContract)) {
            return false;
        }
        ScanCounterQRCodeContract scanCounterQRCodeContract = (ScanCounterQRCodeContract) other;
        return Intrinsics.areEqual(this.title, scanCounterQRCodeContract.title) && Intrinsics.areEqual(this.accessPointId, scanCounterQRCodeContract.accessPointId) && Intrinsics.areEqual(this.manualEntryInstructions, scanCounterQRCodeContract.manualEntryInstructions) && this.workflowType == scanCounterQRCodeContract.workflowType;
    }

    public final String getAccessPointId$RabbitAndroidAccessPoints_release() {
        return this.accessPointId;
    }

    public final String getManualEntryInstructions$RabbitAndroidAccessPoints_release() {
        return this.manualEntryInstructions;
    }

    public final String getTitle$RabbitAndroidAccessPoints_release() {
        return this.title;
    }

    public final WorkflowType getWorkflowType$RabbitAndroidAccessPoints_release() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.workflowType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.accessPointId), 31, this.manualEntryInstructions);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.accessPointId;
        String str3 = this.manualEntryInstructions;
        WorkflowType workflowType = this.workflowType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ScanCounterQRCodeContract(title=", str, ", accessPointId=", str2, ", manualEntryInstructions=");
        sbM.append(str3);
        sbM.append(", workflowType=");
        sbM.append(workflowType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
