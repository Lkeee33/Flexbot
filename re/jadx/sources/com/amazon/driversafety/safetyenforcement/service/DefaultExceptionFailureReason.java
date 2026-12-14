package com.amazon.driversafety.safetyenforcement.service;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverSafetyEnforcementAtStopServiceManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u0001j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00042\n\u0010\t\u001a\u00060\u0002j\u0002`\u0003H\u0096\u0082\u0004¨\u0006\n"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/service/DefaultExceptionFailureReason;", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/amazon/driversafety/safetyenforcement/service/FailureReason;", "Lcom/amazon/driversafety/safetyenforcement/service/ExceptionFailureReason;", "<init>", "()V", "invoke", "p1", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultExceptionFailureReason implements Function1<Exception, FailureReason> {
    @Override // kotlin.jvm.functions.Function1
    public FailureReason invoke(Exception p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return FailureReason.UNKNOWN;
    }
}
