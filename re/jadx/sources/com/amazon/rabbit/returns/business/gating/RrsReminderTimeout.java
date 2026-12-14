package com.amazon.rabbit.returns.business.gating;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RafikiReturnsGatingManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/returns/business/gating/RrsReminderTimeout;", "", "<init>", "()V", "DEFAULT_MILLIS", "", "T1_MILLIS", "T2_MILLIS", "T3_MILLIS", "T4_MILLIS", "resolveMillis", "isTreatment", "Lkotlin/Function1;", "", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RrsReminderTimeout {
    public static final long DEFAULT_MILLIS = 3000;
    public static final RrsReminderTimeout INSTANCE = new RrsReminderTimeout();
    public static final long T1_MILLIS = 5000;
    public static final long T2_MILLIS = 10000;
    public static final long T3_MILLIS = 15000;
    public static final long T4_MILLIS = 30000;

    private RrsReminderTimeout() {
    }

    public final long resolveMillis(Function1<? super String, Boolean> isTreatment) {
        Intrinsics.checkNotNullParameter(isTreatment, "isTreatment");
        if (isTreatment.invoke("T1").booleanValue()) {
            return 5000L;
        }
        if (isTreatment.invoke("T2").booleanValue()) {
            return 10000L;
        }
        if (isTreatment.invoke("T3").booleanValue()) {
            return 15000L;
        }
        return isTreatment.invoke("T4").booleanValue() ? 30000L : 3000L;
    }
}
