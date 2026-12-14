package com.amazon.rabbitjj.featureconfigs.deviceeligibility;

import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeviceEligibilityConfigManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H¦@¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\u000b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\t¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/deviceeligibility/DeviceEligibilityConfigManager;", "", "setAttributesAndFetch", "", MessageBusConstant.ATTRIBUTES, "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshIfStale", AttestationMetricValue.FLOW_RESET, "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceEligibilityConfigManager {
    Object refresh(Continuation<? super Unit> continuation);

    Object refreshIfStale(Continuation<? super Unit> continuation);

    Object reset(Continuation<? super Unit> continuation);

    Object setAttributesAndFetch(Map<String, ? extends Object> map, Continuation<? super Unit> continuation);
}
