package com.amazon.rabbit.android.communication.business;

import com.amazon.rabbit.android.business.tasks.Callback;
import com.amazon.rabbit.android.data.tcs.EligibilityStatus;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: CustomerEligibilityChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/communication/business/CustomerEligibilityChecker;", "", "checkCustomerEligibility", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/business/tasks/Callback;", "Lcom/amazon/rabbit/android/data/tcs/EligibilityStatus;", "", "substopKey", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CustomerEligibilityChecker {
    void checkCustomerEligibility(Callback<EligibilityStatus, Integer> callback, String substopKey);
}
