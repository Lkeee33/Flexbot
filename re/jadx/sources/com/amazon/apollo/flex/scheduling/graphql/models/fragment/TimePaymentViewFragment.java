package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimePaymentViewFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJF\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentViewFragment;", "", "", "timeText", "durationText", "expirationTimeText", "paymentText", "tipsText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/TimePaymentViewFragment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTimeText", "getDurationText", "getExpirationTimeText", "getPaymentText", "getTipsText", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TimePaymentViewFragment {
    private final String durationText;
    private final String expirationTimeText;
    private final String paymentText;
    private final String timeText;
    private final String tipsText;

    public TimePaymentViewFragment(String timeText, String durationText, String str, String paymentText, String str2) {
        Intrinsics.checkNotNullParameter(timeText, "timeText");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(paymentText, "paymentText");
        this.timeText = timeText;
        this.durationText = durationText;
        this.expirationTimeText = str;
        this.paymentText = paymentText;
        this.tipsText = str2;
    }

    public static /* synthetic */ TimePaymentViewFragment copy$default(TimePaymentViewFragment timePaymentViewFragment, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = timePaymentViewFragment.timeText;
        }
        if ((i2 & 2) != 0) {
            str2 = timePaymentViewFragment.durationText;
        }
        if ((i2 & 4) != 0) {
            str3 = timePaymentViewFragment.expirationTimeText;
        }
        if ((i2 & 8) != 0) {
            str4 = timePaymentViewFragment.paymentText;
        }
        if ((i2 & 16) != 0) {
            str5 = timePaymentViewFragment.tipsText;
        }
        String str6 = str5;
        String str7 = str3;
        return timePaymentViewFragment.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimeText() {
        return this.timeText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDurationText() {
        return this.durationText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpirationTimeText() {
        return this.expirationTimeText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentText() {
        return this.paymentText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTipsText() {
        return this.tipsText;
    }

    public final TimePaymentViewFragment copy(String timeText, String durationText, String expirationTimeText, String paymentText, String tipsText) {
        Intrinsics.checkNotNullParameter(timeText, "timeText");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(paymentText, "paymentText");
        return new TimePaymentViewFragment(timeText, durationText, expirationTimeText, paymentText, tipsText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimePaymentViewFragment)) {
            return false;
        }
        TimePaymentViewFragment timePaymentViewFragment = (TimePaymentViewFragment) other;
        return Intrinsics.areEqual(this.timeText, timePaymentViewFragment.timeText) && Intrinsics.areEqual(this.durationText, timePaymentViewFragment.durationText) && Intrinsics.areEqual(this.expirationTimeText, timePaymentViewFragment.expirationTimeText) && Intrinsics.areEqual(this.paymentText, timePaymentViewFragment.paymentText) && Intrinsics.areEqual(this.tipsText, timePaymentViewFragment.tipsText);
    }

    public final String getDurationText() {
        return this.durationText;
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

    public final String getTipsText() {
        return this.tipsText;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.timeText.hashCode() * 31, 31, this.durationText);
        String str = this.expirationTimeText;
        int iM2 = c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.paymentText);
        String str2 = this.tipsText;
        return iM2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.timeText;
        String str2 = this.durationText;
        String str3 = this.expirationTimeText;
        String str4 = this.paymentText;
        String str5 = this.tipsText;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TimePaymentViewFragment(timeText=", str, ", durationText=", str2, ", expirationTimeText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", paymentText=", str4, ", tipsText=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
