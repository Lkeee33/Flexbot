package com.amazon.rabbit.lmp.earnings.gateway.models;

import a.B$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BelizeProviderEarnings.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/models/BillerPaymentPreferences;", "", "paymentScheduleType", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/PaymentScheduleType;", "paymentSchedule", "", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/PaymentDay;", "effectiveTime", "", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/gateway/models/PaymentScheduleType;Ljava/util/List;J)V", "getPaymentScheduleType", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/PaymentScheduleType;", "getPaymentSchedule", "()Ljava/util/List;", "getEffectiveTime", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BillerPaymentPreferences {
    private final long effectiveTime;
    private final List<PaymentDay> paymentSchedule;
    private final PaymentScheduleType paymentScheduleType;

    /* JADX WARN: Multi-variable type inference failed */
    public BillerPaymentPreferences(PaymentScheduleType paymentScheduleType, List<? extends PaymentDay> paymentSchedule, long j2) {
        Intrinsics.checkNotNullParameter(paymentScheduleType, "paymentScheduleType");
        Intrinsics.checkNotNullParameter(paymentSchedule, "paymentSchedule");
        this.paymentScheduleType = paymentScheduleType;
        this.paymentSchedule = paymentSchedule;
        this.effectiveTime = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BillerPaymentPreferences copy$default(BillerPaymentPreferences billerPaymentPreferences, PaymentScheduleType paymentScheduleType, List list, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            paymentScheduleType = billerPaymentPreferences.paymentScheduleType;
        }
        if ((i2 & 2) != 0) {
            list = billerPaymentPreferences.paymentSchedule;
        }
        if ((i2 & 4) != 0) {
            j2 = billerPaymentPreferences.effectiveTime;
        }
        return billerPaymentPreferences.copy(paymentScheduleType, list, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentScheduleType getPaymentScheduleType() {
        return this.paymentScheduleType;
    }

    public final List<PaymentDay> component2() {
        return this.paymentSchedule;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEffectiveTime() {
        return this.effectiveTime;
    }

    public final BillerPaymentPreferences copy(PaymentScheduleType paymentScheduleType, List<? extends PaymentDay> paymentSchedule, long effectiveTime) {
        Intrinsics.checkNotNullParameter(paymentScheduleType, "paymentScheduleType");
        Intrinsics.checkNotNullParameter(paymentSchedule, "paymentSchedule");
        return new BillerPaymentPreferences(paymentScheduleType, paymentSchedule, effectiveTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillerPaymentPreferences)) {
            return false;
        }
        BillerPaymentPreferences billerPaymentPreferences = (BillerPaymentPreferences) other;
        return this.paymentScheduleType == billerPaymentPreferences.paymentScheduleType && Intrinsics.areEqual(this.paymentSchedule, billerPaymentPreferences.paymentSchedule) && this.effectiveTime == billerPaymentPreferences.effectiveTime;
    }

    public final long getEffectiveTime() {
        return this.effectiveTime;
    }

    public final List<PaymentDay> getPaymentSchedule() {
        return this.paymentSchedule;
    }

    public final PaymentScheduleType getPaymentScheduleType() {
        return this.paymentScheduleType;
    }

    public int hashCode() {
        return Long.hashCode(this.effectiveTime) + B$$ExternalSyntheticOutline0.m(this.paymentScheduleType.hashCode() * 31, 31, this.paymentSchedule);
    }

    public String toString() {
        PaymentScheduleType paymentScheduleType = this.paymentScheduleType;
        List<PaymentDay> list = this.paymentSchedule;
        long j2 = this.effectiveTime;
        StringBuilder sb = new StringBuilder("BillerPaymentPreferences(paymentScheduleType=");
        sb.append(paymentScheduleType);
        sb.append(", paymentSchedule=");
        sb.append(list);
        sb.append(", effectiveTime=");
        return PendingValue$$ExternalSyntheticOutline0.m(j2, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
