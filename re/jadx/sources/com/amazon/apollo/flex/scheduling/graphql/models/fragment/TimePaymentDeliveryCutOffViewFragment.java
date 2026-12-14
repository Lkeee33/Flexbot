package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimePaymentDeliveryCutOffViewFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentDeliveryCutOffViewFragment;", "", "", "timeText", "paymentText", "deliveryCutOffText", "expirationTimeText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentDeliveryCutOffViewFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTimeText", "getPaymentText", "getDeliveryCutOffText", "getExpirationTimeText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TimePaymentDeliveryCutOffViewFragment {
    private final String deliveryCutOffText;
    private final String expirationTimeText;
    private final String paymentText;
    private final String timeText;

    public TimePaymentDeliveryCutOffViewFragment(String timeText, String paymentText, String deliveryCutOffText, String str) {
        Intrinsics.checkNotNullParameter(timeText, "timeText");
        Intrinsics.checkNotNullParameter(paymentText, "paymentText");
        Intrinsics.checkNotNullParameter(deliveryCutOffText, "deliveryCutOffText");
        this.timeText = timeText;
        this.paymentText = paymentText;
        this.deliveryCutOffText = deliveryCutOffText;
        this.expirationTimeText = str;
    }

    public static /* synthetic */ TimePaymentDeliveryCutOffViewFragment copy$default(TimePaymentDeliveryCutOffViewFragment timePaymentDeliveryCutOffViewFragment, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = timePaymentDeliveryCutOffViewFragment.timeText;
        }
        if ((i2 & 2) != 0) {
            str2 = timePaymentDeliveryCutOffViewFragment.paymentText;
        }
        if ((i2 & 4) != 0) {
            str3 = timePaymentDeliveryCutOffViewFragment.deliveryCutOffText;
        }
        if ((i2 & 8) != 0) {
            str4 = timePaymentDeliveryCutOffViewFragment.expirationTimeText;
        }
        return timePaymentDeliveryCutOffViewFragment.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimeText() {
        return this.timeText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaymentText() {
        return this.paymentText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeliveryCutOffText() {
        return this.deliveryCutOffText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExpirationTimeText() {
        return this.expirationTimeText;
    }

    public final TimePaymentDeliveryCutOffViewFragment copy(String timeText, String paymentText, String deliveryCutOffText, String expirationTimeText) {
        Intrinsics.checkNotNullParameter(timeText, "timeText");
        Intrinsics.checkNotNullParameter(paymentText, "paymentText");
        Intrinsics.checkNotNullParameter(deliveryCutOffText, "deliveryCutOffText");
        return new TimePaymentDeliveryCutOffViewFragment(timeText, paymentText, deliveryCutOffText, expirationTimeText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimePaymentDeliveryCutOffViewFragment)) {
            return false;
        }
        TimePaymentDeliveryCutOffViewFragment timePaymentDeliveryCutOffViewFragment = (TimePaymentDeliveryCutOffViewFragment) other;
        return Intrinsics.areEqual(this.timeText, timePaymentDeliveryCutOffViewFragment.timeText) && Intrinsics.areEqual(this.paymentText, timePaymentDeliveryCutOffViewFragment.paymentText) && Intrinsics.areEqual(this.deliveryCutOffText, timePaymentDeliveryCutOffViewFragment.deliveryCutOffText) && Intrinsics.areEqual(this.expirationTimeText, timePaymentDeliveryCutOffViewFragment.expirationTimeText);
    }

    public final String getDeliveryCutOffText() {
        return this.deliveryCutOffText;
    }

    public final String getExpirationTimeText() {
        return this.expirationTimeText;
    }

    public final String getPaymentText() {
        return this.paymentText;
    }

    public final String getTimeText() {
        return this.timeText;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.timeText.hashCode() * 31, 31, this.paymentText), 31, this.deliveryCutOffText);
        String str = this.expirationTimeText;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.timeText;
        String str2 = this.paymentText;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("TimePaymentDeliveryCutOffViewFragment(timeText=", str, ", paymentText=", str2, ", deliveryCutOffText="), this.deliveryCutOffText, ", expirationTimeText=", this.expirationTimeText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
