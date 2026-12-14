package com.amazon.identity.auth.device;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.amazon.identity.auth.device.api.ActorInfo;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPActorManager;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface l0 {
    Bundle a(String str);

    Bundle a(String str, Bundle bundle);

    Bundle a(String str, String str2);

    Bundle a(String str, String str2, String str3);

    x2 a(Activity activity, Bundle bundle, Callback callback);

    x2 a(@NonNull Context context, @NonNull MAPActorManager.PinChoice pinChoice, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull Bundle bundle, Callback callback, wc wcVar);

    x2 a(@NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull Bundle bundle, Callback callback, wc wcVar);

    x2 a(@NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull Bundle bundle, Callback callback, wc wcVar);

    x2 a(@NonNull MAPActorManager.ActorSwitchMode actorSwitchMode, @NonNull ActorInfo actorInfo, String str, Bundle bundle, Callback callback, wc wcVar);

    Bundle b(String str);

    Bundle b(String str, String str2);

    x2 b(@NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull Bundle bundle, Callback callback, wc wcVar);

    Bundle c(String str, String str2);

    x2 c(@NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull Bundle bundle, Callback callback, wc wcVar);
}
