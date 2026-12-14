package com.amazon.rabbit.android.payments.presentation.row.paymentsummary.bric;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payments.presentation.row.paymentsummary.ShowPaymentSummaryFragmentKt;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowPaymentSummaryContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u007f\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/PaymentSummary;", "", "amountPrefix", "", "amount", "successfullyPaidTrListTitle", "successfullyPaidTrList", "", "pendingTrListTitle", ShowPaymentSummaryFragmentKt.UNPAID_TR_LIST, "callToAction", "buttonText", "stopId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAmountPrefix", "()Ljava/lang/String;", "getAmount", "getSuccessfullyPaidTrListTitle", "getSuccessfullyPaidTrList", "()Ljava/util/List;", "getPendingTrListTitle", "getPendingTrList", "getCallToAction", "getButtonText", "getStopId", "getTrIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaymentSummary {
    private final String amount;
    private final String amountPrefix;
    private final String buttonText;
    private final String callToAction;
    private final List<String> pendingTrList;
    private final String pendingTrListTitle;
    private final String stopId;
    private final List<String> successfullyPaidTrList;
    private final String successfullyPaidTrListTitle;
    private final List<String> trIds;

    public PaymentSummary(String amountPrefix, String amount, String successfullyPaidTrListTitle, List<String> successfullyPaidTrList, String pendingTrListTitle, List<String> pendingTrList, String callToAction, String buttonText, String stopId, List<String> trIds) {
        Intrinsics.checkNotNullParameter(amountPrefix, "amountPrefix");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(successfullyPaidTrListTitle, "successfullyPaidTrListTitle");
        Intrinsics.checkNotNullParameter(successfullyPaidTrList, "successfullyPaidTrList");
        Intrinsics.checkNotNullParameter(pendingTrListTitle, "pendingTrListTitle");
        Intrinsics.checkNotNullParameter(pendingTrList, "pendingTrList");
        Intrinsics.checkNotNullParameter(callToAction, "callToAction");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        this.amountPrefix = amountPrefix;
        this.amount = amount;
        this.successfullyPaidTrListTitle = successfullyPaidTrListTitle;
        this.successfullyPaidTrList = successfullyPaidTrList;
        this.pendingTrListTitle = pendingTrListTitle;
        this.pendingTrList = pendingTrList;
        this.callToAction = callToAction;
        this.buttonText = buttonText;
        this.stopId = stopId;
        this.trIds = trIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentSummary copy$default(PaymentSummary paymentSummary, String str, String str2, String str3, List list, String str4, List list2, String str5, String str6, String str7, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = paymentSummary.amountPrefix;
        }
        if ((i2 & 2) != 0) {
            str2 = paymentSummary.amount;
        }
        if ((i2 & 4) != 0) {
            str3 = paymentSummary.successfullyPaidTrListTitle;
        }
        if ((i2 & 8) != 0) {
            list = paymentSummary.successfullyPaidTrList;
        }
        if ((i2 & 16) != 0) {
            str4 = paymentSummary.pendingTrListTitle;
        }
        if ((i2 & 32) != 0) {
            list2 = paymentSummary.pendingTrList;
        }
        if ((i2 & 64) != 0) {
            str5 = paymentSummary.callToAction;
        }
        if ((i2 & 128) != 0) {
            str6 = paymentSummary.buttonText;
        }
        if ((i2 & 256) != 0) {
            str7 = paymentSummary.stopId;
        }
        if ((i2 & 512) != 0) {
            list3 = paymentSummary.trIds;
        }
        String str8 = str7;
        List list4 = list3;
        String str9 = str5;
        String str10 = str6;
        String str11 = str4;
        List list5 = list2;
        return paymentSummary.copy(str, str2, str3, list, str11, list5, str9, str10, str8, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAmountPrefix() {
        return this.amountPrefix;
    }

    public final List<String> component10() {
        return this.trIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSuccessfullyPaidTrListTitle() {
        return this.successfullyPaidTrListTitle;
    }

    public final List<String> component4() {
        return this.successfullyPaidTrList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPendingTrListTitle() {
        return this.pendingTrListTitle;
    }

    public final List<String> component6() {
        return this.pendingTrList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCallToAction() {
        return this.callToAction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final PaymentSummary copy(String amountPrefix, String amount, String successfullyPaidTrListTitle, List<String> successfullyPaidTrList, String pendingTrListTitle, List<String> pendingTrList, String callToAction, String buttonText, String stopId, List<String> trIds) {
        Intrinsics.checkNotNullParameter(amountPrefix, "amountPrefix");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(successfullyPaidTrListTitle, "successfullyPaidTrListTitle");
        Intrinsics.checkNotNullParameter(successfullyPaidTrList, "successfullyPaidTrList");
        Intrinsics.checkNotNullParameter(pendingTrListTitle, "pendingTrListTitle");
        Intrinsics.checkNotNullParameter(pendingTrList, "pendingTrList");
        Intrinsics.checkNotNullParameter(callToAction, "callToAction");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        return new PaymentSummary(amountPrefix, amount, successfullyPaidTrListTitle, successfullyPaidTrList, pendingTrListTitle, pendingTrList, callToAction, buttonText, stopId, trIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSummary)) {
            return false;
        }
        PaymentSummary paymentSummary = (PaymentSummary) other;
        return Intrinsics.areEqual(this.amountPrefix, paymentSummary.amountPrefix) && Intrinsics.areEqual(this.amount, paymentSummary.amount) && Intrinsics.areEqual(this.successfullyPaidTrListTitle, paymentSummary.successfullyPaidTrListTitle) && Intrinsics.areEqual(this.successfullyPaidTrList, paymentSummary.successfullyPaidTrList) && Intrinsics.areEqual(this.pendingTrListTitle, paymentSummary.pendingTrListTitle) && Intrinsics.areEqual(this.pendingTrList, paymentSummary.pendingTrList) && Intrinsics.areEqual(this.callToAction, paymentSummary.callToAction) && Intrinsics.areEqual(this.buttonText, paymentSummary.buttonText) && Intrinsics.areEqual(this.stopId, paymentSummary.stopId) && Intrinsics.areEqual(this.trIds, paymentSummary.trIds);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAmountPrefix() {
        return this.amountPrefix;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getCallToAction() {
        return this.callToAction;
    }

    public final List<String> getPendingTrList() {
        return this.pendingTrList;
    }

    public final String getPendingTrListTitle() {
        return this.pendingTrListTitle;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getSuccessfullyPaidTrList() {
        return this.successfullyPaidTrList;
    }

    public final String getSuccessfullyPaidTrListTitle() {
        return this.successfullyPaidTrListTitle;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public int hashCode() {
        return this.trIds.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.amountPrefix.hashCode() * 31, 31, this.amount), 31, this.successfullyPaidTrListTitle), 31, this.successfullyPaidTrList), 31, this.pendingTrListTitle), 31, this.pendingTrList), 31, this.callToAction), 31, this.buttonText), 31, this.stopId);
    }

    public String toString() {
        String str = this.amountPrefix;
        String str2 = this.amount;
        String str3 = this.successfullyPaidTrListTitle;
        List<String> list = this.successfullyPaidTrList;
        String str4 = this.pendingTrListTitle;
        List<String> list2 = this.pendingTrList;
        String str5 = this.callToAction;
        String str6 = this.buttonText;
        String str7 = this.stopId;
        List<String> list3 = this.trIds;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PaymentSummary(amountPrefix=", str, ", amount=", str2, ", successfullyPaidTrListTitle=");
        D$$ExternalSyntheticOutline1.m(str3, ", successfullyPaidTrList=", ", pendingTrListTitle=", sbM, list);
        D$$ExternalSyntheticOutline1.m(str4, ", pendingTrList=", ", callToAction=", sbM, list2);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", buttonText=", str6, ", stopId=");
        return Z$$ExternalSyntheticOutline0.m(str7, ", trIds=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, list3);
    }
}
