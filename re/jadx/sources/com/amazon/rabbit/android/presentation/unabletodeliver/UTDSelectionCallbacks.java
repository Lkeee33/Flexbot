package com.amazon.rabbit.android.presentation.unabletodeliver;

import com.amazon.rabbit.android.onroad.core.data.disposition.UndeliverableOption;
import kotlin.Metadata;

/* JADX INFO: compiled from: UTDPostReasonSelectionHandler.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UTDSelectionCallbacks;", "", "onReportHazard", "", "option", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/UndeliverableOption;", "onShowOlsenCompliance", "onShowContactCustomer", "onShowSecureAccessGuardrail", "onBusinessHours", "onShowCallPopup", "onProceed", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UTDSelectionCallbacks {
    void onBusinessHours(UndeliverableOption option);

    void onProceed(UndeliverableOption option);

    void onReportHazard(UndeliverableOption option);

    void onShowCallPopup(UndeliverableOption option);

    void onShowContactCustomer(UndeliverableOption option);

    void onShowOlsenCompliance(UndeliverableOption option);

    void onShowSecureAccessGuardrail(UndeliverableOption option);
}
