package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import java.util.EnumSet;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface z3 {
    Bundle a(String str, String str2);

    x2 a(String str, String str2, Callback callback, Bundle bundle, EnumSet enumSet, wc wcVar);

    x2 a(String str, String str2, String str3, Callback callback);
}
