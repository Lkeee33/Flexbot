package com.amazon.rabbit.android.accesspoints.business.elockers.exceptions;

import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerOpenSlotFailureReason;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ELockerFailureThrowables.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/exceptions/ELockerOpenSlotFailureThrowable;", "", "message", "", "failureReason", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerOpenSlotFailureReason;", "failurePackageSubstate", "scannableIdsInTheSlot", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerOpenSlotFailureReason;Ljava/lang/String;Ljava/util/List;)V", "getFailureReason", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerOpenSlotFailureReason;", "getFailurePackageSubstate", "()Ljava/lang/String;", "getScannableIdsInTheSlot", "()Ljava/util/List;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ELockerOpenSlotFailureThrowable extends Throwable {
    private final String failurePackageSubstate;
    private final ELockerOpenSlotFailureReason failureReason;
    private final List<String> scannableIdsInTheSlot;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ELockerOpenSlotFailureThrowable(String message, ELockerOpenSlotFailureReason failureReason, String str, List<String> list) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        this.failureReason = failureReason;
        this.failurePackageSubstate = str;
        this.scannableIdsInTheSlot = list;
    }

    public /* synthetic */ ELockerOpenSlotFailureThrowable(String str, ELockerOpenSlotFailureReason eLockerOpenSlotFailureReason, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, eLockerOpenSlotFailureReason, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : list);
    }

    public final String getFailurePackageSubstate() {
        return this.failurePackageSubstate;
    }

    public final ELockerOpenSlotFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final List<String> getScannableIdsInTheSlot() {
        return this.scannableIdsInTheSlot;
    }
}
