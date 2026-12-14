package com.amazon.rabbit.activityhub.faq.gateway;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FAQDefinitionsGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/activityhub/faq/gateway/FAQItemDefinition;", "", "faqQuestion", "", "faqType", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQType;", "faqAnswer", "faqTypeMetadata", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQMetadataType;", "hyperlinkDefinition", "Lcom/amazon/rabbit/activityhub/faq/gateway/HyperlinkDefinition;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/activityhub/faq/gateway/FAQType;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/faq/gateway/FAQMetadataType;Lcom/amazon/rabbit/activityhub/faq/gateway/HyperlinkDefinition;)V", "getFaqQuestion", "()Ljava/lang/String;", "getFaqType", "()Lcom/amazon/rabbit/activityhub/faq/gateway/FAQType;", "getFaqAnswer", "getFaqTypeMetadata", "()Lcom/amazon/rabbit/activityhub/faq/gateway/FAQMetadataType;", "getHyperlinkDefinition", "()Lcom/amazon/rabbit/activityhub/faq/gateway/HyperlinkDefinition;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FAQItemDefinition {
    public static final int $stable = 8;
    private final String faqAnswer;
    private final String faqQuestion;
    private final FAQType faqType;
    private final FAQMetadataType faqTypeMetadata;
    private final HyperlinkDefinition hyperlinkDefinition;

    public FAQItemDefinition(String faqQuestion, FAQType faqType, String faqAnswer, FAQMetadataType fAQMetadataType, HyperlinkDefinition hyperlinkDefinition) {
        Intrinsics.checkNotNullParameter(faqQuestion, "faqQuestion");
        Intrinsics.checkNotNullParameter(faqType, "faqType");
        Intrinsics.checkNotNullParameter(faqAnswer, "faqAnswer");
        this.faqQuestion = faqQuestion;
        this.faqType = faqType;
        this.faqAnswer = faqAnswer;
        this.faqTypeMetadata = fAQMetadataType;
        this.hyperlinkDefinition = hyperlinkDefinition;
    }

    public /* synthetic */ FAQItemDefinition(String str, FAQType fAQType, String str2, FAQMetadataType fAQMetadataType, HyperlinkDefinition hyperlinkDefinition, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, fAQType, str2, fAQMetadataType, (i2 & 16) != 0 ? null : hyperlinkDefinition);
    }

    public static /* synthetic */ FAQItemDefinition copy$default(FAQItemDefinition fAQItemDefinition, String str, FAQType fAQType, String str2, FAQMetadataType fAQMetadataType, HyperlinkDefinition hyperlinkDefinition, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fAQItemDefinition.faqQuestion;
        }
        if ((i2 & 2) != 0) {
            fAQType = fAQItemDefinition.faqType;
        }
        if ((i2 & 4) != 0) {
            str2 = fAQItemDefinition.faqAnswer;
        }
        if ((i2 & 8) != 0) {
            fAQMetadataType = fAQItemDefinition.faqTypeMetadata;
        }
        if ((i2 & 16) != 0) {
            hyperlinkDefinition = fAQItemDefinition.hyperlinkDefinition;
        }
        HyperlinkDefinition hyperlinkDefinition2 = hyperlinkDefinition;
        String str3 = str2;
        return fAQItemDefinition.copy(str, fAQType, str3, fAQMetadataType, hyperlinkDefinition2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFaqQuestion() {
        return this.faqQuestion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FAQType getFaqType() {
        return this.faqType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFaqAnswer() {
        return this.faqAnswer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FAQMetadataType getFaqTypeMetadata() {
        return this.faqTypeMetadata;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final HyperlinkDefinition getHyperlinkDefinition() {
        return this.hyperlinkDefinition;
    }

    public final FAQItemDefinition copy(String faqQuestion, FAQType faqType, String faqAnswer, FAQMetadataType faqTypeMetadata, HyperlinkDefinition hyperlinkDefinition) {
        Intrinsics.checkNotNullParameter(faqQuestion, "faqQuestion");
        Intrinsics.checkNotNullParameter(faqType, "faqType");
        Intrinsics.checkNotNullParameter(faqAnswer, "faqAnswer");
        return new FAQItemDefinition(faqQuestion, faqType, faqAnswer, faqTypeMetadata, hyperlinkDefinition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FAQItemDefinition)) {
            return false;
        }
        FAQItemDefinition fAQItemDefinition = (FAQItemDefinition) other;
        return Intrinsics.areEqual(this.faqQuestion, fAQItemDefinition.faqQuestion) && this.faqType == fAQItemDefinition.faqType && Intrinsics.areEqual(this.faqAnswer, fAQItemDefinition.faqAnswer) && this.faqTypeMetadata == fAQItemDefinition.faqTypeMetadata && Intrinsics.areEqual(this.hyperlinkDefinition, fAQItemDefinition.hyperlinkDefinition);
    }

    public final String getFaqAnswer() {
        return this.faqAnswer;
    }

    public final String getFaqQuestion() {
        return this.faqQuestion;
    }

    public final FAQType getFaqType() {
        return this.faqType;
    }

    public final FAQMetadataType getFaqTypeMetadata() {
        return this.faqTypeMetadata;
    }

    public final HyperlinkDefinition getHyperlinkDefinition() {
        return this.hyperlinkDefinition;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.faqType.hashCode() + (this.faqQuestion.hashCode() * 31)) * 31, 31, this.faqAnswer);
        FAQMetadataType fAQMetadataType = this.faqTypeMetadata;
        int iHashCode = (iM + (fAQMetadataType == null ? 0 : fAQMetadataType.hashCode())) * 31;
        HyperlinkDefinition hyperlinkDefinition = this.hyperlinkDefinition;
        return iHashCode + (hyperlinkDefinition != null ? hyperlinkDefinition.hashCode() : 0);
    }

    public String toString() {
        return "FAQItemDefinition(faqQuestion=" + this.faqQuestion + ", faqType=" + this.faqType + ", faqAnswer=" + this.faqAnswer + ", faqTypeMetadata=" + this.faqTypeMetadata + ", hyperlinkDefinition=" + this.hyperlinkDefinition + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
