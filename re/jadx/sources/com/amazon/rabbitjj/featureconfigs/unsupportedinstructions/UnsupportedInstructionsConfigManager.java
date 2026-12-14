package com.amazon.rabbitjj.featureconfigs.unsupportedinstructions;

import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: UnsupportedInstructionsConfigManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\nH¦@¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u0010\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\rR\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/unsupportedinstructions/UnsupportedInstructionsConfigManager;", "", "unsupportedInstructions", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "getUnsupportedInstructions", "()Lkotlinx/coroutines/flow/StateFlow;", "setAttributesAndFetch", MessageBusConstant.ATTRIBUTES, "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshIfStale", "", AttestationMetricValue.FLOW_RESET, "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnsupportedInstructionsConfigManager {
    StateFlow<List<String>> getUnsupportedInstructions();

    Object refresh(Continuation<? super List<String>> continuation);

    Object refreshIfStale(Continuation<? super Unit> continuation);

    Object reset(Continuation<? super Unit> continuation);

    Object setAttributesAndFetch(Map<String, ? extends Object> map, Continuation<? super List<String>> continuation);
}
