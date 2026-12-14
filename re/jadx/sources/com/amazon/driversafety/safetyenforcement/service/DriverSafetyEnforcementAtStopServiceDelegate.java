package com.amazon.driversafety.safetyenforcement.service;

import com.amazon.driversafety.safetyenforcement.Logger;
import com.amazon.mobile.attestation.AttestationMetricValue;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: DriverSafetyEnforcementAtStopServiceDelegate.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/service/DriverSafetyEnforcementAtStopServiceDelegate;", "", "fetchEnforcements", "Lcom/amazon/driversafety/safetyenforcement/service/EnforcementAtStopServiceResponse;", "isCacheRequest", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "summaryAcknowledged", "", "updateRequestTimeout", "summaryRequestTimeoutInSeconds", "", "setLogger", "newLogger", "Lcom/amazon/driversafety/safetyenforcement/Logger;", "enableNewAtStopAPI", "isEnabled", "setCacheRequestJob", "cacheRequestJob", "Lkotlinx/coroutines/Job;", "resetStartWindowForNewSessions", "sessionTimestamp", "", AttestationMetricValue.FLOW_RESET, "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverSafetyEnforcementAtStopServiceDelegate {

    /* JADX INFO: compiled from: DriverSafetyEnforcementAtStopServiceDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void enableNewAtStopAPI(DriverSafetyEnforcementAtStopServiceDelegate driverSafetyEnforcementAtStopServiceDelegate, boolean z2) {
            DriverSafetyEnforcementAtStopServiceDelegate.super.enableNewAtStopAPI(z2);
        }

        @Deprecated
        public static void reset(DriverSafetyEnforcementAtStopServiceDelegate driverSafetyEnforcementAtStopServiceDelegate) {
            DriverSafetyEnforcementAtStopServiceDelegate.super.reset();
        }

        @Deprecated
        public static void resetStartWindowForNewSessions(DriverSafetyEnforcementAtStopServiceDelegate driverSafetyEnforcementAtStopServiceDelegate, long j2) {
            DriverSafetyEnforcementAtStopServiceDelegate.super.resetStartWindowForNewSessions(j2);
        }

        @Deprecated
        public static void setCacheRequestJob(DriverSafetyEnforcementAtStopServiceDelegate driverSafetyEnforcementAtStopServiceDelegate, Job cacheRequestJob) {
            Intrinsics.checkNotNullParameter(cacheRequestJob, "cacheRequestJob");
            DriverSafetyEnforcementAtStopServiceDelegate.super.setCacheRequestJob(cacheRequestJob);
        }

        @Deprecated
        public static void setLogger(DriverSafetyEnforcementAtStopServiceDelegate driverSafetyEnforcementAtStopServiceDelegate, Logger newLogger) {
            Intrinsics.checkNotNullParameter(newLogger, "newLogger");
            DriverSafetyEnforcementAtStopServiceDelegate.super.setLogger(newLogger);
        }

        @Deprecated
        public static void updateRequestTimeout(DriverSafetyEnforcementAtStopServiceDelegate driverSafetyEnforcementAtStopServiceDelegate, int i2) {
            DriverSafetyEnforcementAtStopServiceDelegate.super.updateRequestTimeout(i2);
        }
    }

    default void enableNewAtStopAPI(boolean isEnabled) {
    }

    Object fetchEnforcements(boolean z2, Continuation<? super EnforcementAtStopServiceResponse> continuation);

    default void reset() {
    }

    default void resetStartWindowForNewSessions(long sessionTimestamp) {
    }

    default void setCacheRequestJob(Job cacheRequestJob) {
        Intrinsics.checkNotNullParameter(cacheRequestJob, "cacheRequestJob");
    }

    default void setLogger(Logger newLogger) {
        Intrinsics.checkNotNullParameter(newLogger, "newLogger");
    }

    void summaryAcknowledged();

    default void updateRequestTimeout(int summaryRequestTimeoutInSeconds) {
    }
}
