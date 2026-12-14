package com.amazon.rabbit.activityhub.faq.adapter;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.faq.gateway.FAQItemDefinition;
import com.amazon.rabbit.activityhub.faq.gateway.FAQMetadataType;
import com.amazon.rabbit.activityhub.faq.gateway.FAQType;
import com.amazon.rabbit.activityhub.faq.gateway.HyperlinkDefinition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FAQListAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/faq/adapter/FAQGroup;", "", "faqItem", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQItemDefinition;", "<init>", "(Lcom/amazon/rabbit/activityhub/faq/gateway/FAQItemDefinition;)V", "getFaqItem", "()Lcom/amazon/rabbit/activityhub/faq/gateway/FAQItemDefinition;", "getQuestion", "", "getAnswer", "getType", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQType;", "getTypeMetadata", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQMetadataType;", "getHyperLinkDefinition", "Lcom/amazon/rabbit/activityhub/faq/gateway/HyperlinkDefinition;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FAQGroup {
    public static final int $stable = 8;
    private final FAQItemDefinition faqItem;

    public FAQGroup(FAQItemDefinition faqItem) {
        Intrinsics.checkNotNullParameter(faqItem, "faqItem");
        this.faqItem = faqItem;
    }

    public final String getAnswer() {
        return this.faqItem.getFaqAnswer();
    }

    public final FAQItemDefinition getFaqItem() {
        return this.faqItem;
    }

    public final HyperlinkDefinition getHyperLinkDefinition() {
        return this.faqItem.getHyperlinkDefinition();
    }

    public final String getQuestion() {
        return this.faqItem.getFaqQuestion();
    }

    public final FAQType getType() {
        return this.faqItem.getFaqType();
    }

    public final FAQMetadataType getTypeMetadata() {
        return this.faqItem.getFaqTypeMetadata();
    }
}
