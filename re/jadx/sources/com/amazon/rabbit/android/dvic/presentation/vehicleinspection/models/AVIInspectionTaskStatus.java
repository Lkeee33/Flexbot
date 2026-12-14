package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models;

import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.taskhandler.VehicleInspectionTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: InspectionTaskStatus.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/AVIInspectionTaskStatus;", "", "<init>", "(Ljava/lang/String;I)V", VehicleInspectionTaskHandlerContractKt.VI_RESTART_INSPECTION, "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AVIInspectionTaskStatus {
    RESTART_INSPECTION;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AVIInspectionTaskStatus> getEntries() {
        return $ENTRIES;
    }
}
