package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.DiscountDetails;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.ProductDetails;
import com.eze.api.EzeAPIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryPhase2Contract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyMessageContent;", "", "metadata", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyMetadata;", EzeAPIConstants.KEY_PRODUCT_DETAILS, "", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ProductDetails;", "discountDetails", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/DiscountDetails;", "questionResponse", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/QuestionResponseSummary;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyMetadata;Ljava/util/List;Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/DiscountDetails;Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/QuestionResponseSummary;)V", "getMetadata", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyMetadata;", "getProductDetails", "()Ljava/util/List;", "getDiscountDetails", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/DiscountDetails;", "getQuestionResponse", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/QuestionResponseSummary;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeTransparencyMessageContent {
    private final DiscountDetails discountDetails;
    private final ExchangeTransparencyMetadata metadata;
    private final List<ProductDetails> productDetails;
    private final QuestionResponseSummary questionResponse;

    public ExchangeTransparencyMessageContent(ExchangeTransparencyMetadata metadata, List<ProductDetails> productDetails, DiscountDetails discountDetails, QuestionResponseSummary questionResponse) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        Intrinsics.checkNotNullParameter(discountDetails, "discountDetails");
        Intrinsics.checkNotNullParameter(questionResponse, "questionResponse");
        this.metadata = metadata;
        this.productDetails = productDetails;
        this.discountDetails = discountDetails;
        this.questionResponse = questionResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExchangeTransparencyMessageContent copy$default(ExchangeTransparencyMessageContent exchangeTransparencyMessageContent, ExchangeTransparencyMetadata exchangeTransparencyMetadata, List list, DiscountDetails discountDetails, QuestionResponseSummary questionResponseSummary, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            exchangeTransparencyMetadata = exchangeTransparencyMessageContent.metadata;
        }
        if ((i2 & 2) != 0) {
            list = exchangeTransparencyMessageContent.productDetails;
        }
        if ((i2 & 4) != 0) {
            discountDetails = exchangeTransparencyMessageContent.discountDetails;
        }
        if ((i2 & 8) != 0) {
            questionResponseSummary = exchangeTransparencyMessageContent.questionResponse;
        }
        return exchangeTransparencyMessageContent.copy(exchangeTransparencyMetadata, list, discountDetails, questionResponseSummary);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExchangeTransparencyMetadata getMetadata() {
        return this.metadata;
    }

    public final List<ProductDetails> component2() {
        return this.productDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DiscountDetails getDiscountDetails() {
        return this.discountDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final QuestionResponseSummary getQuestionResponse() {
        return this.questionResponse;
    }

    public final ExchangeTransparencyMessageContent copy(ExchangeTransparencyMetadata metadata, List<ProductDetails> productDetails, DiscountDetails discountDetails, QuestionResponseSummary questionResponse) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        Intrinsics.checkNotNullParameter(discountDetails, "discountDetails");
        Intrinsics.checkNotNullParameter(questionResponse, "questionResponse");
        return new ExchangeTransparencyMessageContent(metadata, productDetails, discountDetails, questionResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeTransparencyMessageContent)) {
            return false;
        }
        ExchangeTransparencyMessageContent exchangeTransparencyMessageContent = (ExchangeTransparencyMessageContent) other;
        return Intrinsics.areEqual(this.metadata, exchangeTransparencyMessageContent.metadata) && Intrinsics.areEqual(this.productDetails, exchangeTransparencyMessageContent.productDetails) && Intrinsics.areEqual(this.discountDetails, exchangeTransparencyMessageContent.discountDetails) && Intrinsics.areEqual(this.questionResponse, exchangeTransparencyMessageContent.questionResponse);
    }

    public final DiscountDetails getDiscountDetails() {
        return this.discountDetails;
    }

    public final ExchangeTransparencyMetadata getMetadata() {
        return this.metadata;
    }

    public final List<ProductDetails> getProductDetails() {
        return this.productDetails;
    }

    public final QuestionResponseSummary getQuestionResponse() {
        return this.questionResponse;
    }

    public int hashCode() {
        return this.questionResponse.hashCode() + ((this.discountDetails.hashCode() + B$$ExternalSyntheticOutline0.m(this.metadata.hashCode() * 31, 31, this.productDetails)) * 31);
    }

    public String toString() {
        return "ExchangeTransparencyMessageContent(metadata=" + this.metadata + ", productDetails=" + this.productDetails + ", discountDetails=" + this.discountDetails + ", questionResponse=" + this.questionResponse + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
