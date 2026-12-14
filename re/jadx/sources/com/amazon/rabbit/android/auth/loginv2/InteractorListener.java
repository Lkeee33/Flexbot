package com.amazon.rabbit.android.auth.loginv2;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoginView.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/auth/loginv2/InteractorListener;", "", "handleLoginButton", "", "handleCreateAccountButton", "handleFlavorPickerContainer", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/android/auth/loginv2/FlavorCallback;", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InteractorListener {
    void handleCreateAccountButton();

    void handleFlavorPickerContainer(FlavorCallback callback);

    void handleLoginButton();
}
