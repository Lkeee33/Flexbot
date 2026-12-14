package com.amazon.rabbit.android.delivery.displaydeliverysummary;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewDisplayDeliverySummaryReasonContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0011J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/delivery/displaydeliverysummary/ViewDisplayDeliverySummaryReasonContract;", "", "reasonCodeText", "", "recipientName", DeliveryActivity.RECIPIENT_DOOR_NUMBER_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReasonCodeText$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "getRecipientName$RabbitAndroidStandardDelivery_release", "getRecipientDoorNumber$RabbitAndroidStandardDelivery_release", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "component3", "component3$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewDisplayDeliverySummaryReasonContract {
    private final String reasonCodeText;
    private final String recipientDoorNumber;
    private final String recipientName;

    public ViewDisplayDeliverySummaryReasonContract() {
        this(null, null, null, 7, null);
    }

    public ViewDisplayDeliverySummaryReasonContract(String str, String str2, String str3) {
        this.reasonCodeText = str;
        this.recipientName = str2;
        this.recipientDoorNumber = str3;
    }

    public /* synthetic */ ViewDisplayDeliverySummaryReasonContract(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ ViewDisplayDeliverySummaryReasonContract copy$default(ViewDisplayDeliverySummaryReasonContract viewDisplayDeliverySummaryReasonContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = viewDisplayDeliverySummaryReasonContract.reasonCodeText;
        }
        if ((i2 & 2) != 0) {
            str2 = viewDisplayDeliverySummaryReasonContract.recipientName;
        }
        if ((i2 & 4) != 0) {
            str3 = viewDisplayDeliverySummaryReasonContract.recipientDoorNumber;
        }
        return viewDisplayDeliverySummaryReasonContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getReasonCodeText() {
        return this.reasonCodeText;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getRecipientName() {
        return this.recipientName;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getRecipientDoorNumber() {
        return this.recipientDoorNumber;
    }

    public final ViewDisplayDeliverySummaryReasonContract copy(String reasonCodeText, String recipientName, String recipientDoorNumber) {
        return new ViewDisplayDeliverySummaryReasonContract(reasonCodeText, recipientName, recipientDoorNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewDisplayDeliverySummaryReasonContract)) {
            return false;
        }
        ViewDisplayDeliverySummaryReasonContract viewDisplayDeliverySummaryReasonContract = (ViewDisplayDeliverySummaryReasonContract) other;
        return Intrinsics.areEqual(this.reasonCodeText, viewDisplayDeliverySummaryReasonContract.reasonCodeText) && Intrinsics.areEqual(this.recipientName, viewDisplayDeliverySummaryReasonContract.recipientName) && Intrinsics.areEqual(this.recipientDoorNumber, viewDisplayDeliverySummaryReasonContract.recipientDoorNumber);
    }

    public final String getReasonCodeText$RabbitAndroidStandardDelivery_release() {
        return this.reasonCodeText;
    }

    public final String getRecipientDoorNumber$RabbitAndroidStandardDelivery_release() {
        return this.recipientDoorNumber;
    }

    public final String getRecipientName$RabbitAndroidStandardDelivery_release() {
        return this.recipientName;
    }

    public int hashCode() {
        String str = this.reasonCodeText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.recipientName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.recipientDoorNumber;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.reasonCodeText;
        String str2 = this.recipientName;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ViewDisplayDeliverySummaryReasonContract(reasonCodeText=", str, ", recipientName=", str2, ", recipientDoorNumber="), this.recipientDoorNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
