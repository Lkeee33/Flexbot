package com.amazon.identity.auth.device;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPFuture;
import com.amazon.identity.auth.device.api.RegistrationType;
import com.amazon.identity.auth.device.api.SigninOption;
import java.util.Set;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface n {
    MAPFuture a(Bundle bundle, Callback callback, wc wcVar);

    MAPFuture a(Bundle bundle, Callback callback, wc wcVar, String str);

    MAPFuture<Bundle> a(String str, n6 n6Var, Bundle bundle, Callback callback, wc wcVar);

    MAPFuture<Bundle> a(String str, String str2, Bundle bundle, Callback callback, wc wcVar);

    Set<String> a();

    void a(Activity activity, SigninOption signinOption, Bundle bundle, Callback callback, wc wcVar);

    void a(Activity activity, String str, Bundle bundle, Callback callback, wc wcVar);

    void a(Context context, Bundle bundle, Bundle bundle2, Callback callback, wc wcVar);

    void a(RegistrationType registrationType, Bundle bundle, Callback callback, wc wcVar);

    boolean a(String str);

    x2 b(String str, String str2, Bundle bundle, Callback callback, wc wcVar);

    String b(String str);

    void b(Activity activity, SigninOption signinOption, Bundle bundle, Callback callback, wc wcVar);

    @Deprecated
    void b(Activity activity, String str, Bundle bundle, Callback callback, wc wcVar);

    void b(Bundle bundle, Callback callback, wc wcVar);

    void b(RegistrationType registrationType, Bundle bundle, Callback callback, wc wcVar);

    boolean b();

    String c();
}
