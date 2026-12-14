package com.amazon.rabbit.android.securedelivery.performsecuredeliverystep;

import a.V$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformSecureDeliveryStepContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0014J\u000e\u0010\u0015\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u0016J/\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/OrderedStepsDetails;", "", "message", "", "subMessages", "", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/OrderedStepsDetails$SubMessage;", "hideOrderedListNumber", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "getMessage$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getSubMessages$RabbitAndroidSecureDelivery_release", "()Ljava/util/List;", "getHideOrderedListNumber$RabbitAndroidSecureDelivery_release", "()Z", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "copy", "equals", "other", "hashCode", "", "toString", "SubMessage", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OrderedStepsDetails {
    private final boolean hideOrderedListNumber;
    private final String message;
    private final List<SubMessage> subMessages;

    /* JADX INFO: compiled from: PerformSecureDeliveryStepContract.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/OrderedStepsDetails$SubMessage;", "", "message", "", "hasBulletPoint", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getMessage$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getHasBulletPoint$RabbitAndroidSecureDelivery_release", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/OrderedStepsDetails$SubMessage;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubMessage {
        private final Boolean hasBulletPoint;
        private final String message;

        public SubMessage(String message, Boolean bool) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.hasBulletPoint = bool;
        }

        public static /* synthetic */ SubMessage copy$default(SubMessage subMessage, String str, Boolean bool, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = subMessage.message;
            }
            if ((i2 & 2) != 0) {
                bool = subMessage.hasBulletPoint;
            }
            return subMessage.copy(str, bool);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final Boolean getHasBulletPoint() {
            return this.hasBulletPoint;
        }

        public final SubMessage copy(String message, Boolean hasBulletPoint) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new SubMessage(message, hasBulletPoint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubMessage)) {
                return false;
            }
            SubMessage subMessage = (SubMessage) other;
            return Intrinsics.areEqual(this.message, subMessage.message) && Intrinsics.areEqual(this.hasBulletPoint, subMessage.hasBulletPoint);
        }

        public final Boolean getHasBulletPoint$RabbitAndroidSecureDelivery_release() {
            return this.hasBulletPoint;
        }

        public final String getMessage$RabbitAndroidSecureDelivery_release() {
            return this.message;
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            Boolean bool = this.hasBulletPoint;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        public String toString() {
            return "SubMessage(message=" + this.message + ", hasBulletPoint=" + this.hasBulletPoint + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public OrderedStepsDetails(String message, List<SubMessage> list, boolean z2) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.subMessages = list;
        this.hideOrderedListNumber = z2;
    }

    public /* synthetic */ OrderedStepsDetails(String str, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i2 & 4) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderedStepsDetails copy$default(OrderedStepsDetails orderedStepsDetails, String str, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orderedStepsDetails.message;
        }
        if ((i2 & 2) != 0) {
            list = orderedStepsDetails.subMessages;
        }
        if ((i2 & 4) != 0) {
            z2 = orderedStepsDetails.hideOrderedListNumber;
        }
        return orderedStepsDetails.copy(str, list, z2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<SubMessage> component2$RabbitAndroidSecureDelivery_release() {
        return this.subMessages;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getHideOrderedListNumber() {
        return this.hideOrderedListNumber;
    }

    public final OrderedStepsDetails copy(String message, List<SubMessage> subMessages, boolean hideOrderedListNumber) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new OrderedStepsDetails(message, subMessages, hideOrderedListNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderedStepsDetails)) {
            return false;
        }
        OrderedStepsDetails orderedStepsDetails = (OrderedStepsDetails) other;
        return Intrinsics.areEqual(this.message, orderedStepsDetails.message) && Intrinsics.areEqual(this.subMessages, orderedStepsDetails.subMessages) && this.hideOrderedListNumber == orderedStepsDetails.hideOrderedListNumber;
    }

    public final boolean getHideOrderedListNumber$RabbitAndroidSecureDelivery_release() {
        return this.hideOrderedListNumber;
    }

    public final String getMessage$RabbitAndroidSecureDelivery_release() {
        return this.message;
    }

    public final List<SubMessage> getSubMessages$RabbitAndroidSecureDelivery_release() {
        return this.subMessages;
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        List<SubMessage> list = this.subMessages;
        return Boolean.hashCode(this.hideOrderedListNumber) + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31);
    }

    public String toString() {
        String str = this.message;
        List<SubMessage> list = this.subMessages;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("OrderedStepsDetails(message=", str, ", subMessages=", ", hideOrderedListNumber=", list), this.hideOrderedListNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
