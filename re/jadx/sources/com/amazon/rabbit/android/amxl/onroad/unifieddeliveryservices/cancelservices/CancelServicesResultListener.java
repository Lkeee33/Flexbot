package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.cancelservices;

import com.amazon.rabbit.android.data.unifieddeliveryservices.ServiceType;
import com.amazon.rabbit.android.data.unifieddeliveryservices.ServicesCanceledReason;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CancelServicesInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/cancelservices/CancelServicesResultListener;", "", "onCancelServicesSelected", "", "selectedReasonCode", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServicesCanceledReason;", "packageIdToSelectedServices", "", "", "", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CancelServicesResultListener {
    void onCancelServicesSelected(ServicesCanceledReason selectedReasonCode, Map<String, ? extends List<? extends ServiceType>> packageIdToSelectedServices);
}
