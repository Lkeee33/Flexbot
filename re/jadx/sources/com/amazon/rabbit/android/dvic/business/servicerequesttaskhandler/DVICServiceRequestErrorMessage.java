package com.amazon.rabbit.android.dvic.business.servicerequesttaskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: DVICServiceRequestModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/servicerequesttaskhandler/DVICServiceRequestErrorMessage;", "", "<init>", "()V", DVICServiceRequestErrorMessage.MissingSessionID, "", DVICServiceRequestErrorMessage.MissingVin, DVICServiceRequestErrorMessage.ScanTimestampInvalid, DVICServiceRequestErrorMessage.CertifyTimestampInvalid, DVICServiceRequestErrorMessage.InspectionStartTimestampInvalid, DVICServiceRequestErrorMessage.InspectionEndTimestampInvalid, "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DVICServiceRequestErrorMessage {
    public static final int $stable = 0;
    public static final String CertifyTimestampInvalid = "CertifyTimestampInvalid";
    public static final DVICServiceRequestErrorMessage INSTANCE = new DVICServiceRequestErrorMessage();
    public static final String InspectionEndTimestampInvalid = "InspectionEndTimestampInvalid";
    public static final String InspectionStartTimestampInvalid = "InspectionStartTimestampInvalid";
    public static final String MissingSessionID = "MissingSessionID";
    public static final String MissingVin = "MissingVin";
    public static final String ScanTimestampInvalid = "ScanTimestampInvalid";

    private DVICServiceRequestErrorMessage() {
    }
}
