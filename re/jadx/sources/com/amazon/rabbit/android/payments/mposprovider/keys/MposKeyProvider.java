package com.amazon.rabbit.android.payments.mposprovider.keys;

import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import kotlin.Metadata;

/* JADX INFO: compiled from: MposKeyProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0003H'J\b\u0010\u0005\u001a\u00020\u0003H'J\b\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/payments/mposprovider/keys/MposKeyProvider;", "", "getProdAppKey", "", "getDemoAppKey", "getMerchantName", "isProdKeyAvailable", "", "updateMposConfig", "", "config", "Lcom/amazon/rabbit/android/payments/mposprovider/keys/MposKeyConfig;", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MposKeyProvider {
    @AnyThread
    String getDemoAppKey();

    @AnyThread
    String getMerchantName();

    @AnyThread
    String getProdAppKey();

    @AnyThread
    boolean isProdKeyAvailable();

    @WorkerThread
    void updateMposConfig(MposKeyConfig config);
}
