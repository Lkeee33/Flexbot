package com.amazon.rabbit.returns.business.dialog.ftux;

import com.amazon.rabbit.android.presentation.dialog.FirstTimeExperience;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReturnsFtuxController.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/dialog/ftux/ReturnsFtuxController;", "", "getFTUXDialog", "Lcom/amazon/rabbit/android/presentation/dialog/FirstTimeExperience;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "returnablesListItem", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReturnsFtuxController {
    FirstTimeExperience getFTUXDialog(ReturnsVersion returnsVersion, List<ReturnablesListItem> returnablesListItem);
}
