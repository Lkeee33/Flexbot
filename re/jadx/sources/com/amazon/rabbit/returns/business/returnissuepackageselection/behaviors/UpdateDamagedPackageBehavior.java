package com.amazon.rabbit.returns.business.returnissuepackageselection.behaviors;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.returns.business.returnissuepackageselection.ReturnIssuePackageSelectionContract;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: UpdateDamagedPackageBehavior.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissuepackageselection/behaviors/UpdateDamagedPackageBehavior;", "", "updatePackages", "", "contract", "Lcom/amazon/rabbit/returns/business/returnissuepackageselection/ReturnIssuePackageSelectionContract;", "packagesToUpdate", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/returns/business/returnissuepackageselection/behaviors/UpdateDamagedPackageBehaviorCallback;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UpdateDamagedPackageBehavior {
    void updatePackages(ReturnIssuePackageSelectionContract contract, Set<ReturnablesListItem> packagesToUpdate, UpdateDamagedPackageBehaviorCallback callback);
}
