package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.AVIInspectionTaskStatus;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.InspectionTemplate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AviAvailableContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/InspectionRestartResult;", "", "aviInspectionTaskStatus", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/AVIInspectionTaskStatus;", "requestInspectionTemplate", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "restartMode", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/AVIInspectionTaskStatus;Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;Ljava/lang/String;)V", "getAviInspectionTaskStatus", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/AVIInspectionTaskStatus;", "getRequestInspectionTemplate", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "getRestartMode", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InspectionRestartResult {
    public static final int $stable = 8;
    private final AVIInspectionTaskStatus aviInspectionTaskStatus;
    private final InspectionTemplate requestInspectionTemplate;
    private final String restartMode;

    public InspectionRestartResult(AVIInspectionTaskStatus aviInspectionTaskStatus, InspectionTemplate requestInspectionTemplate, String str) {
        Intrinsics.checkNotNullParameter(aviInspectionTaskStatus, "aviInspectionTaskStatus");
        Intrinsics.checkNotNullParameter(requestInspectionTemplate, "requestInspectionTemplate");
        this.aviInspectionTaskStatus = aviInspectionTaskStatus;
        this.requestInspectionTemplate = requestInspectionTemplate;
        this.restartMode = str;
    }

    public static /* synthetic */ InspectionRestartResult copy$default(InspectionRestartResult inspectionRestartResult, AVIInspectionTaskStatus aVIInspectionTaskStatus, InspectionTemplate inspectionTemplate, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            aVIInspectionTaskStatus = inspectionRestartResult.aviInspectionTaskStatus;
        }
        if ((i2 & 2) != 0) {
            inspectionTemplate = inspectionRestartResult.requestInspectionTemplate;
        }
        if ((i2 & 4) != 0) {
            str = inspectionRestartResult.restartMode;
        }
        return inspectionRestartResult.copy(aVIInspectionTaskStatus, inspectionTemplate, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AVIInspectionTaskStatus getAviInspectionTaskStatus() {
        return this.aviInspectionTaskStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InspectionTemplate getRequestInspectionTemplate() {
        return this.requestInspectionTemplate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRestartMode() {
        return this.restartMode;
    }

    public final InspectionRestartResult copy(AVIInspectionTaskStatus aviInspectionTaskStatus, InspectionTemplate requestInspectionTemplate, String restartMode) {
        Intrinsics.checkNotNullParameter(aviInspectionTaskStatus, "aviInspectionTaskStatus");
        Intrinsics.checkNotNullParameter(requestInspectionTemplate, "requestInspectionTemplate");
        return new InspectionRestartResult(aviInspectionTaskStatus, requestInspectionTemplate, restartMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InspectionRestartResult)) {
            return false;
        }
        InspectionRestartResult inspectionRestartResult = (InspectionRestartResult) other;
        return this.aviInspectionTaskStatus == inspectionRestartResult.aviInspectionTaskStatus && Intrinsics.areEqual(this.requestInspectionTemplate, inspectionRestartResult.requestInspectionTemplate) && Intrinsics.areEqual(this.restartMode, inspectionRestartResult.restartMode);
    }

    public final AVIInspectionTaskStatus getAviInspectionTaskStatus() {
        return this.aviInspectionTaskStatus;
    }

    public final InspectionTemplate getRequestInspectionTemplate() {
        return this.requestInspectionTemplate;
    }

    public final String getRestartMode() {
        return this.restartMode;
    }

    public int hashCode() {
        int iHashCode = (this.requestInspectionTemplate.hashCode() + (this.aviInspectionTaskStatus.hashCode() * 31)) * 31;
        String str = this.restartMode;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        AVIInspectionTaskStatus aVIInspectionTaskStatus = this.aviInspectionTaskStatus;
        InspectionTemplate inspectionTemplate = this.requestInspectionTemplate;
        String str = this.restartMode;
        StringBuilder sb = new StringBuilder("InspectionRestartResult(aviInspectionTaskStatus=");
        sb.append(aVIInspectionTaskStatus);
        sb.append(", requestInspectionTemplate=");
        sb.append(inspectionTemplate);
        sb.append(", restartMode=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
