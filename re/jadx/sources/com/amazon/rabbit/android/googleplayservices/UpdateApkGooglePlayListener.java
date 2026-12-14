package com.amazon.rabbit.android.googleplayservices;

import kotlin.Metadata;

/* JADX INFO: compiled from: UpdateAPKGooglePlayActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/googleplayservices/UpdateApkGooglePlayListener;", "", "onUpdateSuccess", "", "onUpdateFailure", "onAppUpdateInitiated", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UpdateApkGooglePlayListener {
    void onAppUpdateInitiated();

    void onUpdateFailure();

    void onUpdateSuccess();
}
