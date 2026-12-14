package com.amazon.rabbit.activityhub.metric;

import com.amazon.rabbit.activityhub.faq.bric.FAQContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: FaqMetrics.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"faqTypeMetrics", "", "Lcom/amazon/rabbit/activityhub/faq/bric/FAQContract;", "getFaqTypeMetrics", "(Lcom/amazon/rabbit/activityhub/faq/bric/FAQContract;)Ljava/lang/String;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FaqMetricsKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    public static final String getFaqTypeMetrics(FAQContract fAQContract) {
        FaqCategory faqCategory;
        String faqType = fAQContract.getFaqType();
        int iHashCode = faqType.hashCode();
        if (iHashCode != 915617121) {
            if (iHashCode != 965674633) {
                if (iHashCode == 2109732193 && faqType.equals("achievementsFAQs")) {
                    faqCategory = FaqCategory.ACHIEVEMENTS;
                } else {
                    faqCategory = FaqCategory.UNKNOWN;
                }
            } else if (faqType.equals("standingFAQs")) {
                faqCategory = FaqCategory.STANDINGS;
            } else {
                faqCategory = FaqCategory.UNKNOWN;
            }
        } else if (faqType.equals("rewardsFAQs")) {
            faqCategory = FaqCategory.REWARDS;
        } else {
            faqCategory = FaqCategory.UNKNOWN;
        }
        return faqCategory.name();
    }
}
