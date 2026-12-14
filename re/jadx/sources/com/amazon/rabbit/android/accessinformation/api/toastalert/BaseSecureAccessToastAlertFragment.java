package com.amazon.rabbit.android.accessinformation.api.toastalert;

import com.amazon.rabbit.brics.RootFragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseSecureAccessToastAlertFragment.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/toastalert/BaseSecureAccessToastAlertFragment;", "Lcom/amazon/rabbit/brics/RootFragment;", "<init>", "()V", "showAccessInformationFromToastAlert", "", "dismissSecureAccessAlert", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseSecureAccessToastAlertFragment extends RootFragment {
    public abstract void dismissSecureAccessAlert();

    public abstract void showAccessInformationFromToastAlert();
}
