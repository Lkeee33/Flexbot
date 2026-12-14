package com.amazon.rabbit.android.delivery.selectdeliveryreason;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectDeliveryReasonContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryReasonModalContract;", "", "title", "", ExtendedNewsfeedRow.BODY, "primaryButtonText", "secondaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "getBody$RabbitAndroidStandardDelivery_release", "getPrimaryButtonText$RabbitAndroidStandardDelivery_release", "getSecondaryButtonText$RabbitAndroidStandardDelivery_release", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "component3", "component3$RabbitAndroidStandardDelivery_release", "component4", "component4$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectDeliveryReasonModalContract {
    private final String body;
    private final String primaryButtonText;
    private final String secondaryButtonText;
    private final String title;

    public SelectDeliveryReasonModalContract(String title, String body, String primaryButtonText, String secondaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(secondaryButtonText, "secondaryButtonText");
        this.title = title;
        this.body = body;
        this.primaryButtonText = primaryButtonText;
        this.secondaryButtonText = secondaryButtonText;
    }

    public static /* synthetic */ SelectDeliveryReasonModalContract copy$default(SelectDeliveryReasonModalContract selectDeliveryReasonModalContract, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectDeliveryReasonModalContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = selectDeliveryReasonModalContract.body;
        }
        if ((i2 & 4) != 0) {
            str3 = selectDeliveryReasonModalContract.primaryButtonText;
        }
        if ((i2 & 8) != 0) {
            str4 = selectDeliveryReasonModalContract.secondaryButtonText;
        }
        return selectDeliveryReasonModalContract.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final SelectDeliveryReasonModalContract copy(String title, String body, String primaryButtonText, String secondaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(secondaryButtonText, "secondaryButtonText");
        return new SelectDeliveryReasonModalContract(title, body, primaryButtonText, secondaryButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectDeliveryReasonModalContract)) {
            return false;
        }
        SelectDeliveryReasonModalContract selectDeliveryReasonModalContract = (SelectDeliveryReasonModalContract) other;
        return Intrinsics.areEqual(this.title, selectDeliveryReasonModalContract.title) && Intrinsics.areEqual(this.body, selectDeliveryReasonModalContract.body) && Intrinsics.areEqual(this.primaryButtonText, selectDeliveryReasonModalContract.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, selectDeliveryReasonModalContract.secondaryButtonText);
    }

    public final String getBody$RabbitAndroidStandardDelivery_release() {
        return this.body;
    }

    public final String getPrimaryButtonText$RabbitAndroidStandardDelivery_release() {
        return this.primaryButtonText;
    }

    public final String getSecondaryButtonText$RabbitAndroidStandardDelivery_release() {
        return this.secondaryButtonText;
    }

    public final String getTitle$RabbitAndroidStandardDelivery_release() {
        return this.title;
    }

    public int hashCode() {
        return this.secondaryButtonText.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.body), 31, this.primaryButtonText);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.body;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SelectDeliveryReasonModalContract(title=", str, ", body=", str2, ", primaryButtonText="), this.primaryButtonText, ", secondaryButtonText=", this.secondaryButtonText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
