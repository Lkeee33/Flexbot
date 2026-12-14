package com.amazon.rabbit.returns.business.returnsreminderservice;

import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.framework.returnsreminderservice.ReturnNotificationType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsReminderServiceNotification.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnsReminderServiceNotification;", "", "<init>", "()V", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnsReminderServiceNotification$V1;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReturnsReminderServiceNotification {

    /* JADX INFO: compiled from: ReturnsReminderServiceNotification.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnsReminderServiceNotification$V1;", "Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnsReminderServiceNotification;", "notificationType", "Lcom/amazon/rabbit/returns/framework/returnsreminderservice/ReturnNotificationType;", "locations", "", "deadline", "", "reasonCode", "<init>", "(Lcom/amazon/rabbit/returns/framework/returnsreminderservice/ReturnNotificationType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getNotificationType", "()Lcom/amazon/rabbit/returns/framework/returnsreminderservice/ReturnNotificationType;", "getLocations", "()Ljava/lang/String;", "getDeadline", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getReasonCode", "component1", "component2", "component3", "component4", "copy", "(Lcom/amazon/rabbit/returns/framework/returnsreminderservice/ReturnNotificationType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/amazon/rabbit/returns/business/returnsreminderservice/ReturnsReminderServiceNotification$V1;", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class V1 extends ReturnsReminderServiceNotification {
        private final Long deadline;
        private final String locations;
        private final ReturnNotificationType notificationType;
        private final String reasonCode;

        public V1(ReturnNotificationType returnNotificationType, String str, Long l2, String str2) {
            super(null);
            this.notificationType = returnNotificationType;
            this.locations = str;
            this.deadline = l2;
            this.reasonCode = str2;
        }

        public /* synthetic */ V1(ReturnNotificationType returnNotificationType, String str, Long l2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(returnNotificationType, str, (i2 & 4) != 0 ? null : l2, (i2 & 8) != 0 ? null : str2);
        }

        public static /* synthetic */ V1 copy$default(V1 v1, ReturnNotificationType returnNotificationType, String str, Long l2, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                returnNotificationType = v1.notificationType;
            }
            if ((i2 & 2) != 0) {
                str = v1.locations;
            }
            if ((i2 & 4) != 0) {
                l2 = v1.deadline;
            }
            if ((i2 & 8) != 0) {
                str2 = v1.reasonCode;
            }
            return v1.copy(returnNotificationType, str, l2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReturnNotificationType getNotificationType() {
            return this.notificationType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocations() {
            return this.locations;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getDeadline() {
            return this.deadline;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReasonCode() {
            return this.reasonCode;
        }

        public final V1 copy(ReturnNotificationType notificationType, String locations, Long deadline, String reasonCode) {
            return new V1(notificationType, locations, deadline, reasonCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof V1)) {
                return false;
            }
            V1 v1 = (V1) other;
            return this.notificationType == v1.notificationType && Intrinsics.areEqual(this.locations, v1.locations) && Intrinsics.areEqual(this.deadline, v1.deadline) && Intrinsics.areEqual(this.reasonCode, v1.reasonCode);
        }

        public final Long getDeadline() {
            return this.deadline;
        }

        public final String getLocations() {
            return this.locations;
        }

        public final ReturnNotificationType getNotificationType() {
            return this.notificationType;
        }

        public final String getReasonCode() {
            return this.reasonCode;
        }

        public int hashCode() {
            ReturnNotificationType returnNotificationType = this.notificationType;
            int iHashCode = (returnNotificationType == null ? 0 : returnNotificationType.hashCode()) * 31;
            String str = this.locations;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l2 = this.deadline;
            int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
            String str2 = this.reasonCode;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "V1(notificationType=" + this.notificationType + ", locations=" + this.locations + ", deadline=" + this.deadline + ", reasonCode=" + this.reasonCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ReturnsReminderServiceNotification() {
    }

    public /* synthetic */ ReturnsReminderServiceNotification(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
