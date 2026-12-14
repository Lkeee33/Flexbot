package com.amazon.rabbit.activityhub.resources;

import com.amazon.rabbit.activityhub.faq.gateway.FAQItem;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: FAQService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0018\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/resources/FAQService;", "Lcom/amazon/rabbit/activityhub/resources/DataSetter;", "", "Lcom/amazon/rabbit/activityhub/faq/gateway/FAQItem;", "getAllFAQ", "getFeatureFAQ", "feature", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FAQService extends DataSetter<List<? extends FAQItem>> {
    List<FAQItem> getAllFAQ();

    List<FAQItem> getFeatureFAQ(String feature);
}
