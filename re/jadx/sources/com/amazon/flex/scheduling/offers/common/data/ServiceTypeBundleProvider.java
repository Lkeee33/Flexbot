package com.amazon.flex.scheduling.offers.common.data;

import com.amazon.flex.scheduling.data.offer.model.ServiceTypeName;
import com.amazon.flex.scheduling.offers.common.model.ServiceTypeBundle;
import kotlin.Metadata;

/* JADX INFO: compiled from: ServiceTypeBundleProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/ServiceTypeBundleProvider;", "", "provide", "Lcom/amazon/flex/scheduling/offers/common/model/ServiceTypeBundle;", "serviceTypeName", "Lcom/amazon/flex/scheduling/data/offer/model/ServiceTypeName;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ServiceTypeBundleProvider {
    ServiceTypeBundle provide(ServiceTypeName serviceTypeName);
}
