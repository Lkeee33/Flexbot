package com.amazon.rabbit.android.business.routeassignment.odcs.tsms.models;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DischargeNotification.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/business/routeassignment/odcs/tsms/models/DischargeNotification;", "", "<init>", "()V", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Lcom/amazon/rabbit/android/business/routeassignment/odcs/tsms/models/DischargeNotification$V1;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DischargeNotification {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DischargeNotification.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/business/routeassignment/odcs/tsms/models/DischargeNotification$V1;", "Lcom/amazon/rabbit/android/business/routeassignment/odcs/tsms/models/DischargeNotification;", "paymentCode", "", "messageCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPaymentCode", "()Ljava/lang/String;", "getMessageCode", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class V1 extends DischargeNotification {
        public static final int $stable = 0;
        private final String messageCode;
        private final String paymentCode;

        public V1(String str, String str2) {
            super(null);
            this.paymentCode = str;
            this.messageCode = str2;
        }

        public /* synthetic */ V1(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ V1 copy$default(V1 v1, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = v1.paymentCode;
            }
            if ((i2 & 2) != 0) {
                str2 = v1.messageCode;
            }
            return v1.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPaymentCode() {
            return this.paymentCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageCode() {
            return this.messageCode;
        }

        public final V1 copy(String paymentCode, String messageCode) {
            return new V1(paymentCode, messageCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof V1)) {
                return false;
            }
            V1 v1 = (V1) other;
            return Intrinsics.areEqual(this.paymentCode, v1.paymentCode) && Intrinsics.areEqual(this.messageCode, v1.messageCode);
        }

        public final String getMessageCode() {
            return this.messageCode;
        }

        public final String getPaymentCode() {
            return this.paymentCode;
        }

        public int hashCode() {
            String str = this.paymentCode;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.messageCode;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("V1(paymentCode=", this.paymentCode, ", messageCode=", this.messageCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private DischargeNotification() {
    }

    public /* synthetic */ DischargeNotification(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
