package com.amazon.rabbit.returns.business.metrics;

import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: HomeScreenCardMetricsPersistence.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\b\u001a\u00020\u0006H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/metrics/HomeScreenCardMetricsPersistence;", "", "getEmittedHomeScreenCardTRIds", "", "", "setEmittedHomeScreenCardTRIds", "", "ids", "clear", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HomeScreenCardMetricsPersistence {
    void clear();

    Set<String> getEmittedHomeScreenCardTRIds();

    void setEmittedHomeScreenCardTRIds(Set<String> ids);
}
