package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.overview;

import com.amazon.rabbit.android.dvic.business.servicerequesttaskhandler.UnRetryableErrorType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ScanVINOverviewContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/RescanErrorType;", "", "errorType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getErrorType", "()Ljava/lang/String;", "VEHICLE_GROUNDED", "VEHICLE_READY_FOR_AUDIT", "VEHICLE_NOT_FOUND", "INVALID_SESSION", "VEHICLE_LINKED_TO_ANOTHER_DRIVER", "VEHICLE_SWITCH", "NETWORK_CONNECTION_ERROR", "INVALID_DOT_COMPLIANCE", "VEHICLE_INACTIVE", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RescanErrorType {
    VEHICLE_GROUNDED("GROUNDED"),
    VEHICLE_READY_FOR_AUDIT("READY_FOR_AUDIT"),
    VEHICLE_NOT_FOUND(UnRetryableErrorType.VehicleNotFoundException),
    INVALID_SESSION("InvalidSessionException"),
    VEHICLE_LINKED_TO_ANOTHER_DRIVER(UnRetryableErrorType.VehicleAlreadyLinkedException),
    VEHICLE_SWITCH("SWITCH VEHICLE"),
    NETWORK_CONNECTION_ERROR("NetworkConnectionError"),
    INVALID_DOT_COMPLIANCE(UnRetryableErrorType.InvalidDOTComplianceException),
    VEHICLE_INACTIVE(UnRetryableErrorType.VehicleNotActiveException);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String errorType;

    RescanErrorType(String str) {
        this.errorType = str;
    }

    public static EnumEntries<RescanErrorType> getEntries() {
        return $ENTRIES;
    }

    public final String getErrorType() {
        return this.errorType;
    }
}
