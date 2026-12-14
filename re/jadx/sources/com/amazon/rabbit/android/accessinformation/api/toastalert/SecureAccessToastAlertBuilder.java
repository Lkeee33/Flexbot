package com.amazon.rabbit.android.accessinformation.api.toastalert;

import android.view.View;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.brics.ViewBuilder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecureAccessToastAlertBuilder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J$\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Landroid/view/View;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertRouter;", "contract", "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertContract;", "alertShowingEligibilityCheck", "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertEligibilityChecker;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertCallback;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessToastAlertBuilder extends ViewBuilder<View> {
    SecureAccessToastAlertRouter<?> build(SecureAccessToastAlertContract contract, SecureAccessToastAlertEligibilityChecker alertShowingEligibilityCheck, SecureAccessToastAlertCallback callback);
}
