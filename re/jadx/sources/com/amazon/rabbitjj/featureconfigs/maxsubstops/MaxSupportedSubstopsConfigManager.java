package com.amazon.rabbitjj.featureconfigs.maxsubstops;

import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MaxSupportedSubstopsConfigManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH¦@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\rR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/maxsubstops/MaxSupportedSubstopsConfigManager;", "", "maxSupportedSubstops", "Lkotlinx/coroutines/flow/StateFlow;", "", "getMaxSupportedSubstops", "()Lkotlinx/coroutines/flow/StateFlow;", "setAttributesAndFetch", MessageBusConstant.ATTRIBUTES, "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MaxSupportedSubstopsConfigManager {
    StateFlow<Integer> getMaxSupportedSubstops();

    Object refresh(Continuation<? super Integer> continuation);

    Object setAttributesAndFetch(Map<String, ? extends Object> map, Continuation<? super Integer> continuation);
}
