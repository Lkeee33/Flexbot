package com.amazon.driversafety.safetyenforcement.service;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DriverSafetyEnforcementAtStopRequestExecutor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/service/DriverSafetyEnforcementAtStopRequestExecutor;", "", "retrieveAtStopEnforcements", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "enforcementAtStopRequest", "Lcom/amazon/driversafety/safetyenforcement/service/EnforcementAtStopRequest;", "(Lcom/amazon/driversafety/safetyenforcement/service/EnforcementAtStopRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRequestTimeout", "", "requestTimeoutInSeconds", "", "enableNewAtStopAPI", "isEnabled", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverSafetyEnforcementAtStopRequestExecutor {

    /* JADX INFO: compiled from: DriverSafetyEnforcementAtStopRequestExecutor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void enableNewAtStopAPI(DriverSafetyEnforcementAtStopRequestExecutor driverSafetyEnforcementAtStopRequestExecutor, boolean z2) {
            DriverSafetyEnforcementAtStopRequestExecutor.super.enableNewAtStopAPI(z2);
        }

        @Deprecated
        public static void updateRequestTimeout(DriverSafetyEnforcementAtStopRequestExecutor driverSafetyEnforcementAtStopRequestExecutor, int i2) {
            DriverSafetyEnforcementAtStopRequestExecutor.super.updateRequestTimeout(i2);
        }
    }

    default void enableNewAtStopAPI(boolean isEnabled) {
    }

    Object retrieveAtStopEnforcements(EnforcementAtStopRequest enforcementAtStopRequest, Continuation<? super HashMap<String, Boolean>> continuation);

    default void updateRequestTimeout(int requestTimeoutInSeconds) {
    }
}
