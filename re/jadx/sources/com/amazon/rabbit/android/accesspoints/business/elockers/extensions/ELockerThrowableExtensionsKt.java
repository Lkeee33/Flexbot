package com.amazon.rabbit.android.accesspoints.business.elockers.extensions;

import com.amazon.rabbit.android.accesspoints.business.elockers.exceptions.ELockerCheckInFailureThrowable;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerCheckInFailureReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ELockerThrowableExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getCheckInFailureThrowable", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/exceptions/ELockerCheckInFailureThrowable;", "", "RabbitAndroidAccessPoints_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ELockerThrowableExtensionsKt {
    public static final ELockerCheckInFailureThrowable getCheckInFailureThrowable(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return th instanceof ELockerCheckInFailureThrowable ? (ELockerCheckInFailureThrowable) th : new ELockerCheckInFailureThrowable("Unknown error", ELockerCheckInFailureReason.UNKNOWN_ERROR);
    }
}
