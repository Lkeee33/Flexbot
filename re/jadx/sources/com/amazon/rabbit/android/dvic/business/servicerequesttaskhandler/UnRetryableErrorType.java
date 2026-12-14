package com.amazon.rabbit.android.dvic.business.servicerequesttaskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: DVICServiceRequestModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/servicerequesttaskhandler/UnRetryableErrorType;", "", "<init>", "()V", UnRetryableErrorType.TSMSSessionNotFoundException, "", UnRetryableErrorType.VehicleNotFoundException, UnRetryableErrorType.InvalidDOTComplianceException, UnRetryableErrorType.VehicleAlreadyLinkedException, UnRetryableErrorType.TemplateNotFoundException, UnRetryableErrorType.VehicleNotActiveException, "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnRetryableErrorType {
    public static final int $stable = 0;
    public static final UnRetryableErrorType INSTANCE = new UnRetryableErrorType();
    public static final String InvalidDOTComplianceException = "InvalidDOTComplianceException";
    public static final String TSMSSessionNotFoundException = "TSMSSessionNotFoundException";
    public static final String TemplateNotFoundException = "TemplateNotFoundException";
    public static final String VehicleAlreadyLinkedException = "VehicleAlreadyLinkedException";
    public static final String VehicleNotActiveException = "VehicleNotActiveException";
    public static final String VehicleNotFoundException = "VehicleNotFoundException";

    private UnRetryableErrorType() {
    }
}
