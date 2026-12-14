package com.amazon.identity.auth.device;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface tc {
    x2 a(Context context, String str, String str2, String str3, String str4, Bundle bundle, Callback callback, wc wcVar);

    x2 a(Bundle bundle, Callback callback, wc wcVar, String str, String str2, String str3);

    x2 a(String str, String str2, Bundle bundle, Callback callback, com.amazon.identity.auth.device.token.d dVar, wc wcVar);

    x2 a(String str, String str2, Bundle bundle, Callback callback, wc wcVar);

    x2 b(String str, String str2, Bundle bundle, Callback callback, wc wcVar);

    x2 c(String str, String str2, Bundle bundle, Callback callback, wc wcVar);
}
