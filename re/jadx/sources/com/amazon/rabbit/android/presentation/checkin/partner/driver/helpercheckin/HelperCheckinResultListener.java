package com.amazon.rabbit.android.presentation.checkin.partner.driver.helpercheckin;

import kotlin.Metadata;

/* JADX INFO: compiled from: HelperCheckinInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0001H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/driver/helpercheckin/HelperCheckinResultListener;", "", "continueHelperCheckin", "", "skipHelperCheckin", "callToActionButtonClickCallback", "ctaButtonClickCallbackMetadata", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HelperCheckinResultListener {
    void callToActionButtonClickCallback(Object ctaButtonClickCallbackMetadata);

    void continueHelperCheckin();

    void skipHelperCheckin();
}
