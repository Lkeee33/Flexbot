package com.amazon.rabbit.returns.framework.util;

import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RTSDeadlineProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/framework/util/RTSDeadlineProvider;", "", "getDeadlineForReservation", "", "reservationId", "", "timeZone", "Ljava/util/TimeZone;", "(Ljava/lang/String;Ljava/util/TimeZone;)Ljava/lang/Long;", "RabbitReturnsFramework-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RTSDeadlineProvider {

    /* JADX INFO: compiled from: RTSDeadlineProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Long getDeadlineForReservation$default(RTSDeadlineProvider rTSDeadlineProvider, String str, TimeZone timeZone, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeadlineForReservation");
        }
        if ((i2 & 2) != 0) {
            timeZone = TimeZone.getDefault();
            Intrinsics.checkNotNullExpressionValue(timeZone, "getDefault(...)");
        }
        return rTSDeadlineProvider.getDeadlineForReservation(str, timeZone);
    }

    Long getDeadlineForReservation(String reservationId, TimeZone timeZone);
}
