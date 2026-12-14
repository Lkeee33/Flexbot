package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionTemplate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakePhotoContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoContract;", "", "inspectionTemplate", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "vin", "", DVICStateMachineParams.IDEMPOTENCE_ID, "workflowType", "photoData", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData;)V", "getInspectionTemplate", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "getVin", "()Ljava/lang/String;", "getIdempotenceId", "getWorkflowType", "getPhotoData", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/PhotoData;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TakePhotoContract {
    public static final int $stable = 8;
    private final String idempotenceId;
    private final InspectionTemplate inspectionTemplate;
    private final PhotoData photoData;
    private final String vin;
    private final String workflowType;

    public TakePhotoContract(InspectionTemplate inspectionTemplate, String vin, String idempotenceId, String str, PhotoData photoData) {
        Intrinsics.checkNotNullParameter(inspectionTemplate, "inspectionTemplate");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(photoData, "photoData");
        this.inspectionTemplate = inspectionTemplate;
        this.vin = vin;
        this.idempotenceId = idempotenceId;
        this.workflowType = str;
        this.photoData = photoData;
    }

    public static /* synthetic */ TakePhotoContract copy$default(TakePhotoContract takePhotoContract, InspectionTemplate inspectionTemplate, String str, String str2, String str3, PhotoData photoData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inspectionTemplate = takePhotoContract.inspectionTemplate;
        }
        if ((i2 & 2) != 0) {
            str = takePhotoContract.vin;
        }
        if ((i2 & 4) != 0) {
            str2 = takePhotoContract.idempotenceId;
        }
        if ((i2 & 8) != 0) {
            str3 = takePhotoContract.workflowType;
        }
        if ((i2 & 16) != 0) {
            photoData = takePhotoContract.photoData;
        }
        PhotoData photoData2 = photoData;
        String str4 = str2;
        return takePhotoContract.copy(inspectionTemplate, str, str4, str3, photoData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InspectionTemplate getInspectionTemplate() {
        return this.inspectionTemplate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIdempotenceId() {
        return this.idempotenceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PhotoData getPhotoData() {
        return this.photoData;
    }

    public final TakePhotoContract copy(InspectionTemplate inspectionTemplate, String vin, String idempotenceId, String workflowType, PhotoData photoData) {
        Intrinsics.checkNotNullParameter(inspectionTemplate, "inspectionTemplate");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(photoData, "photoData");
        return new TakePhotoContract(inspectionTemplate, vin, idempotenceId, workflowType, photoData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TakePhotoContract)) {
            return false;
        }
        TakePhotoContract takePhotoContract = (TakePhotoContract) other;
        return Intrinsics.areEqual(this.inspectionTemplate, takePhotoContract.inspectionTemplate) && Intrinsics.areEqual(this.vin, takePhotoContract.vin) && Intrinsics.areEqual(this.idempotenceId, takePhotoContract.idempotenceId) && Intrinsics.areEqual(this.workflowType, takePhotoContract.workflowType) && Intrinsics.areEqual(this.photoData, takePhotoContract.photoData);
    }

    public final String getIdempotenceId() {
        return this.idempotenceId;
    }

    public final InspectionTemplate getInspectionTemplate() {
        return this.inspectionTemplate;
    }

    public final PhotoData getPhotoData() {
        return this.photoData;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.inspectionTemplate.hashCode() * 31, 31, this.vin), 31, this.idempotenceId);
        String str = this.workflowType;
        return this.photoData.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        InspectionTemplate inspectionTemplate = this.inspectionTemplate;
        String str = this.vin;
        String str2 = this.idempotenceId;
        String str3 = this.workflowType;
        PhotoData photoData = this.photoData;
        StringBuilder sb = new StringBuilder("TakePhotoContract(inspectionTemplate=");
        sb.append(inspectionTemplate);
        sb.append(", vin=");
        sb.append(str);
        sb.append(", idempotenceId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", workflowType=", str3, ", photoData=");
        sb.append(photoData);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
