package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2;

import a.c$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.AssessmentSummary;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.DiscountDetails;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.NonOptionBasedConsolidatedAssessmentStatus;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.ProductDetails;
import com.eze.api.EzeAPIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryPhase2Contract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003JU\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\u000eHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00061"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeSummaryPhase2Report;", "", EzeAPIConstants.KEY_PRODUCT_DETAILS, "", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ProductDetails;", "discountDetails", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/DiscountDetails;", "optionBasedAssessmentSummary", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/AssessmentSummary;", "nonOptionBasedAssessmentSummary", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/NonOptionBasedConsolidatedAssessmentStatus;", "qrCodeBitmap", "Landroid/graphics/Bitmap;", "qrUrl", "", "notificationPayload", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyNotificationPayload;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/DiscountDetails;Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/AssessmentSummary;Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/NonOptionBasedConsolidatedAssessmentStatus;Landroid/graphics/Bitmap;Ljava/lang/String;Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyNotificationPayload;)V", "getProductDetails", "()Ljava/util/List;", "getDiscountDetails", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/DiscountDetails;", "getOptionBasedAssessmentSummary", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/AssessmentSummary;", "getNonOptionBasedAssessmentSummary", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/NonOptionBasedConsolidatedAssessmentStatus;", "setNonOptionBasedAssessmentSummary", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/NonOptionBasedConsolidatedAssessmentStatus;)V", "getQrCodeBitmap", "()Landroid/graphics/Bitmap;", "getQrUrl", "()Ljava/lang/String;", "getNotificationPayload", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyNotificationPayload;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeSummaryPhase2Report {
    private final DiscountDetails discountDetails;
    private NonOptionBasedConsolidatedAssessmentStatus nonOptionBasedAssessmentSummary;
    private final ExchangeTransparencyNotificationPayload notificationPayload;
    private final AssessmentSummary optionBasedAssessmentSummary;
    private final List<ProductDetails> productDetails;
    private final Bitmap qrCodeBitmap;
    private final String qrUrl;

    public ExchangeSummaryPhase2Report(List<ProductDetails> productDetails, DiscountDetails discountDetails, AssessmentSummary optionBasedAssessmentSummary, NonOptionBasedConsolidatedAssessmentStatus nonOptionBasedAssessmentSummary, Bitmap qrCodeBitmap, String qrUrl, ExchangeTransparencyNotificationPayload notificationPayload) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        Intrinsics.checkNotNullParameter(discountDetails, "discountDetails");
        Intrinsics.checkNotNullParameter(optionBasedAssessmentSummary, "optionBasedAssessmentSummary");
        Intrinsics.checkNotNullParameter(nonOptionBasedAssessmentSummary, "nonOptionBasedAssessmentSummary");
        Intrinsics.checkNotNullParameter(qrCodeBitmap, "qrCodeBitmap");
        Intrinsics.checkNotNullParameter(qrUrl, "qrUrl");
        Intrinsics.checkNotNullParameter(notificationPayload, "notificationPayload");
        this.productDetails = productDetails;
        this.discountDetails = discountDetails;
        this.optionBasedAssessmentSummary = optionBasedAssessmentSummary;
        this.nonOptionBasedAssessmentSummary = nonOptionBasedAssessmentSummary;
        this.qrCodeBitmap = qrCodeBitmap;
        this.qrUrl = qrUrl;
        this.notificationPayload = notificationPayload;
    }

    public /* synthetic */ ExchangeSummaryPhase2Report(List list, DiscountDetails discountDetails, AssessmentSummary assessmentSummary, NonOptionBasedConsolidatedAssessmentStatus nonOptionBasedConsolidatedAssessmentStatus, Bitmap bitmap, String str, ExchangeTransparencyNotificationPayload exchangeTransparencyNotificationPayload, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, discountDetails, assessmentSummary, (i2 & 8) != 0 ? NonOptionBasedConsolidatedAssessmentStatus.NONE : nonOptionBasedConsolidatedAssessmentStatus, bitmap, str, exchangeTransparencyNotificationPayload);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExchangeSummaryPhase2Report copy$default(ExchangeSummaryPhase2Report exchangeSummaryPhase2Report, List list, DiscountDetails discountDetails, AssessmentSummary assessmentSummary, NonOptionBasedConsolidatedAssessmentStatus nonOptionBasedConsolidatedAssessmentStatus, Bitmap bitmap, String str, ExchangeTransparencyNotificationPayload exchangeTransparencyNotificationPayload, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = exchangeSummaryPhase2Report.productDetails;
        }
        if ((i2 & 2) != 0) {
            discountDetails = exchangeSummaryPhase2Report.discountDetails;
        }
        if ((i2 & 4) != 0) {
            assessmentSummary = exchangeSummaryPhase2Report.optionBasedAssessmentSummary;
        }
        if ((i2 & 8) != 0) {
            nonOptionBasedConsolidatedAssessmentStatus = exchangeSummaryPhase2Report.nonOptionBasedAssessmentSummary;
        }
        if ((i2 & 16) != 0) {
            bitmap = exchangeSummaryPhase2Report.qrCodeBitmap;
        }
        if ((i2 & 32) != 0) {
            str = exchangeSummaryPhase2Report.qrUrl;
        }
        if ((i2 & 64) != 0) {
            exchangeTransparencyNotificationPayload = exchangeSummaryPhase2Report.notificationPayload;
        }
        String str2 = str;
        ExchangeTransparencyNotificationPayload exchangeTransparencyNotificationPayload2 = exchangeTransparencyNotificationPayload;
        Bitmap bitmap2 = bitmap;
        AssessmentSummary assessmentSummary2 = assessmentSummary;
        return exchangeSummaryPhase2Report.copy(list, discountDetails, assessmentSummary2, nonOptionBasedConsolidatedAssessmentStatus, bitmap2, str2, exchangeTransparencyNotificationPayload2);
    }

    public final List<ProductDetails> component1() {
        return this.productDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DiscountDetails getDiscountDetails() {
        return this.discountDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AssessmentSummary getOptionBasedAssessmentSummary() {
        return this.optionBasedAssessmentSummary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NonOptionBasedConsolidatedAssessmentStatus getNonOptionBasedAssessmentSummary() {
        return this.nonOptionBasedAssessmentSummary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Bitmap getQrCodeBitmap() {
        return this.qrCodeBitmap;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQrUrl() {
        return this.qrUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ExchangeTransparencyNotificationPayload getNotificationPayload() {
        return this.notificationPayload;
    }

    public final ExchangeSummaryPhase2Report copy(List<ProductDetails> productDetails, DiscountDetails discountDetails, AssessmentSummary optionBasedAssessmentSummary, NonOptionBasedConsolidatedAssessmentStatus nonOptionBasedAssessmentSummary, Bitmap qrCodeBitmap, String qrUrl, ExchangeTransparencyNotificationPayload notificationPayload) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        Intrinsics.checkNotNullParameter(discountDetails, "discountDetails");
        Intrinsics.checkNotNullParameter(optionBasedAssessmentSummary, "optionBasedAssessmentSummary");
        Intrinsics.checkNotNullParameter(nonOptionBasedAssessmentSummary, "nonOptionBasedAssessmentSummary");
        Intrinsics.checkNotNullParameter(qrCodeBitmap, "qrCodeBitmap");
        Intrinsics.checkNotNullParameter(qrUrl, "qrUrl");
        Intrinsics.checkNotNullParameter(notificationPayload, "notificationPayload");
        return new ExchangeSummaryPhase2Report(productDetails, discountDetails, optionBasedAssessmentSummary, nonOptionBasedAssessmentSummary, qrCodeBitmap, qrUrl, notificationPayload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeSummaryPhase2Report)) {
            return false;
        }
        ExchangeSummaryPhase2Report exchangeSummaryPhase2Report = (ExchangeSummaryPhase2Report) other;
        return Intrinsics.areEqual(this.productDetails, exchangeSummaryPhase2Report.productDetails) && Intrinsics.areEqual(this.discountDetails, exchangeSummaryPhase2Report.discountDetails) && Intrinsics.areEqual(this.optionBasedAssessmentSummary, exchangeSummaryPhase2Report.optionBasedAssessmentSummary) && this.nonOptionBasedAssessmentSummary == exchangeSummaryPhase2Report.nonOptionBasedAssessmentSummary && Intrinsics.areEqual(this.qrCodeBitmap, exchangeSummaryPhase2Report.qrCodeBitmap) && Intrinsics.areEqual(this.qrUrl, exchangeSummaryPhase2Report.qrUrl) && Intrinsics.areEqual(this.notificationPayload, exchangeSummaryPhase2Report.notificationPayload);
    }

    public final DiscountDetails getDiscountDetails() {
        return this.discountDetails;
    }

    public final NonOptionBasedConsolidatedAssessmentStatus getNonOptionBasedAssessmentSummary() {
        return this.nonOptionBasedAssessmentSummary;
    }

    public final ExchangeTransparencyNotificationPayload getNotificationPayload() {
        return this.notificationPayload;
    }

    public final AssessmentSummary getOptionBasedAssessmentSummary() {
        return this.optionBasedAssessmentSummary;
    }

    public final List<ProductDetails> getProductDetails() {
        return this.productDetails;
    }

    public final Bitmap getQrCodeBitmap() {
        return this.qrCodeBitmap;
    }

    public final String getQrUrl() {
        return this.qrUrl;
    }

    public int hashCode() {
        return this.notificationPayload.hashCode() + c$$ExternalSyntheticOutline0.m((this.qrCodeBitmap.hashCode() + ((this.nonOptionBasedAssessmentSummary.hashCode() + ((this.optionBasedAssessmentSummary.hashCode() + ((this.discountDetails.hashCode() + (this.productDetails.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31, this.qrUrl);
    }

    public final void setNonOptionBasedAssessmentSummary(NonOptionBasedConsolidatedAssessmentStatus nonOptionBasedConsolidatedAssessmentStatus) {
        Intrinsics.checkNotNullParameter(nonOptionBasedConsolidatedAssessmentStatus, "<set-?>");
        this.nonOptionBasedAssessmentSummary = nonOptionBasedConsolidatedAssessmentStatus;
    }

    public String toString() {
        return "ExchangeSummaryPhase2Report(productDetails=" + this.productDetails + ", discountDetails=" + this.discountDetails + ", optionBasedAssessmentSummary=" + this.optionBasedAssessmentSummary + ", nonOptionBasedAssessmentSummary=" + this.nonOptionBasedAssessmentSummary + ", qrCodeBitmap=" + this.qrCodeBitmap + ", qrUrl=" + this.qrUrl + ", notificationPayload=" + this.notificationPayload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
