package com.amazon.rabbit.android.accesspoints.business.elockers.exceptions;

import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerVerifyFulfillmentsFailureReason;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ELockerFailureThrowables.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/exceptions/ELockerVerifyFulfillmentsFailureThrowable;", "", "failureReason", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerVerifyFulfillmentsFailureReason;", "message", "", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerVerifyFulfillmentsFailureReason;Ljava/lang/String;)V", "getFailureReason", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerVerifyFulfillmentsFailureReason;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ELockerVerifyFulfillmentsFailureThrowable extends Throwable {
    private final ELockerVerifyFulfillmentsFailureReason failureReason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ELockerVerifyFulfillmentsFailureThrowable(ELockerVerifyFulfillmentsFailureReason failureReason, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        this.failureReason = failureReason;
    }

    public /* synthetic */ ELockerVerifyFulfillmentsFailureThrowable(ELockerVerifyFulfillmentsFailureReason eLockerVerifyFulfillmentsFailureReason, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(eLockerVerifyFulfillmentsFailureReason, (i2 & 2) != 0 ? null : str);
    }

    public final ELockerVerifyFulfillmentsFailureReason getFailureReason() {
        return this.failureReason;
    }
}
