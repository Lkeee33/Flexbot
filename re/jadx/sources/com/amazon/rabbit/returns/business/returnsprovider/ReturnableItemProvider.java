package com.amazon.rabbit.returns.business.returnsprovider;

import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.statemachine.ReturnsStateMachineLaunchSource;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReturnableItemProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnableItemProvider;", "", "getReturnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "launchSource", "Lcom/amazon/rabbit/returns/framework/statemachine/ReturnsStateMachineLaunchSource;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReturnableItemProvider {
    List<ReturnablesListItem> getReturnableItems(ReturnsStateMachineLaunchSource launchSource, ReturnsVersion returnsVersion);
}
