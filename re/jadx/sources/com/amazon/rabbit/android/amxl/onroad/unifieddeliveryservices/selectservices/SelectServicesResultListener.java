package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.selectservices;

import com.amazon.rabbit.android.data.unifieddeliveryservices.ServiceType;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectServicesResultListener.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/selectservices/SelectServicesResultListener;", "", "onServicesSelected", "", "packageIdToSelectedServices", "", "", "", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SelectServicesResultListener {
    void onServicesSelected(Map<String, ? extends List<? extends ServiceType>> packageIdToSelectedServices);
}
